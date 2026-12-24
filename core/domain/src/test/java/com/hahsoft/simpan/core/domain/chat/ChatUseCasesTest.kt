package com.hahsoft.simpan.core.domain.chat

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalTime

class ChatUseCasesTest {
    @Test
    fun observeChatMessagesReturnsRepositoryFlow() =
        runTest {
            val messages = listOf(ChatMessage(1L, "Halo", LocalTime.of(9, 0), false))
            val useCase = ObserveChatMessagesUseCase(FakeChatRepository(messages))

            assertEquals(messages, useCase().first())
        }

    @Test
    fun sendChatMessageIgnoresBlank() =
        runTest {
            val repository = FakeChatRepository(emptyList())
            val useCase = SendChatMessageUseCase(repository)

            assertFalse(useCase(" \n "))
            assertEquals(emptyList<String>(), repository.sent)
        }

    @Test
    fun sendChatMessageTrimsDelegatesAndReturnsTrue() =
        runTest {
            val repository = FakeChatRepository(emptyList())
            val useCase = SendChatMessageUseCase(repository)

            assertTrue(useCase("  Halo  "))
            assertEquals(listOf("Halo"), repository.sent)
        }

    private class FakeChatRepository(
        initial: List<ChatMessage>,
    ) : ChatRepository {
        override val messages = flowOf(initial)
        val sent = mutableListOf<String>()

        override suspend fun send(text: String) {
            sent += text
        }
    }
}
