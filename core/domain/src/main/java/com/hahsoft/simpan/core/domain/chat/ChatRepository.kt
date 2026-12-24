package com.hahsoft.simpan.core.domain.chat

import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    val messages: Flow<List<ChatMessage>>

    suspend fun send(text: String)
}
