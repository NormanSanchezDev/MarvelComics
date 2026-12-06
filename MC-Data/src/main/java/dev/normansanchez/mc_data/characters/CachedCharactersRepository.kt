package dev.normansanchez.mc_data.characters

import dev.normansanchez.mc_domain.characters.CharactersRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException
import java.time.Clock
import java.time.Duration
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class CachedCharactersRepository @Inject constructor(
    private val remote: CharactersRemoteDataSource,
    private val local: CharactersLocalDataSource,
    private val clock: Clock
) : CharactersRepository {
    private val refreshLock = Mutex()
    override fun observeRoster() = local.roster()
    override fun observeCharacter(id: Int) = local.details(id).map { json ->
        json?.let { JSONObject(it).toDetails() }
    }.flowOn(Dispatchers.Default)

    override suspend fun refreshIfNeeded(retry: Boolean) = withContext(Dispatchers.IO) {
        refreshLock.withLock {
            val status = local.status() ?: CatalogStatus()
            val now = clock.millis()
            if (status.checkedAt != null && now - status.checkedAt in 0 until Duration.ofDays(30).toMillis()) return@withLock
            if (!retry && status.failedAt != null && now - status.failedAt in 0 until Duration.ofMinutes(15).toMillis()) {
                throw IOException("Waiting to retry the catalog")
            }
            try {
                val response = remote.catalog(status.eTag)
                val updated = CatalogStatus(checkedAt = now, eTag = response.headers()["ETag"])
                when {
                    response.code() == 304 && status.checkedAt != null ->
                        local.saveStatus(updated.copy(eTag = updated.eTag ?: status.eTag))
                    response.isSuccessful -> {
                        val rows = response.body()?.use { decodeCatalog(it.string()) }
                            ?: throw IOException("Missing catalog")
                        local.replace(rows, updated)
                    }
                    else -> {
                        response.errorBody()?.close()
                        throw HttpException(response)
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                local.saveStatus(status.copy(failedAt = now))
                throw e
            }
        }
    }
}
