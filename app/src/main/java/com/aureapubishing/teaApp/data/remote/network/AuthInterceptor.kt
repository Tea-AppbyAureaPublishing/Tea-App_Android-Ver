package com.aureapubishing.teaApp.data.remote.network

import com.aureapubishing.teaApp.data.local.preferences.AuthTokenDataStore
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthInterceptor @Inject constructor(
    private val tokenDataStore: AuthTokenDataStore
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val path = originalRequest.url.encodedPath

        val isAuthRequest =
            path.endsWith("/api/auth/login") ||
                    path.endsWith("/api/auth/register")

        val requestBuilder = originalRequest.newBuilder()

        if (!isAuthRequest) {
            val token = runBlocking {
                tokenDataStore.getToken()
            }

            if (!token.isNullOrBlank()) {
                requestBuilder.header(
                    "Authorization",
                    "Bearer $token"
                )
            }
        }

        return chain.proceed(requestBuilder.build())
    }
}
