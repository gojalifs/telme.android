package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class SimpanSizes(
    val minTouchTarget: Dp,
    val iconButton: Dp,
    val iconSmall: Dp,
    val iconMedium: Dp,
    val iconLarge: Dp,
    val badgeMinWidth: Dp,
    val badgeHeight: Dp,
    val badgeDot: Dp,
    val cardInteractiveWidth: Dp,
    val cardInteractiveMediaHeight: Dp,
    val bubbleMaxWidth: Dp,
    val smallElevation: Dp,
)

object SimpanSizesTokens {
    val default =
        SimpanSizes(
            minTouchTarget = 48.dp,
            iconButton = 40.dp,
            iconSmall = 14.dp,
            iconMedium = 18.dp,
            iconLarge = 20.dp,
            badgeMinWidth = 22.dp,
            badgeHeight = 22.dp,
            badgeDot = 10.dp,
            cardInteractiveWidth = 192.dp,
            cardInteractiveMediaHeight = 112.dp,
            bubbleMaxWidth = 280.dp,
            smallElevation = 2.dp,
        )
}
