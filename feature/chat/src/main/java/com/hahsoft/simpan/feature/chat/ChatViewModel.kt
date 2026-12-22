package com.hahsoft.simpan.feature.chat

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalTime
import java.time.format.DateTimeFormatter

data class ChatMessage(
    val id: Long,
    val text: String,
    val timestamp: String,
    val isOutgoing: Boolean,
)

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val input: String = "",
)

class ChatViewModel : ViewModel() {
    private val _uiState =
        MutableStateFlow(
            ChatUiState(
                messages =
                    listOf(
                        ChatMessage(
                            id = 1L,
                            text = "Halo! Tempel tautan TikTok, X, atau Instagram di bawah ya.",
                            timestamp = "09:41",
                            isOutgoing = false,
                        ),
                        ChatMessage(
                            id = 2L,
                            text = "https://www.tiktok.com/@simpan/video/123",
                            timestamp = "09:42",
                            isOutgoing = true,
                        ),
                        ChatMessage(
                            id = 3L,
                            text = "Tautan diterima. Video 1080p sedang disiapkan.",
                            timestamp = "09:42",
                            isOutgoing = false,
                        ),
                        ChatMessage(
                            id = 4L,
                            text = "Siap, simpan otomatis ke galeri ya.",
                            timestamp = "09:43",
                            isOutgoing = true,
                        ),
                    ),
            ),
        )
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    fun onInputChange(value: String) {
        _uiState.update { it.copy(input = value) }
    }

    fun onSend() {
        val text = _uiState.value.input.trim()
        if (text.isEmpty()) return
        _uiState.update { state ->
            state.copy(
                messages =
                    state.messages +
                        ChatMessage(
                            id = (state.messages.maxOfOrNull { it.id } ?: 0L) + 1L,
                            text = text,
                            timestamp = LocalTime.now().format(TimeFormatter),
                            isOutgoing = true,
                        ),
                input = "",
            )
        }
    }

    private companion object {
        val TimeFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")
    }
}
