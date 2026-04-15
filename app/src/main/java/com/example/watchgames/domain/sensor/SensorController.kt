package com.example.watchgames.domain.sensor

import kotlinx.coroutines.flow.StateFlow

/**
 * Contract for reading device orientation/tilt input.
 *
 * Implementations are responsible for managing sensor registration.
 * Call [start] before reading [tiltAngle] and [stop] when done to
 * release hardware resources.
 */
interface SensorController {
    /**
     * Normalized tilt angle from the physical sensor.
     * Positive values indicate the wrist is tilted upward (bird should rise).
     * Range is approximately [-1.0, 1.0].
     */
    val tiltAngle: StateFlow<Float>

    /** Registers the sensor listener. */
    fun start()

    /** Unregisters the sensor listener. */
    fun stop()
}
