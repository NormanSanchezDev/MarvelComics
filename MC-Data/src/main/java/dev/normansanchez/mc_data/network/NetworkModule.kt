package dev.normansanchez.mc_data.network

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

/**
 * Provides the single [OkHttpClient] of the app, restricted to [ALLOWED_HOSTS].
 *
 * Retrofit and the Coil image loader share it, so every request goes through the allowlist.
 */
@Module
@InstallIn(SingletonComponent::class)
internal object NetworkModule {
    @Provides
    @Singleton
    fun okHttpClient(): OkHttpClient {
        val allowlist = AllowedHostsInterceptor()
        return OkHttpClient.Builder()
            .addInterceptor(allowlist)
            .addNetworkInterceptor(allowlist)
            .build()
    }
}
