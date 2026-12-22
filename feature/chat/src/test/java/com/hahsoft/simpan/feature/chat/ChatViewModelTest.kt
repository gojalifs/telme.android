package com.hahsoft.simpan.feature.chat

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ChatViewModelTest {
    @Test
    fun sendAddsOutgoingMessageAndClearsInput() {
        val viewModel = ChatViewModel()
        val initialCount = viewModel.uiState.value.messages.size

        viewModel.onInputChange("Halo")
        viewModel.onSend()

        val state = viewModel.uiState.value
        assertEquals(initialCount + 1, state.messages.size)
        assertEquals("Halo", state.messages.last().text)
        assertTrue(state.messages.last().isOutgoing)
        assertEquals("", state.input)
    }

    @Test
    fun sendIgnoresBlankInput() {
        val viewModel = ChatViewModel()
        val initialMessages = viewModel.uiState.value.messages

        viewModel.onInputChange("   ")
        viewModel.onSend()

        assertEquals(initialMessages, viewModel.uiState.value.messages)
        assertEquals("   ", viewModel.uiState.value.input)
    }
}
