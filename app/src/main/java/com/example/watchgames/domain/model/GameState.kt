package com.example.watchgames.domain.model

data class GameState(
    val bird: Bird,
    val pipes: List<Pipe>,
    val score: Int,
    val phase: GamePhase
) {
    companion object {
        fun initial() = GameState(
            bird = Bird.initial(),
            pipes = emptyList(),
            score = 0,
            phase = GamePhase.IDLE
        )
    }
}

enum class GamePhase {
    IDLE,
    PLAYING,
    GAME_OVER
}
