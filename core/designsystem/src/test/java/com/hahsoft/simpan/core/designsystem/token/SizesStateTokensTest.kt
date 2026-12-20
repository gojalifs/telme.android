package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SizesStateTokensTest {
    @Test
    fun sizesTokensMatchDesignSystem() {
        val sizes = SimpanSizesTokens.default

        assertEquals(48.dp, sizes.minTouchTarget)
        assertEquals(40.dp, sizes.iconButton)
        assertEquals(14.dp, sizes.iconSmall)
        assertEquals(18.dp, sizes.iconMedium)
        assertEquals(20.dp, sizes.iconLarge)
        assertEquals(22.dp, sizes.badgeMinWidth)
        assertEquals(22.dp, sizes.badgeHeight)
        assertEquals(10.dp, sizes.badgeDot)
        assertEquals(192.dp, sizes.cardInteractiveWidth)
        assertEquals(112.dp, sizes.cardInteractiveMediaHeight)
        assertEquals(280.dp, sizes.bubbleMaxWidth)
        assertEquals(2.dp, sizes.smallElevation)
    }

    @Test
    fun stateTokensAreWithinValidRange() {
        val state = SimpanStateTokens.default

        assertEquals(0.40f, state.disabledAlpha)
        assertEquals(0.20f, state.focusRingAlpha)
        assertEquals(0.95f, state.pressedScale)
        assertTrue(state.disabledAlpha in 0f..1f)
        assertTrue(state.focusRingAlpha in 0f..1f)
        assertTrue(state.pressedScale in 0f..1f)
    }
}
