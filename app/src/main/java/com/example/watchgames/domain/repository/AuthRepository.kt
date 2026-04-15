package com.example.watchgames.domain.repository

interface AuthRepository {
    fun login(username: String, password: String): Boolean
    fun logout()
    fun isLoggedIn(): Boolean
}
