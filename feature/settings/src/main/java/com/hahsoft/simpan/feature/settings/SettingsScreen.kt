package com.hahsoft.simpan.feature.settings

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.hahsoft.simpan.core.designsystem.component.button.SimpanButton
import com.hahsoft.simpan.core.designsystem.component.button.SimpanButtonVariant
import com.hahsoft.simpan.core.designsystem.component.button.SimpanIconButton
import com.hahsoft.simpan.core.designsystem.component.card.SimpanCard
import com.hahsoft.simpan.core.designsystem.component.text.SimpanText
import com.hahsoft.simpan.core.designsystem.component.text.SimpanTextStyle
import com.hahsoft.simpan.core.designsystem.primitive.GlassLevel
import com.hahsoft.simpan.core.designsystem.primitive.GlassSurface
import com.hahsoft.simpan.core.designsystem.primitive.GradientCanvas
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme
import com.hahsoft.simpan.core.domain.settings.VideoQuality

@Composable
fun SettingsScreen(
    state: SettingsUiState,
    onAutoSaveChange: (Boolean) -> Unit,
    onVideoQualityChange: (VideoQuality) -> Unit,
    onDarkThemeChange: (Boolean) -> Unit,
    onOpenMedia: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    GradientCanvas(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            SettingsTopBar(onBack = onBack)
            Column(
                modifier =
                    Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .navigationBarsPadding()
                        .padding(
                            horizontal = SimpanTheme.spacing.pageMargin,
                            vertical = SimpanTheme.spacing.lg,
                        ),
                verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.md),
            ) {
                SimpanCard {
                    SettingsToggleRow(
                        title = "Simpan otomatis",
                        subtitle = "Simpan setiap unduhan ke galeri",
                        checked = state.autoSave,
                        onCheckedChange = onAutoSaveChange,
                    )
                }
                SimpanCard {
                    SimpanText(
                        text = "Kualitas video",
                        style = SimpanTextStyle.TitleMedium,
                        color = SimpanTheme.colors.onSurface,
                    )
                    SimpanText(
                        text = "Pilih resolusi unduhan default",
                        style = SimpanTextStyle.BodyMedium,
                        color = SimpanTheme.colors.onSurfaceVariant,
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.sm),
                    ) {
                        VideoQuality.entries.forEach { quality ->
                            SimpanButton(
                                text = quality.label,
                                onClick = { onVideoQualityChange(quality) },
                                variant =
                                    if (state.videoQuality == quality) {
                                        SimpanButtonVariant.Primary
                                    } else {
                                        SimpanButtonVariant.Secondary
                                    },
                            )
                        }
                    }
                }
                SimpanCard {
                    SettingsToggleRow(
                        title = "Tema gelap",
                        subtitle = "Gunakan palet nocturne",
                        checked = state.darkTheme,
                        onCheckedChange = onDarkThemeChange,
                    )
                }
                SimpanCard {
                    SimpanText(
                        text = "Media tersimpan",
                        style = SimpanTextStyle.TitleMedium,
                        color = SimpanTheme.colors.onSurface,
                    )
                    SimpanText(
                        text = "Lihat dan kelola semua konten yang sudah disimpan",
                        style = SimpanTextStyle.BodyMedium,
                        color = SimpanTheme.colors.onSurfaceVariant,
                    )
                    SimpanButton(
                        text = "Buka Media",
                        onClick = onOpenMedia,
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsTopBar(onBack: () -> Unit) {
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
                text = "Pengaturan",
                style = SimpanTextStyle.HeadlineMedium,
                color = SimpanTheme.colors.onSurface,
            )
        }
    }
}

@Composable
private fun SettingsToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    val colors = SimpanTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.md),
    ) {
        Column(modifier = Modifier.weight(1f)) {
            SimpanText(
                text = title,
                style = SimpanTextStyle.TitleMedium,
                color = colors.onSurface,
            )
            SimpanText(
                text = subtitle,
                style = SimpanTextStyle.BodyMedium,
                color = colors.onSurfaceVariant,
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors =
                SwitchDefaults.colors(
                    checkedThumbColor = colors.onPrimary,
                    checkedTrackColor = colors.primary,
                    uncheckedThumbColor = colors.outline,
                    uncheckedTrackColor = colors.surfaceVariant,
                ),
        )
    }
}

private val VideoQuality.label: String
    get() =
        when (this) {
            VideoQuality.Quality720p -> "720p"
            VideoQuality.Quality1080p -> "1080p"
        }

@Preview(name = "Settings Light", showBackground = true)
@Composable
private fun SettingsScreenLightPreview() {
    SimpanTheme(darkTheme = false) {
        SettingsScreen(
            state = SettingsUiState(),
            onAutoSaveChange = {},
            onVideoQualityChange = {},
            onDarkThemeChange = {},
            onOpenMedia = {},
            onBack = {},
        )
    }
}

@Preview(
    name = "Settings Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun SettingsScreenDarkPreview() {
    SimpanTheme(darkTheme = true) {
        SettingsScreen(
            state = SettingsUiState(darkTheme = true),
            onAutoSaveChange = {},
            onVideoQualityChange = {},
            onDarkThemeChange = {},
            onOpenMedia = {},
            onBack = {},
        )
    }
}
