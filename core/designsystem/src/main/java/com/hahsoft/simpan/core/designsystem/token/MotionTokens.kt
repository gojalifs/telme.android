package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.runtime.Immutable

@Immutable
data class SimpanMotion(
    val stateChangeMs: Int,
    val stateChangeEasing: Easing,
    val surfaceEnterMs: Int,
    val surfaceEnterEasing: Easing,
    val surfaceExitMs: Int,
    val surfaceExitEasing: Easing,
)

object SimpanMotionTokens {
    private val easeOut = CubicBezierEasing(0f, 0f, 0.58f, 1f)

    val default =
        SimpanMotion(
            stateChangeMs = 120,
            stateChangeEasing = easeOut,
            surfaceEnterMs = 220,
            surfaceEnterEasing = CubicBezierEasing(0.2f, 0f, 0f, 1f),
            surfaceExitMs = 150,
            surfaceExitEasing = CubicBezierEasing(0.3f, 0f, 1f, 1f),
        )
}
