package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.runtime.Immutable

@Immutable
data class SimpanState(
    val disabledAlpha: Float,
    val focusRingAlpha: Float,
    val pressedScale: Float,
)

object SimpanStateTokens {
    val default =
        SimpanState(
            disabledAlpha = 0.40f,
            focusRingAlpha = 0.20f,
            pressedScale = 0.95f,
        )
}
