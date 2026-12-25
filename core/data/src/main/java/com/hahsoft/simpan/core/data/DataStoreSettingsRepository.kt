package com.hahsoft.simpan.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.hahsoft.simpan.core.domain.settings.Settings
import com.hahsoft.simpan.core.domain.settings.SettingsRepository
import com.hahsoft.simpan.core.domain.settings.VideoQuality
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "simpan_settings")

class DataStoreSettingsRepository(
    private val dataStore: DataStore<Preferences>,
) : SettingsRepository {
    override val settings: Flow<Settings> =
        dataStore.data.map { prefs ->
            val defaults = Settings()
            Settings(
                autoSave = prefs[AutoSave] ?: defaults.autoSave,
                videoQuality =
                    prefs[VideoQualityKey]?.let { stored ->
                        VideoQuality.entries.firstOrNull { it.name == stored }
                    } ?: defaults.videoQuality,
                darkTheme = prefs[DarkTheme] ?: defaults.darkTheme,
            )
        }

    override suspend fun save(settings: Settings) {
        dataStore.edit { prefs ->
            prefs[AutoSave] = settings.autoSave
            prefs[VideoQualityKey] = settings.videoQuality.name
            prefs[DarkTheme] = settings.darkTheme
        }
    }

    private companion object {
        val AutoSave = booleanPreferencesKey("auto_save")
        val VideoQualityKey = stringPreferencesKey("video_quality")
        val DarkTheme = booleanPreferencesKey("dark_theme")
    }
}
