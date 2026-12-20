package com.hahsoft.simpan.core.designsystem.theme

import androidx.annotation.FontRes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.hahsoft.simpan.core.designsystem.R
import com.hahsoft.simpan.core.designsystem.token.SimpanTypographyScale
import com.hahsoft.simpan.core.designsystem.token.SimpanTypographyTokens
import com.hahsoft.simpan.core.designsystem.token.TextStyleTokens

@Immutable
data class SimpanTypography(
    val displayLarge: TextStyle,
    val displayMedium: TextStyle,
    val headlineLarge: TextStyle,
    val headlineMedium: TextStyle,
    val titleMedium: TextStyle,
    val bodyLarge: TextStyle,
    val bodyMedium: TextStyle,
    val labelLarge: TextStyle,
    val labelSmall: TextStyle,
    val monoSmall: TextStyle,
)

private val AlataFamily =
    FontFamily(
        Font(R.font.alata_regular, FontWeight.Normal),
    )

private val InstrumentSansFamily =
    FontFamily(
        Font(R.font.instrument_sans_regular, FontWeight.Normal),
        Font(R.font.instrument_sans_semibold, FontWeight.SemiBold),
    )

private val RedHatMonoFamily =
    FontFamily(
        Font(R.font.red_hat_mono_medium, FontWeight.Medium),
    )

internal val LocalSimpanTypography =
    staticCompositionLocalOf {
        SimpanTypographyTokens.default.toSimpanTypography()
    }

internal fun SimpanTypographyScale.toSimpanTypography(): SimpanTypography =
    SimpanTypography(
        displayLarge = displayLarge.toTextStyle(),
        displayMedium = displayMedium.toTextStyle(),
        headlineLarge = headlineLarge.toTextStyle(),
        headlineMedium = headlineMedium.toTextStyle(),
        titleMedium = titleMedium.toTextStyle(),
        bodyLarge = bodyLarge.toTextStyle(),
        bodyMedium = bodyMedium.toTextStyle(),
        labelLarge = labelLarge.toTextStyle(),
        labelSmall = labelSmall.toTextStyle(),
        monoSmall = monoSmall.toTextStyle(),
    )

internal fun SimpanTypography.toMaterialTypography(): Typography =
    Typography(
        displayLarge = displayLarge,
        displayMedium = displayMedium,
        displaySmall = displayMedium,
        headlineLarge = headlineLarge,
        headlineMedium = headlineMedium,
        headlineSmall = headlineMedium,
        titleLarge = titleMedium,
        titleMedium = titleMedium,
        titleSmall = labelLarge,
        bodyLarge = bodyLarge,
        bodyMedium = bodyMedium,
        bodySmall = bodyMedium,
        labelLarge = labelLarge,
        labelMedium = labelLarge,
        labelSmall = labelSmall,
    )

private fun TextStyleTokens.toTextStyle(): TextStyle =
    TextStyle(
        fontFamily = fontFamilyFor(fontFamilyRes),
        fontSize = fontSizeSp.sp,
        lineHeight = lineHeightSp.sp,
        fontWeight = FontWeight(fontWeight),
        letterSpacing = letterSpacingSp.sp,
    )

private fun fontFamilyFor(
    @FontRes fontFamilyRes: Int,
): FontFamily =
    when (fontFamilyRes) {
        R.font.alata_regular -> AlataFamily
        R.font.instrument_sans_regular,
        R.font.instrument_sans_semibold,
        -> InstrumentSansFamily

        R.font.red_hat_mono_medium -> RedHatMonoFamily
        else -> FontFamily.Default
    }
