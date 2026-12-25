package com.hahsoft.simpan.core.data.chat

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.data.db.ChatMessageEntity
import com.hahsoft.simpan.core.data.db.SimpanDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import java.time.Clock
import java.time.Instant
import java.time.LocalTime
import java.time.ZoneId

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
class RoomChatRepositoryTest {
    private val clock = Clock.fixed(Instant.parse("2026-01-01T10:15:00Z"), ZoneId.of("UTC"))
    private lateinit var database: SimpanDatabase

    @Before
    fun setUp() {
        database =
            Room
                .inMemoryDatabaseBuilder(
                    ApplicationProvider.getApplicationContext(),
                    SimpanDatabase::class.java,
                ).allowMainThreadQueries()
                .build()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun firstCollectionSeedsInitialConversation() =
        runTest {
            val repository = RoomChatRepository(database.chatDao(), clock)

            val messages = repository.messages.first()

            assertEquals(4, messages.size)
            assertEquals("Halo! Tempel tautan TikTok, X, atau Instagram di bawah ya.", messages.first().text)
            assertEquals(LocalTime.of(9, 41), messages.first().timestamp)
        }

    @Test
    fun sendPersistsOutgoingMessage() =
        runTest {
            val repository = RoomChatRepository(database.chatDao(), clock)
            assertEquals(4, repository.messages.first().size)

            repository.send("Halo")

            val last = repository.messages.first().last()
            assertEquals(5L, last.id)
            assertEquals("Halo", last.text)
            assertTrue(last.isOutgoing)
            assertEquals(LocalTime.of(10, 15), last.timestamp)
        }

    @Test
    fun existingMessagesAreNotReseeded() =
        runTest {
            database.chatDao().insert(ChatMessageEntity(text = "Pesan lokal", timestamp = "12:00", isOutgoing = false))
            val repository = RoomChatRepository(database.chatDao(), clock)

            val messages = repository.messages.first()

            assertEquals(1, messages.size)
            assertEquals("Pesan lokal", messages.single().text)
        }

    @Test
    fun defaultConstructorUsesSystemClock() =
        runTest {
            val repository = RoomChatRepository(database.chatDao())

            repository.send("Halo")

            assertTrue(repository.messages.first().any { it.text == "Halo" && it.isOutgoing })
        }
}
