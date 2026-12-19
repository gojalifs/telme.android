package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Test

class SpacingShapeTokensTest {
    @Test
    fun spacingTokensMatchDesignSystem() {
        val spacing = SimpanSpacingTokens.default

        assertEquals(4.dp, spacing.gutterXs)
        assertEquals(8.dp, spacing.sm)
        assertEquals(12.dp, spacing.md)
        assertEquals(16.dp, spacing.lg)
        assertEquals(24.dp, spacing.xl)
        assertEquals(32.dp, spacing.section)
        assertEquals(16.dp, spacing.pageMargin)
    }

    @Test
    fun shapeTokensMatchDesignSystem() {
        val shapes = SimpanShapeTokens.default

        assertEquals(6.dp, shapes.sm)
        assertEquals(10.dp, shapes.default)
        assertEquals(12.dp, shapes.md)
        assertEquals(16.dp, shapes.lg)
        assertEquals(20.dp, shapes.xl)
        assertEquals(24.dp, shapes.twoXl)
        assertEquals(9999.dp, shapes.full)
    }
}
