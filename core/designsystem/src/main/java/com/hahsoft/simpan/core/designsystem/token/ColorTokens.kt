package com.hahsoft.simpan.core.designsystem.token

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class SimpanColors(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val surfaceContainerLow: Color,
    val surfaceContainer: Color,
    val outline: Color,
    val outlineVariant: Color,
    val error: Color,
    val onError: Color,
    val errorSoft: Color,
    val onErrorSoft: Color,
    val info: Color,
    val onInfo: Color,
    val success: Color,
    val onSuccess: Color,
    val warning: Color,
    val onWarning: Color,
    val outgoingBubble: Color,
    val onOutgoingBubble: Color,
    val incomingBubble: Color,
    val onIncomingBubble: Color,
    val canvasGradient: List<Color>,
)

object SimpanColorTokens {
    private val lightGradient =
        listOf(
            Color(0xFFE3F2FD),
            Color(0xFFF3E5F5),
        )
    private val darkGradient =
        listOf(
            Color(0xFF1A237E),
            Color(0xFF4A148C),
        )

    val light =
        SimpanColors(
            primary = Color(0xFF4361EE),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFDCE8FC),
            onPrimaryContainer = Color(0xFF182232),
            secondary = Color(0xFF5B7CFA),
            onSecondary = Color(0xFF1E1E1E),
            background = Color(0xFFF4F6FA),
            onBackground = Color(0xFF182232),
            surface = Color(0xFFFFFFFF),
            onSurface = Color(0xFF182232),
            surfaceVariant = Color(0xFFEEF2F7),
            onSurfaceVariant = Color(0xFF475569),
            surfaceContainerLow = Color(0xFFF8F9FB),
            surfaceContainer = Color(0xFFEEF1F6),
            outline = Color(0xFFDCE3EE),
            outlineVariant = Color(0xFFCBD5E1),
            error = Color(0xFFC62828),
            onError = Color(0xFFFFFFFF),
            errorSoft = Color(0xFFFFE1E6),
            onErrorSoft = Color(0xFF5C1B28),
            info = Color(0xFFDDF0FF),
            onInfo = Color(0xFF0F354D),
            success = Color(0xFFDDF4E7),
            onSuccess = Color(0xFF123D28),
            warning = Color(0xFFFFF0D4),
            onWarning = Color(0xFF4D350A),
            outgoingBubble = Color(0xFFDCE8FC),
            onOutgoingBubble = Color(0xFF182232),
            incomingBubble = Color(0xFFF8F9FB),
            onIncomingBubble = Color(0xFF1C2430),
            canvasGradient = lightGradient,
        )

    val dark =
        SimpanColors(
            primary = Color(0xFF8EA4FF),
            onPrimary = Color(0xFF111827),
            primaryContainer = Color(0xFF293B5C),
            onPrimaryContainer = Color(0xFFEAF0FA),
            secondary = Color(0xFF738DF5),
            onSecondary = Color(0xFF111827),
            background = Color(0xFF12161F),
            onBackground = Color(0xFFEAF0FA),
            surface = Color(0xFF202838),
            onSurface = Color(0xFFEAF0FA),
            surfaceVariant = Color(0xFF181E2B),
            onSurfaceVariant = Color(0xFF94A3B8),
            surfaceContainerLow = Color(0xFF1C2331),
            surfaceContainer = Color(0xFF242D3F),
            outline = Color(0xFF33415C),
            outlineVariant = Color(0xFF2A364D),
            error = Color(0xFFFF8A80),
            onError = Color(0xFF12161F),
            errorSoft = Color(0xFF4A222B),
            onErrorSoft = Color(0xFFFECDD3),
            info = Color(0xFF1E3A4C),
            onInfo = Color(0xFFBAE6FD),
            success = Color(0xFF1C3B2E),
            onSuccess = Color(0xFFA7F3D0),
            warning = Color(0xFF473619),
            onWarning = Color(0xFFFDE68A),
            outgoingBubble = Color(0xFF293B5C),
            onOutgoingBubble = Color(0xFFEAF0FA),
            incomingBubble = Color(0xFF1C2331),
            onIncomingBubble = Color(0xFFE2E8F0),
            canvasGradient = darkGradient,
        )
}
