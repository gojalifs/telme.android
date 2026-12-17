package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.runtime.Immutable

@Immutable
data class SimpanMotion(
    val stateChangeMs: Int,
    val surfaceEnterMs: Int,
    val surfaceExitMs: Int,
)

object SimpanMotionTokens {
    val light = SimpanMotion(
        stateChangeMs = 120,
        surfaceEnterMs = 220,
        surfaceExitMs = 150,
    )

    val dark = SimpanMotion(
        stateChangeMs = 120,
        surfaceEnterMs = 220,
        surfaceExitMs = 150,
    )
}
