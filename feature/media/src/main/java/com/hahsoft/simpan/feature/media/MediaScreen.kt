package com.hahsoft.simpan.feature.media

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.hahsoft.simpan.core.designsystem.component.button.SimpanIconButton
import com.hahsoft.simpan.core.designsystem.component.card.SimpanInteractiveCard
import com.hahsoft.simpan.core.designsystem.component.text.SimpanText
import com.hahsoft.simpan.core.designsystem.component.text.SimpanTextStyle
import com.hahsoft.simpan.core.designsystem.primitive.GlassLevel
import com.hahsoft.simpan.core.designsystem.primitive.GlassSurface
import com.hahsoft.simpan.core.designsystem.primitive.GradientCanvas
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme
import com.hahsoft.simpan.core.domain.media.MediaItem

@Composable
fun MediaScreen(
    state: MediaUiState,
    onRefresh: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    GradientCanvas(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            MediaTopBar(onRefresh = onRefresh, onBack = onBack)
            LazyColumn(
                modifier =
                    Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .navigationBarsPadding(),
                contentPadding =
                    PaddingValues(
                        start = SimpanTheme.spacing.pageMargin,
                        end = SimpanTheme.spacing.pageMargin,
                        top = SimpanTheme.spacing.lg,
                        bottom = SimpanTheme.spacing.lg,
                    ),
                verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.md),
            ) {
                if (state.items.isEmpty()) {
                    item {
                        SimpanText(
                            text = "Belum ada media tersimpan",
                            style = SimpanTextStyle.BodyLarge,
                            color = SimpanTheme.colors.onSurfaceVariant,
                        )
                    }
                }
                items(state.items, key = { it.id }) { media ->
                    SimpanInteractiveCard(
                        title = media.title,
                        meta = "${media.source} • ${media.duration} • ${media.sizeLabel}",
                        onClick = {},
                        media = {
                            Icon(
                                imageVector = Icons.Outlined.PlayCircle,
                                contentDescription = null,
                                tint = SimpanTheme.colors.onSurfaceVariant,
                            )
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun MediaTopBar(
    onRefresh: () -> Unit,
    onBack: () -> Unit,
) {
    GlassSurface(
        modifier = Modifier.fillMaxWidth(),
        level = GlassLevel.Floating,
        shape =
            RoundedCornerShape(
                bottomStart = SimpanTheme.shapes.xl,
                bottomEnd = SimpanTheme.shapes.xl,
            ),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(
                        horizontal = SimpanTheme.spacing.pageMargin,
                        vertical = SimpanTheme.spacing.sm,
                    ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.md),
        ) {
            SimpanIconButton(
                onClick = onBack,
                contentDescription = "Kembali",
                icon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = null,
                    )
                },
            )
            SimpanText(
                text = "Media",
                style = SimpanTextStyle.HeadlineMedium,
                color = SimpanTheme.colors.onSurface,
                modifier = Modifier.weight(1f),
            )
            SimpanIconButton(
                onClick = onRefresh,
                contentDescription = "Muat ulang media",
                icon = {
                    Icon(
                        imageVector = Icons.Outlined.Refresh,
                        contentDescription = null,
                    )
                },
            )
        }
    }
}

private val SampleItems =
    listOf(
        MediaItem(1L, "TikTok Clip", "TikTok", "00:24", "14.2 MB"),
        MediaItem(2L, "Instagram Carousel", "Instagram", "4 slide", "8.6 MB"),
        MediaItem(3L, "X Video", "X", "01:12", "22.4 MB"),
    )

@Preview(name = "Media Light", showBackground = true)
@Composable
private fun MediaScreenLightPreview() {
    SimpanTheme(darkTheme = false) {
        MediaScreen(
            state = MediaUiState(items = SampleItems),
            onRefresh = {},
            onBack = {},
        )
    }
}

@Preview(
    name = "Media Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun MediaScreenDarkPreview() {
    SimpanTheme(darkTheme = true) {
        MediaScreen(
            state = MediaUiState(items = SampleItems),
            onRefresh = {},
            onBack = {},
        )
    }
}
