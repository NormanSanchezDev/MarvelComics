package dev.normansanchez.mc_data.network

import okhttp3.Interceptor
import okhttp3.Response
import java.io.IOException

/**
 * Hosts the app may contact. Every request to any other host, or over plain HTTP, is rejected.
 *
 * Keep it in sync with `network_security_config.xml` in `:app`.
 */
val ALLOWED_HOSTS: Set<String> = setOf(
    "akabab.github.io",
    "cdn.jsdelivr.net",
)

/**
 * Thrown when a request targets a host outside [ALLOWED_HOSTS] or does not use HTTPS.
 */
class BlockedHostException(url: String) : IOException("Blocked request outside the network allowlist: $url")

/**
 * OkHttp interceptor that enforces the network allowlist.
 *
 * It is added as an application and a network interceptor, so redirects to a host
 * outside the list are blocked too.
 *
 * @property allowedHosts Exact host names that may be contacted.
 */
class AllowedHostsInterceptor(
    private val allowedHosts: Set<String> = ALLOWED_HOSTS,
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val url = chain.request().url
        if (!url.isHttps || url.host !in allowedHosts) throw BlockedHostException(url.redact())
        return chain.proceed(chain.request())
    }
}
