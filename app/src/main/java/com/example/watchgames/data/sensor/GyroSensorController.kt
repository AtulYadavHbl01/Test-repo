package com.example.watchgames.data.sensor

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.example.watchgames.domain.sensor.SensorController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Reads device orientation via TYPE_ROTATION_VECTOR and derives a normalized
 * tilt angle suitable for controlling the bird.
 *
 * Tilt interpretation for a watch worn on the wrist:
 *   - Wrist tilted toward the user (upward) → negative pitch → positive tiltAngle
 *   - Wrist flat or tilted away           → near-zero or negative tiltAngle
 *
 * The value is normalized to roughly [-1.0, 1.0] using the ±π/2 pitch range.
 */
class GyroSensorController(context: Context) : SensorController, SensorEventListener {

    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val rotationSensor: Sensor? = sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)

    private val _tiltAngle = MutableStateFlow(0f)
    override val tiltAngle: StateFlow<Float> = _tiltAngle.asStateFlow()

    private val rotationMatrix = FloatArray(9)
    private val orientationAngles = FloatArray(3)

    override fun start() {
        rotationSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
    }

    override fun stop() {
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type != Sensor.TYPE_ROTATION_VECTOR) return

        SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
        SensorManager.getOrientation(rotationMatrix, orientationAngles)

        // orientationAngles[1] = pitch in radians (−π/2 tilted back, +π/2 tilted forward)
        // Tilting wrist upward (toward user) produces a more negative pitch.
        // We negate so that tilting up yields a positive tiltAngle → bird rises.
        val pitch = orientationAngles[1]
        val normalized = (-pitch / (Math.PI.toFloat() / 2f)).coerceIn(-1f, 1f)
        _tiltAngle.value = normalized
    }

    override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) = Unit
}
