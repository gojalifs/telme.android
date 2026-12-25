package com.hahsoft.simpan.core.data

import android.content.Context
import com.hahsoft.simpan.core.data.DataStoreSettingsRepository
import com.hahsoft.simpan.core.data.chat.RoomChatRepository
import com.hahsoft.simpan.core.data.db.SimpanDatabase
import com.hahsoft.simpan.core.data.media.RoomMediaRepository
import com.hahsoft.simpan.core.domain.chat.ChatRepository
import com.hahsoft.simpan.core.domain.media.MediaRepository
import com.hahsoft.simpan.core.domain.settings.SettingsRepository
import org.koin.dsl.module

val dataModule =
    module {
        single<SimpanDatabase> { SimpanDatabase.create(get<Context>()) }
        single<ChatRepository> { RoomChatRepository(get<SimpanDatabase>().chatDao()) }
        single<MediaRepository> { RoomMediaRepository(get<SimpanDatabase>().mediaDao()) }
        single<SettingsRepository> { DataStoreSettingsRepository(get<Context>().settingsDataStore) }
    }
