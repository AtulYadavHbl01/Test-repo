package com.example.watchgames.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.watchgames.presentation.game.FlappyBirdScreen
import com.example.watchgames.presentation.theme.WatchGamesTheme

class GameActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WatchGamesTheme {
                FlappyBirdScreen()
            }
        }
    }
}
