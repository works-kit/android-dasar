package com.multibahana.myapps.repositories

import android.content.Context
import androidx.datastore.preferences.core.edit
import com.multibahana.myapps.configs.AuthKeys
import com.multibahana.myapps.configs.RetrofitV3Instance
import com.multibahana.myapps.configs.authDataStore
import com.multibahana.myapps.models.LoginRequest
import com.multibahana.myapps.models.LoginResponse
import com.multibahana.myapps.services.AuthService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AuthRepository(
    private val context: Context
) {
    val authService = RetrofitV3Instance.createService(context, AuthService::class.java)

    suspend fun login(username: String, password: String): Result<LoginResponse> {
        return try {
            val response = authService.login(LoginRequest(username, password))
            if (response.isSuccessful) {
                response.body()?.let {
                    saveTokens(it.accessToken, it.refreshToken)
                    Result.success(it)
                } ?: Result.failure(Exception("Body kosong"))
            } else {
                Result.failure(Exception("Login gagal: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private suspend fun saveTokens(accessToken: String, refreshToken: String) {
        context.authDataStore.edit { prefs ->
            prefs[AuthKeys.ACCESS_TOKEN] = accessToken
            prefs[AuthKeys.REFRESH_TOKEN] = refreshToken
        }
    }

    fun getAccessToken(): Flow<String?> = context.authDataStore.data.map { prefs ->
        prefs[AuthKeys.ACCESS_TOKEN]
    }

    fun getRefreshToken(): Flow<String?> = context.authDataStore.data.map { prefs ->
        prefs[AuthKeys.REFRESH_TOKEN]
    }
}
