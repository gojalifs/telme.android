package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.pow

class ContrastTest {
    @Test
    fun lightColorPairsMeetWcagAa() {
        assertContrastPairs(SimpanColorTokens.light)
    }

    @Test
    fun darkColorPairsMeetWcagAa() {
        assertContrastPairs(SimpanColorTokens.dark)
    }

    private fun assertContrastPairs(colors: SimpanColors) {
        val pairs =
            listOf(
                "onPrimary/primary" to (colors.onPrimary to colors.primary),
                "onBackground/background" to (colors.onBackground to colors.background),
                "onSurface/surface" to (colors.onSurface to colors.surface),
                "onSurfaceVariant/surface" to (colors.onSurfaceVariant to colors.surface),
                "onSurfaceVariant/surfaceVariant" to (colors.onSurfaceVariant to colors.surfaceVariant),
                "onPrimaryContainer/primaryContainer" to (colors.onPrimaryContainer to colors.primaryContainer),
                "onSecondary/secondary" to (colors.onSecondary to colors.secondary),
                "onError/error" to (colors.onError to colors.error),
                "onErrorSoft/errorSoft" to (colors.onErrorSoft to colors.errorSoft),
                "onInfo/info" to (colors.onInfo to colors.info),
                "onSuccess/success" to (colors.onSuccess to colors.success),
                "onWarning/warning" to (colors.onWarning to colors.warning),
                "onOutgoingBubble/outgoingBubble" to (colors.onOutgoingBubble to colors.outgoingBubble),
                "onIncomingBubble/incomingBubble" to (colors.onIncomingBubble to colors.incomingBubble),
            )

        pairs.forEach { (name, pair) ->
            val ratio = contrastRatio(pair.first, pair.second)
            assertTrue("$name contrast $ratio < 4.5", ratio >= 4.5f)
        }
    }

    private fun contrastRatio(
        foreground: Color,
        background: Color,
    ): Float {
        val fg = relativeLuminance(foreground)
        val bg = relativeLuminance(background)
        val lighter = maxOf(fg, bg)
        val darker = minOf(fg, bg)
        return (lighter + 0.05f) / (darker + 0.05f)
    }

    private fun relativeLuminance(color: Color): Float {
        val argb = color.toArgb()
        val r = linearize(((argb shr 16) and 0xFF) / 255f)
        val g = linearize(((argb shr 8) and 0xFF) / 255f)
        val b = linearize((argb and 0xFF) / 255f)
        return 0.2126f * r + 0.7152f * g + 0.0722f * b
    }

    private fun linearize(channel: Float): Float =
        if (channel <= 0.03928f) channel / 12.92f else ((channel + 0.055f) / 1.055f).pow(2.4f)
}
