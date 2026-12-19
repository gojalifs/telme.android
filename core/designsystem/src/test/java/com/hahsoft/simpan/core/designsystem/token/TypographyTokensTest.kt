package com.hahsoft.simpan.core.designsystem.token

import com.hahsoft.simpan.core.designsystem.R
import org.junit.Assert.assertEquals
import org.junit.Test

class TypographyTokensTest {
    @Test
    fun typographyTokensMatchDesignSystem() {
        val typography = SimpanTypographyTokens.default

        assertEquals(
            TextStyleTokens(R.font.alata_regular, 36, 44, 400, -0.5f),
            typography.displayLarge,
        )
        assertEquals(
            TextStyleTokens(R.font.alata_regular, 28, 34, 400, -0.25f),
            typography.displayMedium,
        )
        assertEquals(
            TextStyleTokens(R.font.alata_regular, 24, 32, 400, -0.2f),
            typography.headlineLarge,
        )
        assertEquals(
            TextStyleTokens(R.font.alata_regular, 20, 28, 400, 0f),
            typography.headlineMedium,
        )
        assertEquals(
            TextStyleTokens(R.font.instrument_sans_semibold, 16, 22, 600, 0f),
            typography.titleMedium,
        )
        assertEquals(
            TextStyleTokens(R.font.instrument_sans_regular, 14, 21, 400, 0f),
            typography.bodyLarge,
        )
        assertEquals(
            TextStyleTokens(R.font.instrument_sans_regular, 13, 18, 400, 0f),
            typography.bodyMedium,
        )
        assertEquals(
            TextStyleTokens(R.font.instrument_sans_semibold, 14, 20, 600, 0.1f),
            typography.labelLarge,
        )
        assertEquals(
            TextStyleTokens(R.font.instrument_sans_semibold, 11, 16, 600, 0.2f),
            typography.labelSmall,
        )
        assertEquals(
            TextStyleTokens(R.font.red_hat_mono_medium, 12, 16, 500, 0f),
            typography.monoSmall,
        )
    }
}
