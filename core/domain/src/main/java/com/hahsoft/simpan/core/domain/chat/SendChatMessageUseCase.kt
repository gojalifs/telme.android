package com.hahsoft.simpan.core.domain.chat

class SendChatMessageUseCase(
    private val repository: ChatRepository,
) {
    suspend operator fun invoke(text: String): Boolean {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return false
        repository.send(trimmed)
        return true
    }
}
