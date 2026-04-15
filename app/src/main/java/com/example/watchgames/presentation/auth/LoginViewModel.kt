package com.example.watchgames.presentation.auth

import androidx.lifecycle.ViewModel
import com.example.watchgames.domain.model.LoginState
import com.example.watchgames.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoginViewModel(private val authRepository: AuthRepository) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    fun isLoggedIn(): Boolean = authRepository.isLoggedIn()

    fun login(username: String, password: String) {
        val success = authRepository.login(username, password)
        _loginState.value = if (success) LoginState.Success else LoginState.InvalidCredentials
    }

    fun logout() {
        authRepository.logout()
        _loginState.value = LoginState.Idle
    }
}
