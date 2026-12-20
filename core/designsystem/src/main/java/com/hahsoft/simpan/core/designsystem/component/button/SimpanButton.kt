package com.hahsoft.simpan.core.designsystem.component.button

import android.content.res.Configuration
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import com.hahsoft.simpan.core.designsystem.component.text.SimpanText
import com.hahsoft.simpan.core.designsystem.component.text.SimpanTextStyle
import com.hahsoft.simpan.core.designsystem.preview.PreviewData
import com.hahsoft.simpan.core.designsystem.preview.SimpanPreviewSurface
import com.hahsoft.simpan.core.designsystem.primitive.hairlineBorder
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

enum class SimpanButtonVariant {
    Primary,
    Secondary,
}

@Composable
fun SimpanButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: SimpanButtonVariant = SimpanButtonVariant.Primary,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
) {
    val colors = SimpanTheme.colors
    val glass = SimpanTheme.glass
    val motion = SimpanTheme.motion
    val sizes = SimpanTheme.sizes
    val state = SimpanTheme.state
    val spacing = SimpanTheme.spacing
    val shape = RoundedCornerShape(SimpanTheme.shapes.full)

    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) state.pressedScale else 1f,
        animationSpec =
            tween(
                durationMillis = motion.stateChangeMs,
                easing = motion.stateChangeEasing,
            ),
        label = "SimpanButtonScale",
    )

    val isPrimary = variant == SimpanButtonVariant.Primary
    val containerColor =
        when {
            isPrimary && !enabled -> colors.primary.copy(alpha = state.disabledAlpha)
            isPrimary -> colors.primary
            !enabled -> colors.surface.copy(alpha = state.disabledAlpha)
            else -> colors.surface.copy(alpha = glass.floatingContainerAlpha)
        }
    val contentColor =
        when {
            isPrimary -> colors.onPrimary
            !enabled -> colors.onSurface.copy(alpha = state.disabledAlpha)
            else -> colors.onSurface
        }
    val horizontalPadding = if (isPrimary && leadingIcon == null) spacing.xl else spacing.lg
    val verticalPadding = if (isPrimary && leadingIcon == null) spacing.md else spacing.sm

    Box(
        modifier =
            modifier
                .minimumInteractiveComponentSize()
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }.then(
                    if (isPrimary && enabled) {
                        Modifier.shadow(
                            elevation = sizes.smallElevation,
                            shape = shape,
                            clip = false,
                        )
                    } else {
                        Modifier
                    },
                ).clip(shape)
                .background(containerColor)
                .then(
                    if (isPrimary) {
                        Modifier
                    } else {
                        Modifier.hairlineBorder(
                            color = if (enabled) colors.outline else colors.outline.copy(alpha = state.disabledAlpha),
                            shape = shape,
                        )
                    },
                ).clickable(
                    interactionSource = interactionSource,
                    indication = LocalIndication.current,
                    enabled = enabled,
                    role = Role.Button,
                    onClick = onClick,
                ).padding(horizontal = horizontalPadding, vertical = verticalPadding),
        contentAlignment = Alignment.Center,
    ) {
        CompositionLocalProvider(LocalContentColor provides contentColor) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing.sm),
            ) {
                if (leadingIcon != null) {
                    Box(
                        modifier = Modifier.size(sizes.iconMedium),
                        contentAlignment = Alignment.Center,
                    ) {
                        leadingIcon()
                    }
                }
                SimpanText(
                    text = text,
                    style = SimpanTextStyle.LabelLarge,
                    color = contentColor,
                )
            }
        }
    }
}

@Composable
fun SimpanIconButton(
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icon: @Composable () -> Unit,
) {
    val colors = SimpanTheme.colors
    val glass = SimpanTheme.glass
    val sizes = SimpanTheme.sizes
    val state = SimpanTheme.state
    val shape = CircleShape
    val containerColor =
        if (enabled) {
            colors.surface.copy(alpha = glass.floatingContainerAlpha)
        } else {
            colors.surface.copy(alpha = state.disabledAlpha)
        }
    val contentColor =
        if (enabled) {
            colors.onSurface
        } else {
            colors.onSurface.copy(alpha = state.disabledAlpha)
        }

    Box(
        modifier =
            modifier
                .minimumInteractiveComponentSize()
                .size(sizes.iconButton)
                .clip(shape)
                .background(containerColor)
                .hairlineBorder(
                    color = if (enabled) colors.outline else colors.outline.copy(alpha = state.disabledAlpha),
                    shape = shape,
                ).clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = LocalIndication.current,
                    enabled = enabled,
                    role = Role.Button,
                    onClick = onClick,
                ).semantics(mergeDescendants = true) {
                    this.contentDescription = contentDescription
                },
        contentAlignment = Alignment.Center,
    ) {
        CompositionLocalProvider(LocalContentColor provides contentColor) {
            Box(
                modifier = Modifier.size(sizes.iconLarge),
                contentAlignment = Alignment.Center,
            ) {
                icon()
            }
        }
    }
}

@Composable
private fun SimpanButtonPreviewContent() {
    SimpanPreviewSurface {
        SimpanButton(
            text = PreviewData.PRIMARY_ACTION,
            onClick = {},
        )
        SimpanButton(
            text = "Mengunduh...",
            onClick = {},
            enabled = false,
        )
        SimpanButton(
            text = PreviewData.SECONDARY_ACTION,
            onClick = {},
            variant = SimpanButtonVariant.Secondary,
        )
        SimpanButton(
            text = PreviewData.PRIMARY_ACTION,
            onClick = {},
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Download,
                    contentDescription = null,
                )
            },
        )
        SimpanIconButton(
            onClick = {},
            contentDescription = "Buka All Media",
            icon = {
                Icon(
                    imageVector = Icons.Outlined.PhotoLibrary,
                    contentDescription = null,
                )
            },
        )
    }
}

@Preview(name = "Simpan Button Light", showBackground = true)
@Composable
private fun SimpanButtonLightPreview() {
    SimpanTheme(darkTheme = false) {
        SimpanButtonPreviewContent()
    }
}

@Preview(
    name = "Simpan Button Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun SimpanButtonDarkPreview() {
    SimpanTheme(darkTheme = true) {
        SimpanButtonPreviewContent()
    }
}
