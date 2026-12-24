package com.hahsoft.simpan.core.data.chat

import com.hahsoft.simpan.core.domain.chat.ChatMessage
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Clock
import java.time.Instant
import java.time.LocalTime
import java.time.ZoneId

class InMemoryChatRepositoryTest {
    private val clock = Clock.fixed(Instant.parse("2026-01-01T10:15:00Z"), ZoneId.of("UTC"))

    @Test
    fun sendAppendsOutgoingMessage() =
        runTest {
            val repository = InMemoryChatRepository(clock, initialSeed())
            val initialCount = repository.messages.first().size

            repository.send("Halo")

            val messages = repository.messages.first()
            assertEquals(initialCount + 1, messages.size)
            val last = messages.last()
            assertEquals("Halo", last.text)
            assertTrue(last.isOutgoing)
            assertEquals(LocalTime.of(10, 15), last.timestamp)
        }

    @Test
    fun sendAssignsIncrementalIds() =
        runTest {
            val repository = InMemoryChatRepository(clock, initialSeed())
            repository.send("Satu")
            repository.send("Dua")

            val ids = repository.messages.first().map { it.id }
            assertEquals(ids.distinct().size, ids.size)
            assertEquals(ids.sorted(), ids)
        }

    @Test
    fun emptyInitialMessagesStartIdAtOne() =
        runTest {
            val repository = InMemoryChatRepository(clock, emptyList())

            repository.send("Pertama")

            assertEquals(
                1L,
                repository.messages
                    .first()
                    .single()
                    .id,
            )
        }

    @Test
    fun defaultConstructorProvidesSeedMessages() =
        runTest {
            assertTrue(InMemoryChatRepository().messages.first().isNotEmpty())
        }

    private fun initialSeed(): List<ChatMessage> =
        listOf(
            ChatMessage(1L, "Halo", LocalTime.of(9, 41), false),
            ChatMessage(2L, "https://www.tiktok.com/@simpan/video/123", LocalTime.of(9, 42), true),
            ChatMessage(3L, "Tautan diterima", LocalTime.of(9, 42), false),
            ChatMessage(4L, "Siap", LocalTime.of(9, 43), true),
        )
}
