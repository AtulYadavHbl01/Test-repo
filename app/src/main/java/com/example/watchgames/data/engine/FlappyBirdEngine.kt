package com.example.watchgames.data.engine

import com.example.watchgames.domain.engine.GameEngine
import com.example.watchgames.domain.model.Bird
import com.example.watchgames.domain.model.GameConfig
import com.example.watchgames.domain.model.GamePhase
import com.example.watchgames.domain.model.GameState
import com.example.watchgames.domain.model.Pipe
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.random.Random

class FlappyBirdEngine : GameEngine {

    private val _state = MutableStateFlow(GameState.initial())
    override val state: StateFlow<GameState> = _state.asStateFlow()

    private var currentTilt = 0f
    private var elapsedMs = 0L
    private var lastPipeSpawnMs = 0L

    override fun start() {
        _state.value = _state.value.copy(phase = GamePhase.PLAYING)
    }

    override fun applyInput(tiltAngle: Float) {
        currentTilt = tiltAngle
    }

    override fun tick(deltaMs: Long) {
        val current = _state.value
        if (current.phase != GamePhase.PLAYING) return

        elapsedMs += deltaMs

        val dt = deltaMs / 1000f
        val updatedBird = updateBird(current.bird, dt)
        val (updatedPipes, scoreDelta) = updatePipes(current.pipes, current.bird.y, dt)

        val isDead = isOutOfBounds(updatedBird) || hasCollision(updatedBird, updatedPipes)

        _state.value = current.copy(
            bird = updatedBird,
            pipes = updatedPipes,
            score = current.score + scoreDelta,
            phase = if (isDead) GamePhase.GAME_OVER else GamePhase.PLAYING
        )
    }

    override fun reset() {
        elapsedMs = 0L
        lastPipeSpawnMs = 0L
        currentTilt = 0f
        _state.value = GameState.initial()
    }

    private fun updateBird(bird: Bird, dt: Float): Bird {
        val tiltForce = currentTilt * GameConfig.GYRO_SENSITIVITY
        val newVelocity = (bird.velocityY + GameConfig.GRAVITY * dt - tiltForce * dt)
            .coerceIn(-GameConfig.MAX_VELOCITY, GameConfig.MAX_VELOCITY)
        val newY = (bird.y + newVelocity * dt).coerceIn(0f, 1f)
        return Bird(y = newY, velocityY = newVelocity)
    }

    private fun updatePipes(
        pipes: List<Pipe>,
        birdY: Float,
        dt: Float
    ): Pair<List<Pipe>, Int> {
        val speed = GameConfig.PIPE_SPEED * dt
        var scoreDelta = 0

        val withNewPipe = if (elapsedMs - lastPipeSpawnMs >= GameConfig.PIPE_SPAWN_INTERVAL_MS) {
            lastPipeSpawnMs = elapsedMs
            pipes + spawnPipe()
        } else {
            pipes
        }

        val moved = withNewPipe.map { pipe ->
            val newX = pipe.x - speed
            val justPassed = !pipe.passed && GameConfig.BIRD_X > pipe.x + GameConfig.PIPE_WIDTH / 2
            if (justPassed) scoreDelta++
            pipe.copy(x = newX, passed = pipe.passed || justPassed)
        }

        val visible = moved.filter { it.x + GameConfig.PIPE_WIDTH > 0f }

        return Pair(visible, scoreDelta)
    }

    private fun spawnPipe(): Pipe {
        val gapCenter = 0.25f + Random.nextFloat() * 0.5f
        val halfGap = GameConfig.PIPE_GAP / 2f
        return Pipe(
            x = 1.0f + GameConfig.PIPE_WIDTH,
            gapTop = gapCenter - halfGap,
            gapBottom = gapCenter + halfGap
        )
    }

    private fun isOutOfBounds(bird: Bird): Boolean {
        return bird.y <= GameConfig.BIRD_RADIUS || bird.y >= 1f - GameConfig.BIRD_RADIUS
    }

    private fun hasCollision(bird: Bird, pipes: List<Pipe>): Boolean {
        val r = GameConfig.BIRD_RADIUS
        val bx = GameConfig.BIRD_X
        val by = bird.y

        return pipes.any { pipe ->
            val horizontalOverlap = bx + r > pipe.x && bx - r < pipe.x + GameConfig.PIPE_WIDTH
            if (!horizontalOverlap) return@any false
            val hitsTopPipe = by - r < pipe.gapTop
            val hitsBottomPipe = by + r > pipe.gapBottom
            hitsTopPipe || hitsBottomPipe
        }
    }
}
