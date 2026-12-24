package com.hahsoft.simpan.core.data.chat

import com.hahsoft.simpan.core.domain.chat.ChatMessage
import com.hahsoft.simpan.core.domain.chat.ChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.Clock
import java.time.LocalTime

class InMemoryChatRepository(
    private val clock: Clock,
    initialMessages: List<ChatMessage>,
) : ChatRepository {
    constructor() : this(Clock.systemDefaultZone(), SeedMessages)

    private val _messages = MutableStateFlow(initialMessages)
    override val messages: Flow<List<ChatMessage>> = _messages.asStateFlow()

    override suspend fun send(text: String) {
        _messages.update { current ->
            current +
                ChatMessage(
                    id = (current.maxOfOrNull { it.id } ?: 0L) + 1L,
                    text = text,
                    timestamp = LocalTime.now(clock),
                    isOutgoing = true,
                )
        }
    }

    private companion object {
        val SeedMessages: List<ChatMessage> =
            listOf(
                ChatMessage(
                    id = 1L,
                    text = "Halo! Tempel tautan TikTok, X, atau Instagram di bawah ya.",
                    timestamp = LocalTime.of(9, 41),
                    isOutgoing = false,
                ),
                ChatMessage(
                    id = 2L,
                    text = "https://www.tiktok.com/@simpan/video/123",
                    timestamp = LocalTime.of(9, 42),
                    isOutgoing = true,
                ),
                ChatMessage(
                    id = 3L,
                    text = "Tautan diterima. Video 1080p sedang disiapkan.",
                    timestamp = LocalTime.of(9, 42),
                    isOutgoing = false,
                ),
                ChatMessage(
                    id = 4L,
                    text = "Siap, simpan otomatis ke galeri ya.",
                    timestamp = LocalTime.of(9, 43),
                    isOutgoing = true,
                ),
            )
    }
}
