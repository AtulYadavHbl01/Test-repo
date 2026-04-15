package com.example.watchgames.presentation

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.watchgames.presentation.auth.LoginScreen
import com.example.watchgames.presentation.auth.LoginViewModel
import com.example.watchgames.presentation.theme.WatchGamesTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class LoginActivity : ComponentActivity() {

    private val loginViewModel: LoginViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (loginViewModel.isLoggedIn()) {
            navigateToMain()
            return
        }

        setContent {
            WatchGamesTheme {
                LoginScreen(
                    viewModel = loginViewModel,
                    onLoginSuccess = { navigateToMain() }
                )
            }
        }
    }

    private fun navigateToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
