package com.hahsoft.simpan.core.designsystem.theme

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.hahsoft.simpan.core.designsystem.token.SimpanColorTokens
import com.hahsoft.simpan.core.designsystem.token.SimpanColors
import com.hahsoft.simpan.core.designsystem.token.SimpanGlass
import com.hahsoft.simpan.core.designsystem.token.SimpanGlassTokens
import com.hahsoft.simpan.core.designsystem.token.SimpanMotion
import com.hahsoft.simpan.core.designsystem.token.SimpanMotionTokens
import com.hahsoft.simpan.core.designsystem.token.SimpanShapeTokens
import com.hahsoft.simpan.core.designsystem.token.SimpanShapes
import com.hahsoft.simpan.core.designsystem.token.SimpanSizes
import com.hahsoft.simpan.core.designsystem.token.SimpanSizesTokens
import com.hahsoft.simpan.core.designsystem.token.SimpanSpacing
import com.hahsoft.simpan.core.designsystem.token.SimpanSpacingTokens
import com.hahsoft.simpan.core.designsystem.token.SimpanState
import com.hahsoft.simpan.core.designsystem.token.SimpanStateTokens
import com.hahsoft.simpan.core.designsystem.token.SimpanTypographyTokens

@Composable
fun SimpanTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) SimpanColorTokens.dark else SimpanColorTokens.light
    val typography = SimpanTypographyTokens.default.toSimpanTypography()
    val spacing = SimpanSpacingTokens.default
    val shapes = SimpanShapeTokens.default
    val motion = SimpanMotionTokens.default
    val glass = SimpanGlassTokens.default
    val sizes = SimpanSizesTokens.default
    val state = SimpanStateTokens.default

    CompositionLocalProvider(
        LocalSimpanColors provides colors,
        LocalSimpanTypography provides typography,
        LocalSimpanSpacing provides spacing,
        LocalSimpanShapes provides shapes,
        LocalSimpanMotion provides motion,
        LocalSimpanGlass provides glass,
        LocalSimpanSizes provides sizes,
        LocalSimpanState provides state,
    ) {
        MaterialTheme(
            colorScheme = colors.toColorScheme(darkTheme),
            typography = typography.toMaterialTypography(),
            shapes = shapes.toMaterialShapes(),
            content = content,
        )
    }
}

object SimpanTheme {
    val colors: SimpanColors
        @Composable @ReadOnlyComposable
        get() = LocalSimpanColors.current

    val typography: SimpanTypography
        @Composable @ReadOnlyComposable
        get() = LocalSimpanTypography.current

    val spacing: SimpanSpacing
        @Composable @ReadOnlyComposable
        get() = LocalSimpanSpacing.current

    val shapes: SimpanShapes
        @Composable @ReadOnlyComposable
        get() = LocalSimpanShapes.current

    val motion: SimpanMotion
        @Composable @ReadOnlyComposable
        get() = LocalSimpanMotion.current

    val glass: SimpanGlass
        @Composable @ReadOnlyComposable
        get() = LocalSimpanGlass.current

    val sizes: SimpanSizes
        @Composable @ReadOnlyComposable
        get() = LocalSimpanSizes.current

    val state: SimpanState
        @Composable @ReadOnlyComposable
        get() = LocalSimpanState.current
}

private fun SimpanColors.toColorScheme(darkTheme: Boolean): ColorScheme {
    val base = if (darkTheme) darkColorScheme() else lightColorScheme()
    return base.copy(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,
        inversePrimary = primaryContainer,
        secondary = secondary,
        onSecondary = onSecondary,
        secondaryContainer = primaryContainer,
        onSecondaryContainer = onPrimaryContainer,
        tertiary = secondary,
        onTertiary = onSecondary,
        tertiaryContainer = primaryContainer,
        onTertiaryContainer = onPrimaryContainer,
        background = background,
        onBackground = onBackground,
        surface = surface,
        onSurface = onSurface,
        surfaceVariant = surfaceVariant,
        onSurfaceVariant = onSurfaceVariant,
        surfaceTint = primary,
        surfaceContainerLowest = surfaceContainerLow,
        surfaceContainerLow = surfaceContainerLow,
        surfaceContainer = surfaceContainer,
        surfaceContainerHigh = surfaceContainer,
        surfaceContainerHighest = surfaceContainer,
        inverseSurface = onBackground,
        inverseOnSurface = background,
        error = error,
        onError = onError,
        errorContainer = errorSoft,
        onErrorContainer = onErrorSoft,
        outline = outline,
        outlineVariant = outlineVariant,
    )
}

private fun SimpanShapes.toMaterialShapes(): Shapes =
    Shapes(
        extraSmall = RoundedCornerShape(sm),
        small = RoundedCornerShape(default),
        medium = RoundedCornerShape(md),
        large = RoundedCornerShape(lg),
        extraLarge = RoundedCornerShape(xl),
    )

@Preview(name = "Simpan Light", showBackground = true)
@Composable
private fun SimpanThemeLightPreview() {
    SimpanTheme(darkTheme = false) {
        ThemePreviewContent()
    }
}

@Preview(
    name = "Simpan Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun SimpanThemeDarkPreview() {
    SimpanTheme(darkTheme = true) {
        ThemePreviewContent()
    }
}

@Composable
private fun ThemePreviewContent() {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(SimpanTheme.colors.background)
                .padding(SimpanTheme.spacing.pageMargin),
        verticalArrangement = Arrangement.spacedBy(SimpanTheme.spacing.sm),
    ) {
        Text(
            text = "Display Large",
            style = SimpanTheme.typography.displayLarge,
            color = SimpanTheme.colors.onBackground,
        )
        Text(
            text = "Headline Large",
            style = SimpanTheme.typography.headlineLarge,
            color = SimpanTheme.colors.onBackground,
        )
        Text(
            text = "Body Large — The quick brown fox jumps over the lazy dog.",
            style = SimpanTheme.typography.bodyLarge,
            color = SimpanTheme.colors.onSurfaceVariant,
        )
        Text(
            text = "LABEL LARGE",
            style = SimpanTheme.typography.labelLarge,
            color = SimpanTheme.colors.primary,
        )
        Text(
            text = "https://simpan.app/chat",
            style = SimpanTheme.typography.monoSmall,
            color = SimpanTheme.colors.onSurfaceVariant,
        )
    }
}
