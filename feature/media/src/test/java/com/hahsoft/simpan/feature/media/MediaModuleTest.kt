package com.hahsoft.simpan.feature.media

import com.hahsoft.simpan.core.domain.media.MediaRepository
import com.hahsoft.simpan.core.navigation.Navigator
import org.junit.Test
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.koinApplication
import org.koin.test.KoinTest
import org.koin.test.verify.verify

@OptIn(KoinExperimentalAPI::class)
class MediaModuleTest : KoinTest {
    @Test
    fun moduleIsValid() {
        val application = koinApplication { modules(mediaModule) }
        try {
            mediaModule.verify(extraTypes = listOf(MediaRepository::class, Navigator::class))
        } finally {
            application.close()
        }
    }
}
