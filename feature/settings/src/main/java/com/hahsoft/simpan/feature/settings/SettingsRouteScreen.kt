package com.hahsoft.simpan.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SettingsRouteScreen(
    onOpenMedia: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SettingsScreen(
        state = uiState,
        onAutoSaveChange = viewModel::onAutoSaveChange,
        onVideoQualityChange = viewModel::onVideoQualityChange,
        onDarkThemeChange = viewModel::onDarkThemeChange,
        onOpenMedia = onOpenMedia,
        onBack = onBack,
        modifier = modifier,
    )
}
