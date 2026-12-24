package com.hahsoft.simpan.core.domain.media

class RefreshMediaUseCase(
    private val repository: MediaRepository,
) {
    suspend operator fun invoke() {
        repository.refresh()
    }
}
