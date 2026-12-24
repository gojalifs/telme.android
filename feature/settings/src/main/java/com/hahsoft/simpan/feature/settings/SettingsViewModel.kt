package com.hahsoft.simpan.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hahsoft.simpan.core.domain.settings.ObserveSettingsUseCase
import com.hahsoft.simpan.core.domain.settings.SaveSettingsUseCase
import com.hahsoft.simpan.core.domain.settings.Settings
import com.hahsoft.simpan.core.domain.settings.VideoQuality
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SettingsUiState(
    val autoSave: Boolean = Settings().autoSave,
    val videoQuality: VideoQuality = Settings().videoQuality,
    val darkTheme: Boolean = Settings().darkTheme,
)

class SettingsViewModel(
    observeSettings: ObserveSettingsUseCase,
    private val saveSettings: SaveSettingsUseCase,
) : ViewModel() {
    val uiState: StateFlow<SettingsUiState> =
        observeSettings()
            .map { settings ->
                SettingsUiState(
                    autoSave = settings.autoSave,
                    videoQuality = settings.videoQuality,
                    darkTheme = settings.darkTheme,
                )
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = SettingsUiState(),
            )

    fun onAutoSaveChange(enabled: Boolean) {
        update { it.copy(autoSave = enabled) }
    }

    fun onVideoQualityChange(quality: VideoQuality) {
        update { it.copy(videoQuality = quality) }
    }

    fun onDarkThemeChange(enabled: Boolean) {
        update { it.copy(darkTheme = enabled) }
    }

    private fun update(transform: (Settings) -> Settings) {
        viewModelScope.launch {
            val current = uiState.value
            saveSettings(
                transform(
                    Settings(
                        autoSave = current.autoSave,
                        videoQuality = current.videoQuality,
                        darkTheme = current.darkTheme,
                    ),
                ),
            )
        }
    }
}
