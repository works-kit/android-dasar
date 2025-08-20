package com.multibahana.myapps.middlewares

import android.content.Context
import com.multibahana.myapps.configs.AuthKeys
import com.multibahana.myapps.configs.authDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val context: Context
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val prefs = runBlocking {
            context.authDataStore.data.first()
        }
        val token = prefs[AuthKeys.ACCESS_TOKEN]

        val request = if (!token.isNullOrEmpty()) {
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            chain.request()
        }

        return chain.proceed(request)
    }
}
