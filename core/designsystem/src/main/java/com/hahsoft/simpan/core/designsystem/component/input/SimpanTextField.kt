package com.hahsoft.simpan.core.designsystem.component.input

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.hahsoft.simpan.core.designsystem.component.text.SimpanText
import com.hahsoft.simpan.core.designsystem.component.text.SimpanTextStyle
import com.hahsoft.simpan.core.designsystem.preview.PreviewData
import com.hahsoft.simpan.core.designsystem.preview.SimpanPreviewSurface
import com.hahsoft.simpan.core.designsystem.primitive.HairlineBorder
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

enum class SimpanTextFieldVariant {
    Text,
    Pill,
    Url,
}

@Composable
fun SimpanTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    hint: String? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    variant: SimpanTextFieldVariant = SimpanTextFieldVariant.Text,
    enabled: Boolean = true,
    isError: Boolean = false,
    singleLine: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    val colors = SimpanTheme.colors
    val glass = SimpanTheme.glass
    val sizes = SimpanTheme.sizes
    val spacing = SimpanTheme.spacing
    val state = SimpanTheme.state
    val typography = SimpanTheme.typography

    val interactionSource = remember { MutableInteractionSource() }
    val focused by interactionSource.collectIsFocusedAsState()
    val shape =
        RoundedCornerShape(
            if (variant == SimpanTextFieldVariant.Text) {
                SimpanTheme.shapes.lg
            } else {
                SimpanTheme.shapes.full
            },
        )
    val borderColor =
        when {
            isError -> colors.error
            focused && enabled -> colors.primary
            else -> colors.outline
        }
    val textAlpha = if (enabled) 1f else state.disabledAlpha
    val inputTextStyle =
        (
            if (variant == SimpanTextFieldVariant.Url) {
                typography.monoSmall
            } else {
                typography.bodyLarge
            }
        ).copy(color = colors.onSurface.copy(alpha = textAlpha))
    val containerColor =
        colors.surface.copy(
            alpha = if (enabled) glass.floatingContainerAlpha else state.disabledAlpha,
        )
    val borderWidth = if (focused && enabled) HairlineBorder.width * 2 else HairlineBorder.width
    val horizontalStartPadding = if (leadingIcon != null) spacing.md else spacing.lg

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(spacing.gutterXs),
    ) {
        if (label != null) {
            SimpanText(
                text = label,
                style = SimpanTextStyle.LabelLarge,
                color = colors.onSurface.copy(alpha = textAlpha),
            )
        }
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = singleLine,
            textStyle = inputTextStyle,
            cursorBrush = SolidColor(colors.primary),
            interactionSource = interactionSource,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            decorationBox = { innerTextField ->
                Row(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(containerColor)
                            .border(
                                width = borderWidth,
                                color = borderColor.copy(alpha = if (enabled) 1f else state.disabledAlpha),
                                shape = shape,
                            ).padding(
                                start = horizontalStartPadding,
                                end = spacing.lg,
                                top = spacing.md,
                                bottom = spacing.md,
                            ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(spacing.sm),
                ) {
                    if (leadingIcon != null) {
                        CompositionLocalProvider(
                            LocalContentColor provides colors.onSurfaceVariant.copy(alpha = textAlpha),
                        ) {
                            Box(
                                modifier = Modifier.size(sizes.iconLarge),
                                contentAlignment = Alignment.Center,
                            ) {
                                leadingIcon()
                            }
                        }
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        if (value.isEmpty() && placeholder != null) {
                            SimpanText(
                                text = placeholder,
                                style = SimpanTextStyle.BodyLarge,
                                color = colors.onSurfaceVariant.copy(alpha = textAlpha),
                            )
                        }
                        innerTextField()
                    }
                }
            },
        )
        if (hint != null) {
            SimpanText(
                text = hint,
                style = SimpanTextStyle.BodyMedium,
                color = if (isError) colors.error else colors.onSurfaceVariant.copy(alpha = textAlpha),
            )
        }
    }
}

@Composable
private fun SimpanTextFieldPreviewContent() {
    SimpanTextField(
        value = "",
        onValueChange = {},
        label = "Nama Platform / Aplikasi",
        placeholder = "Contoh: Threads, Pinterest, YouTube Shorts",
        hint = "Wajib diisi untuk mengajukan dukungan baru.",
    )
    SimpanTextField(
        value = "https://www.tiktok.com/@simpan/video/123",
        onValueChange = {},
        label = "Tautan Media",
        placeholder = PreviewData.URL_PLACEHOLDER,
        hint = "Mendukung link langsung atau hasil share dari aplikasi lain.",
        variant = SimpanTextFieldVariant.Url,
        leadingIcon = {
            Icon(
                imageVector = Icons.Outlined.Link,
                contentDescription = null,
            )
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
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
    SimpanTextField(
        value = "",
        onValueChange = {},
        label = "Disabled",
        placeholder = "Tidak dapat diubah",
        enabled = false,
    )
    SimpanTextField(
        value = "https://unsupported.example.com",
        onValueChange = {},
        label = "Error",
        hint = "Platform belum didukung.",
        isError = true,
    )
}

@Preview(name = "Simpan TextField Light", showBackground = true)
@Composable
private fun SimpanTextFieldLightPreview() {
    SimpanTheme(darkTheme = false) {
        SimpanPreviewSurface {
            SimpanTextFieldPreviewContent()
        }
    }
}

@Preview(
    name = "Simpan TextField Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun SimpanTextFieldDarkPreview() {
    SimpanTheme(darkTheme = true) {
        SimpanPreviewSurface {
            SimpanTextFieldPreviewContent()
        }
    }
}
