package com.hahsoft.simpan.core.domain.settings

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class SettingsUseCasesTest {
    @Test
    fun observeSettingsReturnsRepositoryFlow() =
        runTest {
            val settings = Settings(autoSave = false, videoQuality = VideoQuality.Quality720p, darkTheme = true)
            val useCase = ObserveSettingsUseCase(FakeSettingsRepository(settings))

            assertEquals(settings, useCase().first())
        }

    @Test
    fun saveSettingsDelegatesToRepository() =
        runTest {
            val repository = FakeSettingsRepository(Settings())
            val settings = Settings(autoSave = false, videoQuality = VideoQuality.Quality720p, darkTheme = true)

            SaveSettingsUseCase(repository)(settings)

            assertEquals(settings, repository.saved)
        }

    private class FakeSettingsRepository(
        initial: Settings,
    ) : SettingsRepository {
        override val settings = flowOf(initial)
        var saved: Settings? = null

        override suspend fun save(settings: Settings) {
            saved = settings
        }
    }
}
