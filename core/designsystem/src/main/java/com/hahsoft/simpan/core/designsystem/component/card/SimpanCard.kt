package com.hahsoft.simpan.core.designsystem.component.card

import android.content.res.Configuration
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanBadge
import com.hahsoft.simpan.core.designsystem.component.badge.SimpanBadgeTone
import com.hahsoft.simpan.core.designsystem.component.button.SimpanButton
import com.hahsoft.simpan.core.designsystem.component.text.SimpanText
import com.hahsoft.simpan.core.designsystem.component.text.SimpanTextStyle
import com.hahsoft.simpan.core.designsystem.preview.PreviewData
import com.hahsoft.simpan.core.designsystem.preview.SimpanPreviewSurface
import com.hahsoft.simpan.core.designsystem.primitive.hairlineBorder
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

enum class SimpanCardTone {
    Elevated,
    Action,
}

@Composable
fun SimpanCard(
    modifier: Modifier = Modifier,
    tone: SimpanCardTone = SimpanCardTone.Elevated,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = SimpanTheme.colors
    val shape: Shape = RoundedCornerShape(SimpanTheme.shapes.xl)
    val containerColor =
        when (tone) {
            SimpanCardTone.Elevated -> colors.surface
            SimpanCardTone.Action -> colors.incomingBubble
        }
    val interactionSource = remember { MutableInteractionSource() }
    val clickableModifier =
        if (onClick != null) {
            Modifier.clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = onClick,
            )
        } else {
            Modifier
        }

    Box(
        modifier =
            modifier
                .shadow(
                    elevation = SimpanTheme.sizes.smallElevation,
                    shape = shape,
                    clip = false,
                ).clip(shape)
                .background(
                    containerColor.copy(alpha = SimpanTheme.glass.floatingContainerAlpha),
                ).hairlineBorder(color = colors.outline, shape = shape)
                .then(clickableModifier)
                .padding(SimpanTheme.spacing.lg),
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.md),
            content = content,
        )
    }
}

@Composable
fun SimpanInteractiveCard(
    title: String,
    meta: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    media: (@Composable () -> Unit)? = null,
) {
    val colors = SimpanTheme.colors
    val state = SimpanTheme.state
    val shape: Shape = RoundedCornerShape(SimpanTheme.shapes.lg)
    val mediaShape: Shape = RoundedCornerShape(SimpanTheme.shapes.md)
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    val pressed by interactionSource.collectIsPressedAsState()
    val borderColor =
        when {
            !enabled -> colors.outline.copy(alpha = state.disabledAlpha)
            hovered || pressed -> colors.primary
            else -> colors.outline
        }

    Column(
        modifier =
            modifier
                .width(SimpanTheme.sizes.cardInteractiveWidth)
                .alpha(if (enabled) 1f else state.disabledAlpha)
                .clip(shape)
                .background(colors.surface.copy(alpha = SimpanTheme.glass.floatingContainerAlpha))
                .hairlineBorder(color = borderColor, shape = shape)
                .clickable(
                    interactionSource = interactionSource,
                    indication = LocalIndication.current,
                    enabled = enabled,
                    role = Role.Button,
                    onClick = onClick,
                ).padding(SimpanTheme.spacing.sm),
        verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.sm),
    ) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(SimpanTheme.sizes.cardInteractiveMediaHeight)
                    .clip(mediaShape)
                    .background(colors.surfaceContainer),
            contentAlignment = Alignment.Center,
        ) {
            if (media != null) {
                media()
            }
        }
        Column(
            modifier = Modifier.padding(horizontal = SimpanTheme.spacing.gutterXs),
            verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.gutterXs),
        ) {
            SimpanText(
                text = title,
                style = SimpanTextStyle.LabelLarge,
                color = colors.onSurface,
            )
            SimpanText(
                text = meta,
                style = SimpanTextStyle.MonoSmall,
                color = colors.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun SimpanCardPreviewContent() {
    SimpanCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SimpanText(
                text = "Video Siap Disimpan",
                style = SimpanTextStyle.TitleMedium,
                color = SimpanTheme.colors.onSurface,
                modifier = Modifier.weight(1f),
            )
            SimpanBadge(
                text = "Saved to Gallery",
                tone = SimpanBadgeTone.Success,
            )
        }
        SimpanText(
            text = "Resolusi 1080p • 14.2 MB • Tersimpan otomatis ke album simpan!",
            style = SimpanTextStyle.BodyLarge,
            color = SimpanTheme.colors.onSurfaceVariant,
        )
    }

    SimpanCard(tone = SimpanCardTone.Action) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SimpanText(
                text = "Instagram Carousel",
                style = SimpanTextStyle.TitleMedium,
                color = SimpanTheme.colors.onIncomingBubble,
                modifier = Modifier.weight(1f),
            )
            SimpanText(
                text = "4 slide",
                style = SimpanTextStyle.MonoSmall,
                color = SimpanTheme.colors.onSurfaceVariant,
            )
        }
        SimpanText(
            text = "Unduhan selesai. Ketuk tombol di bawah untuk menyimpan manual ke galeri HP.",
            style = SimpanTextStyle.BodyLarge,
            color = SimpanTheme.colors.onSurfaceVariant,
        )
        SimpanButton(
            text = PreviewData.PRIMARY_ACTION,
            onClick = {},
        )
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.md),
    ) {
        SimpanInteractiveCard(
            title = "TikTok Clip",
            meta = "00:24",
            onClick = {},
            media = {
                Icon(
                    imageVector = Icons.Outlined.PlayCircle,
                    contentDescription = null,
                    tint = SimpanTheme.colors.onSurfaceVariant,
                )
            },
        )
        SimpanInteractiveCard(
            title = "Disabled Clip",
            meta = "00:10",
            onClick = {},
            enabled = false,
        )
    }
}

@Preview(name = "Simpan Card Light", showBackground = true)
@Composable
private fun SimpanCardLightPreview() {
    SimpanTheme(darkTheme = false) {
        SimpanPreviewSurface {
            SimpanCardPreviewContent()
        }
    }
}

@Preview(
    name = "Simpan Card Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun SimpanCardDarkPreview() {
    SimpanTheme(darkTheme = true) {
        SimpanPreviewSurface {
            SimpanCardPreviewContent()
        }
    }
}
