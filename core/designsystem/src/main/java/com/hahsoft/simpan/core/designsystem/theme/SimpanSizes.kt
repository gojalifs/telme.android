package com.hahsoft.simpan.core.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.hahsoft.simpan.core.designsystem.token.SimpanSizesTokens

internal val LocalSimpanSizes =
    staticCompositionLocalOf {
        SimpanSizesTokens.default
    }
