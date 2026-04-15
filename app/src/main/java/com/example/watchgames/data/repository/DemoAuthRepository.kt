package com.example.watchgames.data.repository

import android.content.Context
import com.example.watchgames.domain.repository.AuthRepository

class DemoAuthRepository(context: Context) : AuthRepository {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun login(username: String, password: String): Boolean {
        val valid = username == DEMO_USERNAME && password == DEMO_PASSWORD
        if (valid) {
            prefs.edit().putBoolean(KEY_LOGGED_IN, true).apply()
        }
        return valid
    }

    override fun logout() {
        prefs.edit().putBoolean(KEY_LOGGED_IN, false).apply()
    }

    override fun isLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_LOGGED_IN, false)
    }

    companion object {
        private const val PREFS_NAME = "auth_prefs"
        private const val KEY_LOGGED_IN = "is_logged_in"
        const val DEMO_USERNAME = "demo"
        const val DEMO_PASSWORD = "1234"
    }
}
