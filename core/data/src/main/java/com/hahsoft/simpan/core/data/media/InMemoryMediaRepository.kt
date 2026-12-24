package com.hahsoft.simpan.core.data.media

import com.hahsoft.simpan.core.domain.media.MediaItem
import com.hahsoft.simpan.core.domain.media.MediaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class InMemoryMediaRepository : MediaRepository {
    private val _items = MutableStateFlow(SeedItems)
    override val items: Flow<List<MediaItem>> = _items.asStateFlow()

    override suspend fun refresh() {
        _items.value = SeedItems
    }

    private companion object {
        val SeedItems: List<MediaItem> =
            listOf(
                MediaItem(
                    id = 1L,
                    title = "TikTok Clip",
                    source = "TikTok",
                    duration = "00:24",
                    sizeLabel = "14.2 MB",
                ),
                MediaItem(
                    id = 2L,
                    title = "Instagram Carousel",
                    source = "Instagram",
                    duration = "4 slide",
                    sizeLabel = "8.6 MB",
                ),
                MediaItem(
                    id = 3L,
                    title = "X Video",
                    source = "X",
                    duration = "01:12",
                    sizeLabel = "22.4 MB",
                ),
            )
    }
}
