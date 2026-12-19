package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GlassTokensTest {
    @Test
    fun glassTokensMatchDesignSystem() {
        val glass = SimpanGlassTokens.default

        assertEquals(0.60f, glass.subtleContainerAlpha)
        assertEquals(0.76f, glass.floatingContainerAlpha)
        assertEquals(0.90f, glass.borderAlpha)
        assertEquals(0.05f, glass.scrimAlpha)
        assertEquals(8.dp, glass.floatingElevation)
    }

    @Test
    fun glassAlphasAreWithinValidRange() {
        val glass = SimpanGlassTokens.default

        listOf(
            glass.subtleContainerAlpha,
            glass.floatingContainerAlpha,
            glass.borderAlpha,
            glass.scrimAlpha,
        ).forEach { alpha ->
            assertTrue("alpha $alpha out of range", alpha in 0f..1f)
        }
    }
}
