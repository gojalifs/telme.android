package com.hahsoft.simpan.core.designsystem.component.text

import android.content.res.Configuration
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.hahsoft.simpan.core.designsystem.preview.SimpanPreviewSurface
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

enum class SimpanTextStyle {
    DisplayLarge,
    DisplayMedium,
    HeadlineLarge,
    HeadlineMedium,
    TitleMedium,
    BodyLarge,
    BodyMedium,
    LabelLarge,
    LabelSmall,
    MonoSmall,
}

@Composable
fun SimpanText(
    text: String,
    modifier: Modifier = Modifier,
    style: SimpanTextStyle = SimpanTextStyle.BodyLarge,
    color: Color = SimpanTheme.colors.onSurface,
    textAlign: TextAlign? = null,
    overflow: TextOverflow = TextOverflow.Clip,
    maxLines: Int = Int.MAX_VALUE,
) {
    val typography = SimpanTheme.typography
    val textStyle =
        when (style) {
            SimpanTextStyle.DisplayLarge -> typography.displayLarge
            SimpanTextStyle.DisplayMedium -> typography.displayMedium
            SimpanTextStyle.HeadlineLarge -> typography.headlineLarge
            SimpanTextStyle.HeadlineMedium -> typography.headlineMedium
            SimpanTextStyle.TitleMedium -> typography.titleMedium
            SimpanTextStyle.BodyLarge -> typography.bodyLarge
            SimpanTextStyle.BodyMedium -> typography.bodyMedium
            SimpanTextStyle.LabelLarge -> typography.labelLarge
            SimpanTextStyle.LabelSmall -> typography.labelSmall
            SimpanTextStyle.MonoSmall -> typography.monoSmall
        }

    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = textStyle,
        textAlign = textAlign,
        overflow = overflow,
        maxLines = maxLines,
    )
}

@Composable
private fun SimpanTextPreviewContent() {
    SimpanPreviewSurface {
        SimpanText(
            text = "simpan!",
            style = SimpanTextStyle.DisplayMedium,
            color = SimpanTheme.colors.onBackground,
        )
        SimpanText(
            text = "Headline Large",
            style = SimpanTextStyle.HeadlineLarge,
            color = SimpanTheme.colors.onBackground,
        )
        SimpanText(
            text = "Title Medium",
            style = SimpanTextStyle.TitleMedium,
            color = SimpanTheme.colors.onSurface,
        )
        SimpanText(
            text = "Tempel tautan TikTok, X, atau Instagram untuk mengunduh foto dan video langsung ke galeri HP.",
            style = SimpanTextStyle.BodyLarge,
            color = SimpanTheme.colors.onSurface,
        )
        SimpanText(
            text = "Auto Save ke Galeri",
            style = SimpanTextStyle.LabelLarge,
            color = SimpanTheme.colors.onSurface,
        )
        SimpanText(
            text = "00:24",
            style = SimpanTextStyle.MonoSmall,
            color = SimpanTheme.colors.onSurfaceVariant,
        )
    }
}

@Preview(name = "Simpan Text Light", showBackground = true)
@Composable
private fun SimpanTextLightPreview() {
    SimpanTheme(darkTheme = false) {
        SimpanTextPreviewContent()
    }
}

@Preview(
    name = "Simpan Text Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun SimpanTextDarkPreview() {
    SimpanTheme(darkTheme = true) {
        SimpanTextPreviewContent()
    }
}
