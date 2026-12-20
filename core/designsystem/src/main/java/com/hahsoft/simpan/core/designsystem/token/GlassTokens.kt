package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class SimpanGlass(
    val subtleContainerAlpha: Float,
    val floatingContainerAlpha: Float,
    val borderAlpha: Float,
    val scrimAlpha: Float,
    val floatingElevation: Dp,
)

object SimpanGlassTokens {
    val default =
        SimpanGlass(
            subtleContainerAlpha = 0.60f,
            floatingContainerAlpha = 0.76f,
            borderAlpha = 0.90f,
            scrimAlpha = 0.05f,
            floatingElevation = 8.dp,
        )
}
