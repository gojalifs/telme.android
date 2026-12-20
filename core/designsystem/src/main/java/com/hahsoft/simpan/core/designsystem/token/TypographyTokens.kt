package com.hahsoft.simpan.core.designsystem.token

import androidx.annotation.FontRes
import androidx.compose.runtime.Immutable
import com.hahsoft.simpan.core.designsystem.R

@Immutable
data class TextStyleTokens(
    @param:FontRes val fontFamilyRes: Int,
    val fontSizeSp: Int,
    val lineHeightSp: Int,
    val fontWeight: Int,
    val letterSpacingSp: Float,
)

@Immutable
data class SimpanTypographyScale(
    val displayLarge: TextStyleTokens,
    val displayMedium: TextStyleTokens,
    val headlineLarge: TextStyleTokens,
    val headlineMedium: TextStyleTokens,
    val titleMedium: TextStyleTokens,
    val bodyLarge: TextStyleTokens,
    val bodyMedium: TextStyleTokens,
    val labelLarge: TextStyleTokens,
    val labelSmall: TextStyleTokens,
    val monoSmall: TextStyleTokens,
)

object SimpanTypographyTokens {
    val default =
        SimpanTypographyScale(
            displayLarge =
                TextStyleTokens(
                    fontFamilyRes = R.font.alata_regular,
                    fontSizeSp = 36,
                    lineHeightSp = 44,
                    fontWeight = 400,
                    letterSpacingSp = -0.5f,
                ),
            displayMedium =
                TextStyleTokens(
                    fontFamilyRes = R.font.alata_regular,
                    fontSizeSp = 28,
                    lineHeightSp = 34,
                    fontWeight = 400,
                    letterSpacingSp = -0.25f,
                ),
            headlineLarge =
                TextStyleTokens(
                    fontFamilyRes = R.font.alata_regular,
                    fontSizeSp = 24,
                    lineHeightSp = 32,
                    fontWeight = 400,
                    letterSpacingSp = -0.2f,
                ),
            headlineMedium =
                TextStyleTokens(
                    fontFamilyRes = R.font.alata_regular,
                    fontSizeSp = 20,
                    lineHeightSp = 28,
                    fontWeight = 400,
                    letterSpacingSp = 0f,
                ),
            titleMedium =
                TextStyleTokens(
                    fontFamilyRes = R.font.instrument_sans_semibold,
                    fontSizeSp = 16,
                    lineHeightSp = 22,
                    fontWeight = 600,
                    letterSpacingSp = 0f,
                ),
            bodyLarge =
                TextStyleTokens(
                    fontFamilyRes = R.font.instrument_sans_regular,
                    fontSizeSp = 14,
                    lineHeightSp = 21,
                    fontWeight = 400,
                    letterSpacingSp = 0f,
                ),
            bodyMedium =
                TextStyleTokens(
                    fontFamilyRes = R.font.instrument_sans_regular,
                    fontSizeSp = 13,
                    lineHeightSp = 18,
                    fontWeight = 400,
                    letterSpacingSp = 0f,
                ),
            labelLarge =
                TextStyleTokens(
                    fontFamilyRes = R.font.instrument_sans_semibold,
                    fontSizeSp = 14,
                    lineHeightSp = 20,
                    fontWeight = 600,
                    letterSpacingSp = 0.1f,
                ),
            labelSmall =
                TextStyleTokens(
                    fontFamilyRes = R.font.instrument_sans_semibold,
                    fontSizeSp = 11,
                    lineHeightSp = 16,
                    fontWeight = 600,
                    letterSpacingSp = 0.2f,
                ),
            monoSmall =
                TextStyleTokens(
                    fontFamilyRes = R.font.red_hat_mono_medium,
                    fontSizeSp = 12,
                    lineHeightSp = 16,
                    fontWeight = 500,
                    letterSpacingSp = 0f,
                ),
        )
}
