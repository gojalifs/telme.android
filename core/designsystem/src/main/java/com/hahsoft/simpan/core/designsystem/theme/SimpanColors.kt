package com.hahsoft.simpan.core.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.hahsoft.simpan.core.designsystem.token.SimpanColors

internal val LocalSimpanColors =
    staticCompositionLocalOf<SimpanColors> {
        error("SimpanColors not provided. Wrap your content in SimpanTheme.")
    }
