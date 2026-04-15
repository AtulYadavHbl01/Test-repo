package com.example.watchgames.domain.model

/**
 * Represents a single pipe obstacle pair.
 *
 * @param x normalized left edge: 0.0 = screen left, 1.0 = screen right
 * @param gapTop normalized Y of the top of the passage gap
 * @param gapBottom normalized Y of the bottom of the passage gap
 * @param passed true once the bird has cleared this pipe (used for scoring)
 */
data class Pipe(
    val x: Float,
    val gapTop: Float,
    val gapBottom: Float,
    val passed: Boolean = false
)
