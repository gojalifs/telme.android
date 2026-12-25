package com.hahsoft.simpan.core.data.chat

import com.hahsoft.simpan.core.data.db.ChatDao
import com.hahsoft.simpan.core.data.db.ChatMessageEntity
import com.hahsoft.simpan.core.domain.chat.ChatMessage
import com.hahsoft.simpan.core.domain.chat.ChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import java.time.Clock
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class RoomChatRepository(
    private val dao: ChatDao,
    private val clock: Clock,
) : ChatRepository {
    constructor(dao: ChatDao) : this(dao, Clock.systemDefaultZone())

    override val messages: Flow<List<ChatMessage>> =
        dao
            .observeAll()
            .onStart {
                if (dao.count() == 0L) {
                    dao.insertAll(SeedMessages)
                }
            }.map { entities -> entities.map(ChatMessageEntity::toDomain) }

    override suspend fun send(text: String) {
        dao.insert(
            ChatMessageEntity(
                text = text,
                timestamp = LocalTime.now(clock).format(TimeFormatter),
                isOutgoing = true,
            ),
        )
    }

    private companion object {
        val SeedMessages: List<ChatMessageEntity> =
            listOf(
                ChatMessageEntity(
                    text = "Halo! Tempel tautan TikTok, X, atau Instagram di bawah ya.",
                    timestamp = "09:41",
                    isOutgoing = false,
                ),
                ChatMessageEntity(
                    text = "https://www.tiktok.com/@simpan/video/123",
                    timestamp = "09:42",
                    isOutgoing = true,
                ),
                ChatMessageEntity(
                    text = "Tautan diterima. Video 1080p sedang disiapkan.",
                    timestamp = "09:42",
                    isOutgoing = false,
                ),
                ChatMessageEntity(
                    text = "Siap, simpan otomatis ke galeri ya.",
                    timestamp = "09:43",
                    isOutgoing = true,
                ),
            )
    }
}

private val TimeFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")

private fun ChatMessageEntity.toDomain(): ChatMessage =
    ChatMessage(
        id = id,
        text = text,
        timestamp = LocalTime.parse(timestamp, TimeFormatter),
        isOutgoing = isOutgoing,
    )
