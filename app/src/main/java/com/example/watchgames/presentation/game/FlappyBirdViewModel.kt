package com.example.watchgames.presentation.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.watchgames.domain.engine.GameEngine
import com.example.watchgames.domain.model.GameConfig
import com.example.watchgames.domain.model.GamePhase
import com.example.watchgames.domain.model.GameState
import com.example.watchgames.domain.sensor.SensorController
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class FlappyBirdViewModel(
    private val gameEngine: GameEngine,
    private val sensorController: SensorController
) : ViewModel() {

    val gameState: StateFlow<GameState> = gameEngine.state

    private var gameLoopJob: Job? = null

    fun startGame() {
        gameLoopJob?.cancel()
        gameEngine.reset()
        gameEngine.start()
        sensorController.start()
        gameLoopJob = viewModelScope.launch {
            var lastTickMs = System.currentTimeMillis()
            while (isActive) {
                val now = System.currentTimeMillis()
                // Cap delta to 50ms to prevent physics spiral on slow frames
                val deltaMs = (now - lastTickMs).coerceAtMost(50L)
                lastTickMs = now

                gameEngine.applyInput(sensorController.tiltAngle.value)
                gameEngine.tick(deltaMs)

                if (gameEngine.state.value.phase == GamePhase.GAME_OVER) break
                delay(GameConfig.TICK_RATE_MS)
            }
            sensorController.stop()
        }
    }

    override fun onCleared() {
        super.onCleared()
        gameLoopJob?.cancel()
        sensorController.stop()
    }
}
