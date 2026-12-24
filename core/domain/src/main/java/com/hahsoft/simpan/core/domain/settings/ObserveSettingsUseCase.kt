package com.hahsoft.simpan.core.domain.settings

import kotlinx.coroutines.flow.Flow

class ObserveSettingsUseCase(
    private val repository: SettingsRepository,
) {
    operator fun invoke(): Flow<Settings> = repository.settings
}
