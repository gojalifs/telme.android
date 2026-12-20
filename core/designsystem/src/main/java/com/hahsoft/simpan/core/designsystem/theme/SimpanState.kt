package com.hahsoft.simpan.core.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.hahsoft.simpan.core.designsystem.token.SimpanStateTokens

internal val LocalSimpanState =
    staticCompositionLocalOf {
        SimpanStateTokens.default
    }
