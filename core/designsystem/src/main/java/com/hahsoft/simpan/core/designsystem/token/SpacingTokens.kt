package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class SimpanSpacing(
    val gutterXs: Dp,
    val sm: Dp,
    val md: Dp,
    val lg: Dp,
    val xl: Dp,
    val section: Dp,
    val pageMargin: Dp,
)

object SimpanSpacingTokens {
    val light = SimpanSpacing(
        gutterXs = 4.dp,
        sm = 8.dp,
        md = 12.dp,
        lg = 16.dp,
        xl = 24.dp,
        section = 32.dp,
        pageMargin = 16.dp,
    )

    val dark = SimpanSpacing(
        gutterXs = 4.dp,
        sm = 8.dp,
        md = 12.dp,
        lg = 16.dp,
        xl = 24.dp,
        section = 32.dp,
        pageMargin = 16.dp,
    )
}
