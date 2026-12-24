package com.hahsoft.simpan.core.data.settings

import com.hahsoft.simpan.core.domain.settings.Settings
import com.hahsoft.simpan.core.domain.settings.VideoQuality
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class InMemorySettingsRepositoryTest {
    @Test
    fun initialSettingsAreDefaults() =
        runTest {
            assertEquals(Settings(), InMemorySettingsRepository().settings.first())
        }

    @Test
    fun saveUpdatesSettingsFlow() =
        runTest {
            val repository = InMemorySettingsRepository()
            val updated = Settings(autoSave = false, videoQuality = VideoQuality.Quality720p, darkTheme = true)

            repository.save(updated)

            assertEquals(updated, repository.settings.first())
        }
}
