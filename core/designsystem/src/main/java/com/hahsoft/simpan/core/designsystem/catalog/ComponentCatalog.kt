package com.hahsoft.simpan.core.designsystem.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanBadge
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanBadgeTone
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanDotBadge
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanNumericBadge
import com.hahsoft.simpan.core.designsystem.component.button.SimpanButton
import com.hahsoft.simpan.core.designsystem.component.button.SimpanButtonVariant
import com.hahsoft.simpan.core.designsystem.component.button.SimpanIconButton
import com.hahsoft.simpan.core.designsystem.component.card.SimpanCard
import com.hahsoft.simpan.core.designsystem.component.card.SimpanCardTone
import com.hahsoft.simpan.core.designsystem.component.input.SimpanTextField
import com.hahsoft.simpan.core.designsystem.component.input.SimpanTextFieldVariant
import com.hahsoft.simpan.core.designsystem.component.text.SimpanText
import com.hahsoft.simpan.core.designsystem.component.text.SimpanTextStyle
import com.hahsoft.simpan.core.designsystem.primitive.GradientCanvas
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

@Composable
fun ComponentCatalog(modifier: Modifier = Modifier) {
    val spacing = SimpanTheme.spacing
    val colors = SimpanTheme.colors

    GradientCanvas(modifier = modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(spacing.lg),
        ) {
            SimpanText(
                text = "simpan! Design System",
                style = SimpanTextStyle.HeadlineLarge,
                color = colors.onBackground,
            )
            CatalogButtons()
            CatalogBadges()
            CatalogBadgeIndicators()
            CatalogCards()
            CatalogInputs()
            CatalogTypography()
        }
    }
}

@Composable
private fun CatalogButtons() {
    val spacing = SimpanTheme.spacing

    Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.sm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SimpanButton(
            text = "Simpan ke Galeri",
            onClick = {},
        )
        SimpanButton(
            text = "Paste Link",
            onClick = {},
            variant = SimpanButtonVariant.Secondary,
        )
    }
}

@Composable
private fun CatalogBadges() {
    val spacing = SimpanTheme.spacing

    Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SimpanBadge(
                text = "Saved to Gallery",
                tone = SimpanBadgeTone.Success,
            )
            SimpanBadge(
                text = "Downloading 68%",
                tone = SimpanBadgeTone.Info,
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SimpanBadge(
                text = "Butuh Izin Galeri",
                tone = SimpanBadgeTone.Warning,
            )
            SimpanBadge(
                text = "Platform Belum Didukung",
                tone = SimpanBadgeTone.Error,
            )
        }
    }
}

@Composable
private fun CatalogBadgeIndicators() {
    val spacing = SimpanTheme.spacing

    Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.md),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SimpanNumericBadge(count = 3)
        SimpanNumericBadge(count = 120)
        SimpanDotBadge(contentDescription = "Terhubung")
        SimpanIconButton(
            onClick = {},
            contentDescription = "Cari",
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = null,
                )
            },
        )
    }
}

@Composable
private fun CatalogCards() {
    val colors = SimpanTheme.colors

    SimpanCard(tone = SimpanCardTone.Action) {
        SimpanText(
            text = "Instagram Carousel",
            style = SimpanTextStyle.TitleMedium,
            color = colors.onIncomingBubble,
        )
        SimpanText(
            text = "Unduhan selesai. Ketuk tombol di bawah untuk menyimpan manual ke galeri HP.",
            style = SimpanTextStyle.BodyLarge,
            color = colors.onSurfaceVariant,
        )
        SimpanButton(
            text = "Simpan ke Galeri",
            onClick = {},
        )
    }
}

@Composable
private fun CatalogInputs() {
    SimpanTextField(
        value = "https://www.tiktok.com/@simpan/video/123",
        onValueChange = {},
        label = "Tautan Media",
        placeholder = "Tempel tautan TikTok, X, atau IG...",
        variant = SimpanTextFieldVariant.Url,
        leadingIcon = {
            Icon(
                imageVector = Icons.Outlined.Link,
                contentDescription = null,
            )
        },
    )
    SimpanTextField(
        value = "",
        onValueChange = {},
        placeholder = "Tulis pesan...",
        variant = SimpanTextFieldVariant.Pill,
        leadingIcon = {
            Icon(
                imageVector = Icons.Outlined.Link,
                contentDescription = null,
            )
        },
    )
}

@Composable
private fun CatalogTypography() {
    val colors = SimpanTheme.colors

    SimpanText(
        text = "Title Medium",
        style = SimpanTextStyle.TitleMedium,
        color = colors.onBackground,
    )
    SimpanText(
        text = "Body Large — Tempel tautan untuk mengunduh foto dan video langsung ke galeri HP.",
        style = SimpanTextStyle.BodyLarge,
        color = colors.onSurface,
    )
    SimpanText(
        text = "LABEL LARGE",
        style = SimpanTextStyle.LabelLarge,
        color = colors.primary,
    )
    SimpanText(
        text = "00:24 • 14.2 MB",
        style = SimpanTextStyle.MonoSmall,
        color = colors.onSurfaceVariant,
    )
}
