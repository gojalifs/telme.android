package com.hahsoft.simpan.core.data

import com.hahsoft.simpan.core.data.chat.InMemoryChatRepository
import com.hahsoft.simpan.core.data.media.InMemoryMediaRepository
import com.hahsoft.simpan.core.data.settings.InMemorySettingsRepository
import com.hahsoft.simpan.core.domain.chat.ChatRepository
import com.hahsoft.simpan.core.domain.media.MediaRepository
import com.hahsoft.simpan.core.domain.settings.SettingsRepository
import org.koin.dsl.module

val dataModule =
    module {
        single<ChatRepository> { InMemoryChatRepository() }
        single<SettingsRepository> { InMemorySettingsRepository() }
        single<MediaRepository> { InMemoryMediaRepository() }
    }
