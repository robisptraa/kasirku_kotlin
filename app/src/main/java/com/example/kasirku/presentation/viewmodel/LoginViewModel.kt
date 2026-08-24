package com.example.kasirku.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kasirku.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel managing Login Screen state.
 * Uses StateFlow / MutableStateFlow as required.
 */
class LoginViewModel(
    private val loginUseCase: LoginUseCase = LoginUseCase()
) : ViewModel() {

    private val _username = MutableStateFlow("kasir")
    val username: StateFlow<String> = _username.asStateFlow()

    private val _password = MutableStateFlow("123456")
    val password: StateFlow<String> = _password.asStateFlow()

    private val _isPasswordVisible = MutableStateFlow(false)
    val isPasswordVisible: StateFlow<Boolean> = _isPasswordVisible.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    fun onUsernameChange(value: String) {
        _username.value = value
        _errorMessage.value = null
    }

    fun onPasswordChange(value: String) {
        _password.value = value
        _errorMessage.value = null
    }

    fun togglePasswordVisibility() {
        _isPasswordVisible.value = !_isPasswordVisible.value
    }

    fun login() {
        val result = loginUseCase.execute(_username.value, _password.value)
        result.onSuccess {
            _isLoggedIn.value = true
            _errorMessage.value = null
        }.onFailure { exception ->
            _errorMessage.value = exception.message ?: "Login gagal"
            _isLoggedIn.value = false
        }
    }

    fun resetLoginState() {
        _isLoggedIn.value = false
        _errorMessage.value = null
    }
}
