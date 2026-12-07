package dev.normansanchez.mc_data.characters

import com.sun.net.httpserver.HttpServer
import dev.normansanchez.mc_domain.characters.CharacterSummary
import dev.normansanchez.mc_domain.characters.PowerStat
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import retrofit2.Retrofit
import java.net.InetSocketAddress
import java.time.Clock
import java.time.Duration
import java.time.Instant
import java.time.ZoneOffset
import java.util.concurrent.atomic.AtomicInteger

class CharacterCatalogTest {
    @Test fun cachesRevalidatesAndPreservesLastValidCatalog() = runBlocking {
        val requests = AtomicInteger()
        var status = 200
        var tag: String? = null
        var body = catalog(1)
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.createContext("/all.json") { exchange ->
            requests.incrementAndGet()
            tag = exchange.requestHeaders.getFirst("If-None-Match")
            exchange.responseHeaders.add("ETag", "\"test\"")
            val bytes = body.toByteArray()
            exchange.sendResponseHeaders(status, if (status == 304) -1 else bytes.size.toLong())
            if (status != 304) exchange.responseBody.write(bytes)
            exchange.close()
        }
        server.start()
        try {
            val remote = Retrofit.Builder().baseUrl("http://127.0.0.1:${server.address.port}/")
                .build().create(CharactersRemoteDataSource::class.java)
            val local = MemoryCatalog()
            fun open(day: Long) = CachedCharactersRepository(remote, local,
                Clock.fixed(Instant.EPOCH.plus(Duration.ofDays(day)), ZoneOffset.UTC))

            val first = open(0)
            List(5) { async { first.refreshIfNeeded() } }.awaitAll()
            assertNull(tag)
            assertEquals(listOf(1), first.observeRoster().first().map { it.id })
            val stats = first.observeCharacter(1).first()!!.stats
            assertEquals(0, stats[PowerStat.SPEED])
            assertNull(stats[PowerStat.COMBAT])
            open(29).refreshIfNeeded()
            assertEquals(1, requests.get())

            status = 304
            open(30).refreshIfNeeded()
            assertEquals("\"test\"", tag)
            open(59).refreshIfNeeded()
            assertEquals(2, requests.get())
            status = 200
            body = catalog(2)
            open(60).refreshIfNeeded()
            assertNull(first.observeCharacter(1).first())
            assertEquals("Hulk", first.observeCharacter(2).first()!!.summary.name)

            body = "[{}]"
            assertTrue(runCatching { open(90).refreshIfNeeded() }.isFailure)
            assertTrue(runCatching { open(90).refreshIfNeeded() }.isFailure)
            assertEquals(4, requests.get())
            assertEquals(2, first.observeRoster().first().single().id)
            body = catalog(3)
            open(90).refreshIfNeeded(retry = true)
            assertEquals(5, requests.get())
        } finally {
            server.stop(0)
        }
    }

    private fun catalog(id: Int) = """
        [{"id":$id,"name":"Hulk","images":{},"biography":{"publisher":"Marvel Comics"},
          "appearance":{},"connections":{},"powerstats":{"speed":0},"work":{}},
         {"biography":{"publisher":"DC Comics"}}]
    """.trimIndent()

    private class MemoryCatalog : CharactersLocalDataSource() {
        private var meta: CatalogStatus? = null
        private var heroes = emptyList<StoredCharacter>()
        override fun roster() = flowOf(heroes.map { CharacterSummary(it.id, it.name, it.thumbnail) })
        override fun details(id: Int) = flowOf(heroes.find { it.id == id }?.details)
        override suspend fun status() = meta
        override suspend fun saveStatus(status: CatalogStatus) { meta = status }
        override suspend fun clear() { heroes = emptyList() }
        override suspend fun insert(rows: List<StoredCharacter>) { heroes = rows }
    }
}
