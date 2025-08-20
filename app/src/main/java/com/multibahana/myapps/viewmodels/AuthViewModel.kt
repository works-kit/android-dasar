package com.multibahana.myapps.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.multibahana.myapps.models.LoginResponse
import com.multibahana.myapps.repositories.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _loginResult = MutableLiveData<Result<LoginResponse>>()
    val loginResult: LiveData<Result<LoginResponse>> = _loginResult

    fun login(username: String, password: String) {
        viewModelScope.launch {
            val result = authRepository.login(username, password)
            _loginResult.value = result
        }
    }

    val accessToken: LiveData<String?> = authRepository.getAccessToken().asLiveData()
    val refreshToken: LiveData<String?> = authRepository.getRefreshToken().asLiveData()
}
