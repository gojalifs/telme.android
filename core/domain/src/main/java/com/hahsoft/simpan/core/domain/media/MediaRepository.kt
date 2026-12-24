package com.hahsoft.simpan.core.domain.media

import kotlinx.coroutines.flow.Flow

interface MediaRepository {
    val items: Flow<List<MediaItem>>

    suspend fun refresh()
}
