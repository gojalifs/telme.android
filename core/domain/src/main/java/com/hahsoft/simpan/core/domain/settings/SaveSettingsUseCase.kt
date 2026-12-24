package com.hahsoft.simpan.core.domain.settings

class SaveSettingsUseCase(
    private val repository: SettingsRepository,
) {
    suspend operator fun invoke(settings: Settings) {
        repository.save(settings)
    }
}
