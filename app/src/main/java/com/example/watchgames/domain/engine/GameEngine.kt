package com.example.watchgames.domain.engine

import com.example.watchgames.domain.model.GameState
import kotlinx.coroutines.flow.StateFlow

/**
 * Contract for the game simulation.
 *
 * The engine is a pure state machine — it does not own a loop or timer.
 * The caller is responsible for invoking [tick] at the desired frame rate.
 */
interface GameEngine {
    val state: StateFlow<GameState>

    /** Transitions the game from IDLE to PLAYING. */
    fun start()

    /**
     * Advances the simulation by [deltaMs] milliseconds.
     * No-op when the current phase is not PLAYING.
     */
    fun tick(deltaMs: Long)

    /**
     * Provides the latest sensor tilt reading.
     * The engine samples this value on the next [tick].
     */
    fun applyInput(tiltAngle: Float)

    /** Resets all state back to the initial IDLE snapshot. */
    fun reset()
}
