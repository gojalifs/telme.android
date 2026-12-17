package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class SimpanShapes(
    val sm: Dp,
    val default: Dp,
    val md: Dp,
    val lg: Dp,
    val xl: Dp,
    val twoXl: Dp,
    val full: Dp,
)

object SimpanShapeTokens {
    val light = SimpanShapes(
        sm = 6.dp,
        default = 10.dp,
        md = 12.dp,
        lg = 16.dp,
        xl = 20.dp,
        twoXl = 24.dp,
        full = Dp(Float.POSITIVE_INFINITY),
    )

    val dark = SimpanShapes(
        sm = 6.dp,
        default = 10.dp,
        md = 12.dp,
        lg = 16.dp,
        xl = 20.dp,
        twoXl = 24.dp,
        full = Dp(Float.POSITIVE_INFINITY),
    )
}
