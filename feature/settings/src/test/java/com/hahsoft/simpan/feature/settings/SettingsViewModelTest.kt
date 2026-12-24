package com.hahsoft.simpan.feature.settings
import com.hahsoft.simpan.core.domain.settings.ObserveSettingsUseCase
import com.hahsoft.simpan.core.domain.settings.SaveSettingsUseCase
import com.hahsoft.simpan.core.domain.settings.Settings
import com.hahsoft.simpan.core.domain.settings.SettingsRepository
import com.hahsoft.simpan.core.domain.settings.VideoQuality
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeSettingsRepository()

    private fun createViewModel() =
        SettingsViewModel(
            observeSettings = ObserveSettingsUseCase(repository),
            saveSettings = SaveSettingsUseCase(repository),
        )

    @Test
    fun reflectsSettingsFromRepository() =
        runTest {
            val viewModel = createViewModel()
            advanceUntilIdle()

            assertEquals(SettingsUiState(), viewModel.uiState.value)
        }

    @Test
    fun onAutoSaveChangePersistsValue() =
        runTest {
            val viewModel = createViewModel()
            advanceUntilIdle()

            viewModel.onAutoSaveChange(false)
            advanceUntilIdle()

            assertEquals(false, viewModel.uiState.value.autoSave)
            assertEquals(false, repository.current.autoSave)
        }

    @Test
    fun onVideoQualityChangePersistsValue() =
        runTest {
            val viewModel = createViewModel()
            advanceUntilIdle()

            viewModel.onVideoQualityChange(VideoQuality.Quality720p)
            advanceUntilIdle()

            assertEquals(VideoQuality.Quality720p, viewModel.uiState.value.videoQuality)
            assertEquals(VideoQuality.Quality720p, repository.current.videoQuality)
        }

    @Test
    fun onDarkThemeChangePersistsValue() =
        runTest {
            val viewModel = createViewModel()
            advanceUntilIdle()

            viewModel.onDarkThemeChange(true)
            advanceUntilIdle()

            assertEquals(true, viewModel.uiState.value.darkTheme)
            assertEquals(true, repository.current.darkTheme)
        }

    private class FakeSettingsRepository : SettingsRepository {
        private val _settings = MutableStateFlow(Settings())
        override val settings: Flow<Settings> = _settings.asStateFlow()
        val current get() = _settings.value

        override suspend fun save(settings: Settings) {
            _settings.value = settings
        }
    }
}
