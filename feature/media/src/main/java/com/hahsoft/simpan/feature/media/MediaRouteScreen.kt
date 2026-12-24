package com.hahsoft.simpan.feature.media

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MediaRouteScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MediaViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MediaScreen(
        state = uiState,
        onRefresh = viewModel::onRefresh,
        onBack = onBack,
        modifier = modifier,
    )
}
