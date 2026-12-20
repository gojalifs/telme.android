package com.hahsoft.simpan.core.designsystem.component.badge

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Error
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import com.hahsoft.simpan.core.designsystem.component.text.SimpanText
import com.hahsoft.simpan.core.designsystem.component.text.SimpanTextStyle
import com.hahsoft.simpan.core.designsystem.preview.SimpanPreviewSurface
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

enum class SimpanBadgeTone {
    Info,
    Success,
    Warning,
    Error,
}

@Composable
fun SimpanBadge(
    text: String,
    modifier: Modifier = Modifier,
    tone: SimpanBadgeTone = SimpanBadgeTone.Info,
    leadingIcon: (@Composable () -> Unit)? = null,
) {
    val colors = SimpanTheme.colors
    val containerColor: Color
    val contentColor: Color
    when (tone) {
        SimpanBadgeTone.Info -> {
            containerColor = colors.info
            contentColor = colors.onInfo
        }

        SimpanBadgeTone.Success -> {
            containerColor = colors.success
            contentColor = colors.onSuccess
        }

        SimpanBadgeTone.Warning -> {
            containerColor = colors.warning
            contentColor = colors.onWarning
        }

        SimpanBadgeTone.Error -> {
            containerColor = colors.errorSoft
            contentColor = colors.onErrorSoft
        }
    }

    Row(
        modifier =
            modifier
                .clip(RoundedCornerShape(SimpanTheme.shapes.full))
                .background(containerColor)
                .padding(
                    horizontal = SimpanTheme.spacing.md,
                    vertical = SimpanTheme.spacing.gutterXs,
                ).semantics(mergeDescendants = true) {},
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.gutterXs),
    ) {
        if (leadingIcon != null) {
            CompositionLocalProvider(LocalContentColor provides contentColor) {
                Box(
                    modifier = Modifier.size(SimpanTheme.sizes.iconSmall),
                    contentAlignment = Alignment.Center,
                ) {
                    leadingIcon()
                }
            }
        }
        SimpanText(
            text = text,
            style = SimpanTextStyle.LabelSmall,
            color = contentColor,
        )
    }
}

@Composable
fun SimpanNumericBadge(
    count: Int,
    modifier: Modifier = Modifier,
    maxCount: Int = 99,
) {
    val displayText = if (count > maxCount) "$maxCount+" else count.toString()
    Box(
        modifier =
            modifier
                .height(SimpanTheme.sizes.badgeHeight)
                .widthIn(min = SimpanTheme.sizes.badgeMinWidth)
                .clip(RoundedCornerShape(SimpanTheme.shapes.full))
                .background(SimpanTheme.colors.primary)
                .padding(horizontal = SimpanTheme.spacing.gutterXs)
                .semantics(mergeDescendants = true) {},
        contentAlignment = Alignment.Center,
    ) {
        SimpanText(
            text = displayText,
            style = SimpanTextStyle.LabelSmall,
            color = SimpanTheme.colors.onPrimary,
        )
    }
}

@Composable
fun SimpanDotBadge(
    modifier: Modifier = Modifier,
    color: Color = SimpanTheme.colors.primary,
    contentDescription: String? = null,
) {
    Box(
        modifier =
            modifier
                .size(SimpanTheme.sizes.badgeDot)
                .clip(CircleShape)
                .background(color)
                .then(
                    if (contentDescription != null) {
                        Modifier.semantics {
                            this.contentDescription = contentDescription
                        }
                    } else {
                        Modifier
                    },
                ),
    )
}

@Composable
private fun SimpanBadgePreviewContent() {
    SimpanPreviewSurface {
        SimpanBadge(
            text = "Saved to Gallery",
            tone = SimpanBadgeTone.Success,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.CheckCircle,
                    contentDescription = null,
                )
            },
        )
        SimpanBadge(
            text = "Downloading 68%",
            tone = SimpanBadgeTone.Info,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Download,
                    contentDescription = null,
                )
            },
        )
        SimpanBadge(
            text = "Butuh Izin Galeri",
            tone = SimpanBadgeTone.Warning,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Warning,
                    contentDescription = null,
                )
            },
        )
        SimpanBadge(
            text = "Platform Belum Didukung",
            tone = SimpanBadgeTone.Error,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Error,
                    contentDescription = null,
                )
            },
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SimpanNumericBadge(count = 3)
            SimpanNumericBadge(count = 120)
            SimpanDotBadge(contentDescription = "Terhubung")
        }
    }
}

@Preview(name = "Simpan Badge Light", showBackground = true)
@Composable
private fun SimpanBadgeLightPreview() {
    SimpanTheme(darkTheme = false) {
        SimpanBadgePreviewContent()
    }
}

@Preview(
    name = "Simpan Badge Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun SimpanBadgeDarkPreview() {
    SimpanTheme(darkTheme = true) {
        SimpanBadgePreviewContent()
    }
}
