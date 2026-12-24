package com.hahsoft.simpan.core.domain.chat

import java.time.LocalTime

data class ChatMessage(
    val id: Long,
    val text: String,
    val timestamp: LocalTime,
    val isOutgoing: Boolean,
)
