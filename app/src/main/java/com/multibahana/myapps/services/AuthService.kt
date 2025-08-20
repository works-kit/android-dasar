package com.multibahana.myapps.services

import com.multibahana.myapps.models.LoginRequest
import com.multibahana.myapps.models.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>
}
