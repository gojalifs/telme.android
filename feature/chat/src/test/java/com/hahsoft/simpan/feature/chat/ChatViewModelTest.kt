package com.hahsoft.simpan.feature.chat
import com.hahsoft.simpan.core.domain.chat.ChatMessage
import com.hahsoft.simpan.core.domain.chat.ChatRepository
import com.hahsoft.simpan.core.domain.chat.ObserveChatMessagesUseCase
import com.hahsoft.simpan.core.domain.chat.SendChatMessageUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.time.LocalTime

@OptIn(ExperimentalCoroutinesApi::class)
class ChatViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeChatRepository()

    private fun createViewModel() =
        ChatViewModel(
            observeChatMessages = ObserveChatMessagesUseCase(repository),
            sendChatMessage = SendChatMessageUseCase(repository),
        )

    @Test
    fun sendAddsOutgoingMessageAndClearsInput() =
        runTest {
            val viewModel = createViewModel()
            advanceUntilIdle()
            val initialCount = viewModel.uiState.value.messages.size

            viewModel.onInputChange("Halo")
            viewModel.onSend()
            advanceUntilIdle()

            val state = viewModel.uiState.value
            assertEquals(initialCount + 1, state.messages.size)
            assertEquals("Halo", state.messages.last().text)
            assertTrue(state.messages.last().isOutgoing)
            assertEquals("", state.input)
        }

    @Test
    fun sendIgnoresBlankInput() =
        runTest {
            val viewModel = createViewModel()
            advanceUntilIdle()
            val initialMessages = viewModel.uiState.value.messages

            viewModel.onInputChange("   ")
            viewModel.onSend()
            advanceUntilIdle()

            assertEquals(initialMessages, viewModel.uiState.value.messages)
            assertEquals("   ", viewModel.uiState.value.input)
        }

    private class FakeChatRepository : ChatRepository {
        private val _messages = MutableStateFlow(emptyList<ChatMessage>())
        override val messages: Flow<List<ChatMessage>> = _messages.asStateFlow()

        override suspend fun send(text: String) {
            _messages.update { current ->
                current +
                    ChatMessage(
                        id = (current.maxOfOrNull { it.id } ?: 0L) + 1L,
                        text = text,
                        timestamp = LocalTime.of(10, 0),
                        isOutgoing = true,
                    )
            }
        }
    }
}
