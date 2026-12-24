package com.hahsoft.simpan.feature.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hahsoft.simpan.core.domain.chat.ChatMessage
import com.hahsoft.simpan.core.domain.chat.ObserveChatMessagesUseCase
import com.hahsoft.simpan.core.domain.chat.SendChatMessageUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

data class ChatMessageUi(
    val id: Long,
    val text: String,
    val timestamp: String,
    val isOutgoing: Boolean,
)

data class ChatUiState(
    val messages: List<ChatMessageUi> = emptyList(),
    val input: String = "",
)

class ChatViewModel(
    observeChatMessages: ObserveChatMessagesUseCase,
    private val sendChatMessage: SendChatMessageUseCase,
) : ViewModel() {
    private val input = MutableStateFlow("")

    val uiState: StateFlow<ChatUiState> =
        combine(
            observeChatMessages().map { messages -> messages.map(ChatMessage::toUi) },
            input,
        ) { messages, input ->
            ChatUiState(messages = messages, input = input)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = ChatUiState(),
        )

    fun onInputChange(value: String) {
        input.value = value
    }

    fun onSend() {
        viewModelScope.launch {
            if (sendChatMessage(input.value)) {
                input.value = ""
            }
        }
    }
}

private val TimeFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")

private fun ChatMessage.toUi(): ChatMessageUi =
    ChatMessageUi(
        id = id,
        text = text,
        timestamp = timestamp.format(TimeFormatter),
        isOutgoing = isOutgoing,
    )
