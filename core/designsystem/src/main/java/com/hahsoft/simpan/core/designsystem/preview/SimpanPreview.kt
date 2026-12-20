package com.hahsoft.simpan.core.designsystem.preview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.hahsoft.simpan.core.designsystem.primitive.GradientCanvas
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

@Composable
internal fun SimpanPreviewSurface(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    GradientCanvas(modifier = modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(SimpanTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.lg),
            content = content,
        )
    }
}

object PreviewData {
    const val PRIMARY_ACTION = "Simpan ke Galeri"
    const val SECONDARY_ACTION = "Paste Link"
    const val URL_PLACEHOLDER = "Tempel tautan TikTok, X, atau IG..."
}
