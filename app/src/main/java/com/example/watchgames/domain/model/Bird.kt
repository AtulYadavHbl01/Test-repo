package com.example.watchgames.domain.model

/**
 * Represents the bird's vertical state only.
 * Horizontal position is fixed at [GameConfig.BIRD_X] and never stored here.
 *
 * @param y normalized vertical position: 0.0 = top edge, 1.0 = bottom edge
 * @param velocityY normalized velocity in screen units per second; positive = downward
 */
data class Bird(
    val y: Float,
    val velocityY: Float
) {
    companion object {
        fun initial() = Bird(y = GameConfig.INITIAL_BIRD_Y, velocityY = 0f)
    }
}
