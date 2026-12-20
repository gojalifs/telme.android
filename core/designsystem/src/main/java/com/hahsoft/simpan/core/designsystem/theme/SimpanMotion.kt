package com.hahsoft.simpan.core.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.hahsoft.simpan.core.designsystem.token.SimpanMotionTokens

internal val LocalSimpanMotion =
    staticCompositionLocalOf {
        SimpanMotionTokens.default
    }
