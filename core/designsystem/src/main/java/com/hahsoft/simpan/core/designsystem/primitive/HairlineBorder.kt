package com.hahsoft.simpan.core.designsystem.primitive

import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

object HairlineBorder {
    val width: Dp
        @Composable @ReadOnlyComposable
        get() = with(LocalDensity.current) { 1f.toDp() }
}

@Composable
fun Modifier.hairlineBorder(
    color: Color = SimpanTheme.colors.outline,
    shape: Shape = RectangleShape,
): Modifier =
    border(
        width = HairlineBorder.width,
        color = color,
        shape = shape,
    )
