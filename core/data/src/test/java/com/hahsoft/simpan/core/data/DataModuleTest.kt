package com.hahsoft.simpan.core.data

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hahsoft.simpan.core.data.chat.RoomChatRepository
import com.hahsoft.simpan.core.data.media.RoomMediaRepository
import com.hahsoft.simpan.core.domain.chat.ChatRepository
import com.hahsoft.simpan.core.domain.media.MediaRepository
import com.hahsoft.simpan.core.domain.settings.SettingsRepository
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.stopKoin
import org.koin.dsl.koinApplication
import org.koin.test.verify.verify
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
class DataModuleTest {
    @Test
    fun moduleResolvesRealRepositories() {
        val application =
            koinApplication {
                androidContext(ApplicationProvider.getApplicationContext())
                modules(dataModule)
            }
        try {
            dataModule.verify()
            assertTrue(application.koin.get<ChatRepository>() is RoomChatRepository)
            assertTrue(application.koin.get<MediaRepository>() is RoomMediaRepository)
            assertTrue(application.koin.get<SettingsRepository>() is DataStoreSettingsRepository)
        } finally {
            application.close()
            stopKoin()
        }
    }
}
