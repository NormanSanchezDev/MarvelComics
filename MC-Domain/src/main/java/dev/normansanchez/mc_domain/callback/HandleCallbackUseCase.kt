package dev.normansanchez.mc_domain.callback

import java.net.URI
import java.net.URLDecoder
import javax.inject.Inject

/**
 * Turns an incoming callback link into a [SignInCallback].
 */
interface HandleCallbackUseCaseContract {

    /**
     * Returns `null` when [link] is not a sign-in callback.
     */
    suspend operator fun invoke(link: String): SignInCallback?
}

/**
 * Reads `marvelcomics://auth/callback?email=&verified=&error=` links.
 *
 * Only parses the link for now. When the auth backend exists, verify the token here
 * through a repository before trusting `verified`.
 */
class HandleCallbackUseCase @Inject constructor() : HandleCallbackUseCaseContract {

    override suspend fun invoke(link: String): SignInCallback? {
        val uri = runCatching { URI(link) }.getOrNull() ?: return null
        if (uri.scheme != SCHEME || uri.host != HOST || uri.path != PATH) return null
        val params = queryParams(uri.rawQuery)
        return SignInCallback(
            email = params[EMAIL],
            verified = params[VERIFIED].toBoolean(),
            error = params[ERROR]
        )
    }

    private fun queryParams(rawQuery: String?): Map<String, String> =
        rawQuery.orEmpty()
            .split('&')
            .mapNotNull { pair ->
                val key = pair.substringBefore('=', missingDelimiterValue = "")
                if (key.isEmpty()) null else key to decode(pair.substringAfter('='))
            }
            .toMap()

    private fun decode(value: String): String = URLDecoder.decode(value, Charsets.UTF_8)

    private companion object {
        const val SCHEME = "marvelcomics"
        const val HOST = "auth"
        const val PATH = "/callback"
        const val EMAIL = "email"
        const val VERIFIED = "verified"
        const val ERROR = "error"
    }
}
