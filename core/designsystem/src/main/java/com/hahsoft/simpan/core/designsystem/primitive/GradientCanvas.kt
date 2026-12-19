package com.hahsoft.simpan.core.designsystem.primitive

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

@Composable
fun GradientCanvas(
    modifier: Modifier = Modifier,
    colors: List<Color> = SimpanTheme.colors.canvasGradient,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier.background(Brush.verticalGradient(colors)),
        content = content,
    )
}
