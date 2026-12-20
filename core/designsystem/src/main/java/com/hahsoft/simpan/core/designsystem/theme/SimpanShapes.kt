package com.hahsoft.simpan.core.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.hahsoft.simpan.core.designsystem.token.SimpanShapeTokens

internal val LocalSimpanShapes =
    staticCompositionLocalOf {
        SimpanShapeTokens.default
    }
