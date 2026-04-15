package com.example.watchgames.domain.model

object GameConfig {
    // Physics (screen units per second)
    const val GRAVITY = 1.2f
    const val MAX_VELOCITY = 1.8f
    const val GYRO_SENSITIVITY = 1.8f

    // Pipe
    const val PIPE_SPEED = 0.22f          // screen widths per second
    const val PIPE_WIDTH = 0.15f          // 15% of screen width
    const val PIPE_GAP = 0.36f            // 36% of screen height
    const val PIPE_SPAWN_INTERVAL_MS = 2500L

    // Bird
    const val BIRD_X = 0.25f             // fixed at 25% from left (normalized)
    const val BIRD_RADIUS = 0.045f       // 4.5% of min screen dimension

    // Loop
    const val TICK_RATE_MS = 16L         // ~60 fps
    const val INITIAL_BIRD_Y = 0.5f
}
