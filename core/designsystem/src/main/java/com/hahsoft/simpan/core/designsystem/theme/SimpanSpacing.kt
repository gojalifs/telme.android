package com.hahsoft.simpan.core.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.hahsoft.simpan.core.designsystem.token.SimpanSpacingTokens

internal val LocalSimpanSpacing =
    staticCompositionLocalOf {
        SimpanSpacingTokens.default
    }
