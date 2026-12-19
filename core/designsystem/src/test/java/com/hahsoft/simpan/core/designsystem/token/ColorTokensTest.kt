package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Test

class ColorTokensTest {
    @Test
    fun lightTokensMatchDesignSystem() {
        val colors = SimpanColorTokens.light

        assertEquals(Color(0xFF4361EE), colors.primary)
        assertEquals(Color(0xFFFFFFFF), colors.onPrimary)
        assertEquals(Color(0xFFDCE8FC), colors.primaryContainer)
        assertEquals(Color(0xFF182232), colors.onPrimaryContainer)
        assertEquals(Color(0xFF5B7CFA), colors.secondary)
        assertEquals(Color(0xFF1E1E1E), colors.onSecondary)
        assertEquals(Color(0xFFF4F6FA), colors.background)
        assertEquals(Color(0xFF182232), colors.onBackground)
        assertEquals(Color(0xFFFFFFFF), colors.surface)
        assertEquals(Color(0xFF182232), colors.onSurface)
        assertEquals(Color(0xFFEEF2F7), colors.surfaceVariant)
        assertEquals(Color(0xFF475569), colors.onSurfaceVariant)
        assertEquals(Color(0xFFF8F9FB), colors.surfaceContainerLow)
        assertEquals(Color(0xFFEEF1F6), colors.surfaceContainer)
        assertEquals(Color(0xFFDCE3EE), colors.outline)
        assertEquals(Color(0xFFCBD5E1), colors.outlineVariant)
        assertEquals(Color(0xFFFFE1E6), colors.errorSoft)
        assertEquals(Color(0xFF5C1B28), colors.onErrorSoft)
        assertEquals(Color(0xFFDDF0FF), colors.info)
        assertEquals(Color(0xFF0F354D), colors.onInfo)
        assertEquals(Color(0xFFDDF4E7), colors.success)
        assertEquals(Color(0xFF123D28), colors.onSuccess)
        assertEquals(Color(0xFFFFF0D4), colors.warning)
        assertEquals(Color(0xFF4D350A), colors.onWarning)
        assertEquals(Color(0xFFDCE8FC), colors.outgoingBubble)
        assertEquals(Color(0xFF182232), colors.onOutgoingBubble)
        assertEquals(Color(0xFFF8F9FB), colors.incomingBubble)
        assertEquals(Color(0xFF1C2430), colors.onIncomingBubble)
        assertEquals(listOf(Color(0xFFE3F2FD), Color(0xFFF3E5F5)), colors.canvasGradient)
    }

    @Test
    fun darkTokensMatchDesignSystem() {
        val colors = SimpanColorTokens.dark

        assertEquals(Color(0xFF8EA4FF), colors.primary)
        assertEquals(Color(0xFF111827), colors.onPrimary)
        assertEquals(Color(0xFF293B5C), colors.primaryContainer)
        assertEquals(Color(0xFFEAF0FA), colors.onPrimaryContainer)
        assertEquals(Color(0xFF738DF5), colors.secondary)
        assertEquals(Color(0xFF111827), colors.onSecondary)
        assertEquals(Color(0xFF12161F), colors.background)
        assertEquals(Color(0xFFEAF0FA), colors.onBackground)
        assertEquals(Color(0xFF202838), colors.surface)
        assertEquals(Color(0xFFEAF0FA), colors.onSurface)
        assertEquals(Color(0xFF181E2B), colors.surfaceVariant)
        assertEquals(Color(0xFF94A3B8), colors.onSurfaceVariant)
        assertEquals(Color(0xFF1C2331), colors.surfaceContainerLow)
        assertEquals(Color(0xFF242D3F), colors.surfaceContainer)
        assertEquals(Color(0xFF33415C), colors.outline)
        assertEquals(Color(0xFF2A364D), colors.outlineVariant)
        assertEquals(Color(0xFF4A222B), colors.errorSoft)
        assertEquals(Color(0xFFFECDD3), colors.onErrorSoft)
        assertEquals(Color(0xFF1E3A4C), colors.info)
        assertEquals(Color(0xFFBAE6FD), colors.onInfo)
        assertEquals(Color(0xFF1C3B2E), colors.success)
        assertEquals(Color(0xFFA7F3D0), colors.onSuccess)
        assertEquals(Color(0xFF473619), colors.warning)
        assertEquals(Color(0xFFFDE68A), colors.onWarning)
        assertEquals(Color(0xFF293B5C), colors.outgoingBubble)
        assertEquals(Color(0xFFEAF0FA), colors.onOutgoingBubble)
        assertEquals(Color(0xFF1C2331), colors.incomingBubble)
        assertEquals(Color(0xFFE2E8F0), colors.onIncomingBubble)
        assertEquals(listOf(Color(0xFF1A237E), Color(0xFF4A148C)), colors.canvasGradient)
    }
}
