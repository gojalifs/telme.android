package com.hahsoft.simpan.feature.chat

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ChatRouteScreen(
    route: ChatRoute,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ChatViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    key(route.conversationId) {
        ChatScreen(
            messages = uiState.messages,
            input = uiState.input,
            onInputChange = viewModel::onInputChange,
            onSend = viewModel::onSend,
            onBack = onBack,
            onOpenSettings = onOpenSettings,
            modifier = modifier,
        )
    }
}
