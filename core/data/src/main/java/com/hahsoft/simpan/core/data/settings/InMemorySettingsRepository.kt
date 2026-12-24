package com.hahsoft.simpan.core.data.settings

import com.hahsoft.simpan.core.domain.settings.Settings
import com.hahsoft.simpan.core.domain.settings.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class InMemorySettingsRepository : SettingsRepository {
    private val _settings = MutableStateFlow(Settings())
    override val settings: Flow<Settings> = _settings.asStateFlow()

    override suspend fun save(settings: Settings) {
        _settings.value = settings
    }
}
