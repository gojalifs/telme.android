package com.hahsoft.simpan.core.designsystem.primitive

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Shape
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

enum class GlassLevel {
    Subtle,
    Floating,
}

@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    level: GlassLevel = GlassLevel.Subtle,
    shape: Shape = RoundedCornerShape(SimpanTheme.shapes.lg),
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = SimpanTheme.colors
    val glass = SimpanTheme.glass
    val containerAlpha =
        when (level) {
            GlassLevel.Subtle -> glass.subtleContainerAlpha
            GlassLevel.Floating -> glass.floatingContainerAlpha
        }
    val shadowModifier =
        if (level == GlassLevel.Floating) {
            Modifier.shadow(elevation = glass.floatingElevation, shape = shape, clip = false)
        } else {
            Modifier
        }

    Box(
        modifier =
            modifier
                .then(shadowModifier)
                .clip(shape)
                .background(colors.surface.copy(alpha = containerAlpha))
                .background(colors.background.copy(alpha = glass.scrimAlpha))
                .hairlineBorder(
                    color = colors.outline.copy(alpha = glass.borderAlpha),
                    shape = shape,
                ),
        content = content,
    )
}
