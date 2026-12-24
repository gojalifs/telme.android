package com.hahsoft.simpan.core.domain.media

import kotlinx.coroutines.flow.Flow

class ObserveMediaUseCase(
    private val repository: MediaRepository,
) {
    operator fun invoke(): Flow<List<MediaItem>> = repository.items
}
