package com.hahsoft.simpan.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.domain.settings.Settings
import com.hahsoft.simpan.core.domain.settings.VideoQuality
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import java.io.File

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
class DataStoreSettingsRepositoryTest {
    private fun createRepository(fileName: String): Pair<DataStoreSettingsRepository, DataStore<Preferences>> {
        val dataStore =
            PreferenceDataStoreFactory.create {
                File(ApplicationProvider.getApplicationContext<Context>().filesDir, fileName)
            }
        return DataStoreSettingsRepository(dataStore) to dataStore
    }

    @Test
    fun returnsDefaultsWhenEmpty() =
        runTest {
            val (repository, _) = createRepository("empty.preferences_pb")

            assertEquals(Settings(), repository.settings.first())
        }

    @Test
    fun savePersistsSettings() =
        runTest {
            val (repository, _) = createRepository("saved.preferences_pb")
            val updated = Settings(autoSave = false, videoQuality = VideoQuality.Quality720p, darkTheme = true)

            repository.save(updated)

            assertEquals(updated, repository.settings.first())
        }

    @Test
    fun saveOnIoDispatcherPersistsSettings() =
        runBlocking(Dispatchers.IO) {
            val (repository, _) = createRepository("io.preferences_pb")
            val updated = Settings(autoSave = false, videoQuality = VideoQuality.Quality720p, darkTheme = true)

            repository.save(updated)

            assertEquals(updated, repository.settings.first())
        }

    @Test
    fun invalidStoredQualityFallsBackToDefault() =
        runTest {
            val (repository, dataStore) = createRepository("invalid.preferences_pb")
            dataStore.edit { it[stringPreferencesKey("video_quality")] = "UNKNOWN" }

            assertEquals(VideoQuality.Quality1080p, repository.settings.first().videoQuality)
        }
}
