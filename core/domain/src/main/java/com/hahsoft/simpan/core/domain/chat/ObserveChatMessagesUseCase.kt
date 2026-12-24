package com.hahsoft.simpan.core.domain.chat

import kotlinx.coroutines.flow.Flow

class ObserveChatMessagesUseCase(
    private val repository: ChatRepository,
) {
    operator fun invoke(): Flow<List<ChatMessage>> = repository.messages
}
