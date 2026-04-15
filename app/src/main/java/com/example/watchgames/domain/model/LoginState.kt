package com.example.watchgames.domain.model

sealed class LoginState {
    data object Idle : LoginState()
    data object Success : LoginState()
    data object InvalidCredentials : LoginState()
}
