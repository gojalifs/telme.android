package com.hahsoft.simpan.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.domain.settings.Settings
import com.hahsoft.simpan.core.domain.settings.VideoQuality
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import java.io.File

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
class DataStoreSettingsRepositoryFastPathTest {
    @Test
    fun saveWithSynchronousDataStoreCompletesWithoutSuspension() =
        runTest {
            val seedStore =
                PreferenceDataStoreFactory.create {
                    File(ApplicationProvider.getApplicationContext<Context>().filesDir, "seed.preferences_pb")
                }
            val dataStore = SynchronousPreferencesDataStore(seedStore.data.first())
            val repository = DataStoreSettingsRepository(dataStore)
            val updated = Settings(autoSave = false, videoQuality = VideoQuality.Quality720p, darkTheme = true)

            repository.save(updated)

            assertEquals(false, dataStore.current[AutoSaveKey])
            assertEquals("Quality720p", dataStore.current[QualityKey])
            assertEquals(true, dataStore.current[DarkThemeKey])
        }

    private companion object {
        val AutoSaveKey =
            androidx.datastore.preferences.core
                .booleanPreferencesKey("auto_save")
        val QualityKey =
            androidx.datastore.preferences.core
                .stringPreferencesKey("video_quality")
        val DarkThemeKey =
            androidx.datastore.preferences.core
                .booleanPreferencesKey("dark_theme")
    }

    private class SynchronousPreferencesDataStore(
        initial: Preferences,
    ) : DataStore<Preferences> {
        var current: Preferences = initial

        override val data: Flow<Preferences> get() = flowOf(current)

        override suspend fun updateData(transform: suspend (t: Preferences) -> Preferences): Preferences {
            current = transform(current.toPreferences())
            return current
        }
    }
}
