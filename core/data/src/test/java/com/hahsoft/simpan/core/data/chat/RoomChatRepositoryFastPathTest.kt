package com.hahsoft.simpan.core.data.chat

import com.hahsoft.simpan.core.data.db.ChatDao
import com.hahsoft.simpan.core.data.db.ChatMessageEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Clock
import java.time.Instant
import java.time.LocalTime
import java.time.ZoneId

class RoomChatRepositoryFastPathTest {
    @Test
    fun sendWithSynchronousDaoCompletesWithoutSuspension() =
        runTest {
            val dao = SynchronousChatDao()
            val clock = Clock.fixed(Instant.parse("2026-01-01T10:15:00Z"), ZoneId.of("UTC"))

            RoomChatRepository(dao, clock).send("Halo")

            assertEquals("Halo", dao.inserted?.text)
            assertEquals(LocalTime.of(10, 15), LocalTime.parse(dao.inserted?.timestamp))
        }

    private class SynchronousChatDao : ChatDao {
        var inserted: ChatMessageEntity? = null

        override fun observeAll(): Flow<List<ChatMessageEntity>> = flowOf(emptyList())

        override suspend fun count(): Long = 0L

        override suspend fun insert(message: ChatMessageEntity): Long {
            inserted = message
            return 1L
        }

        override suspend fun insertAll(messages: List<ChatMessageEntity>) = Unit
    }
}
