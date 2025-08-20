package com.multibahana.myapps.models


data class LoginRequest(
    val username: String,
    val password: String,
    val expiresInMins: Int = 60
)
