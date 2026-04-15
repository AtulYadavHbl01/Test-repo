package com.example.watchgames.presentation.game

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.wear.compose.material3.Text
import com.example.watchgames.R
import com.example.watchgames.domain.model.GameConfig
import com.example.watchgames.domain.model.GamePhase
import com.example.watchgames.domain.model.GameState
import com.example.watchgames.domain.model.Pipe
import org.koin.androidx.compose.koinViewModel

private val ColorBackground = Color(0xFF0D1B2A)
private val ColorBird = Color(0xFFFFD60A)
private val ColorPipe = Color(0xFF2DC653)
private val ColorPipeEdge = Color(0xFF1E8C3A)
private val ColorScore = Color.White
private val ColorOverlayBg = Color(0xCC000000)

@Composable
fun FlappyBirdScreen(viewModel: FlappyBirdViewModel = koinViewModel()) {
    val gameState by viewModel.gameState.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable {
                if (gameState.phase == GamePhase.IDLE || gameState.phase == GamePhase.GAME_OVER) {
                    viewModel.startGame()
                }
            }
    ) {
        GameCanvas(gameState = gameState)

        when (gameState.phase) {
            GamePhase.IDLE -> IdleOverlay()
            GamePhase.PLAYING -> ScoreDisplay(score = gameState.score)
            GamePhase.GAME_OVER -> GameOverOverlay(score = gameState.score)
        }
    }
}

@Composable
private fun GameCanvas(gameState: GameState) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        // Background
        drawRect(color = ColorBackground)

        // Pipes
        gameState.pipes.forEach { pipe ->
            drawPipe(pipe, size)
        }

        // Bird (circle)
        val birdCx = size.width * GameConfig.BIRD_X
        val birdCy = size.height * gameState.bird.y
        val birdRadius = size.minDimension * GameConfig.BIRD_RADIUS
        drawCircle(
            color = ColorBird,
            radius = birdRadius,
            center = Offset(birdCx, birdCy)
        )
        // Bird eye
        drawCircle(
            color = Color.Black,
            radius = birdRadius * 0.25f,
            center = Offset(birdCx + birdRadius * 0.35f, birdCy - birdRadius * 0.25f)
        )
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawPipe(
    pipe: Pipe,
    canvasSize: Size
) {
    val pipeLeft = canvasSize.width * pipe.x
    val pipeWidth = canvasSize.width * GameConfig.PIPE_WIDTH
    val capHeight = canvasSize.height * 0.04f
    val capExtra = canvasSize.width * 0.01f

    // Top pipe body
    val topPipeHeight = canvasSize.height * pipe.gapTop
    if (topPipeHeight > 0f) {
        drawRect(
            color = ColorPipe,
            topLeft = Offset(pipeLeft, 0f),
            size = Size(pipeWidth, topPipeHeight - capHeight)
        )
        // Top pipe cap (slightly wider)
        drawRect(
            color = ColorPipeEdge,
            topLeft = Offset(pipeLeft - capExtra, topPipeHeight - capHeight),
            size = Size(pipeWidth + capExtra * 2f, capHeight)
        )
    }

    // Bottom pipe body
    val bottomPipeTop = canvasSize.height * pipe.gapBottom
    val bottomPipeHeight = canvasSize.height - bottomPipeTop
    if (bottomPipeHeight > 0f) {
        // Bottom pipe cap
        drawRect(
            color = ColorPipeEdge,
            topLeft = Offset(pipeLeft - capExtra, bottomPipeTop),
            size = Size(pipeWidth + capExtra * 2f, capHeight)
        )
        drawRect(
            color = ColorPipe,
            topLeft = Offset(pipeLeft, bottomPipeTop + capHeight),
            size = Size(pipeWidth, bottomPipeHeight - capHeight)
        )
    }
}

@Composable
private fun ScoreDisplay(score: Int) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 24.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Text(
            text = score.toString(),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = ColorScore
        )
    }
}

@Composable
private fun IdleOverlay() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.tap_to_start),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun GameOverOverlay(score: Int) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.game_over_message, score),
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White,
            textAlign = TextAlign.Center
        )
    }
}
