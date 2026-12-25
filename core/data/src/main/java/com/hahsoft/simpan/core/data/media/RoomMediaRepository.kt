package com.hahsoft.simpan.core.data.media

import com.hahsoft.simpan.core.data.db.MediaDao
import com.hahsoft.simpan.core.data.db.MediaItemEntity
import com.hahsoft.simpan.core.domain.media.MediaItem
import com.hahsoft.simpan.core.domain.media.MediaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart

class RoomMediaRepository(
    private val dao: MediaDao,
) : MediaRepository {
    override val items: Flow<List<MediaItem>> =
        dao
            .observeAll()
            .onStart { seedIfEmpty() }
            .map { entities -> entities.map(MediaItemEntity::toDomain) }

    override suspend fun refresh() {
        seedIfEmpty()
    }

    private suspend fun seedIfEmpty() {
        if (dao.count() == 0L) {
            dao.insertAll(SeedItems)
        }
    }

    private companion object {
        val SeedItems: List<MediaItemEntity> =
            listOf(
                MediaItemEntity(title = "TikTok Clip", source = "TikTok", duration = "00:24", sizeLabel = "14.2 MB"),
                MediaItemEntity(
                    title = "Instagram Carousel",
                    source = "Instagram",
                    duration = "4 slide",
                    sizeLabel = "8.6 MB",
                ),
                MediaItemEntity(title = "X Video", source = "X", duration = "01:12", sizeLabel = "22.4 MB"),
            )
    }
}

private fun MediaItemEntity.toDomain(): MediaItem =
    MediaItem(
        id = id,
        title = title,
        source = source,
        duration = duration,
        sizeLabel = sizeLabel,
    )
