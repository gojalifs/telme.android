package com.hahsoft.simpan.feature.settings

import com.hahsoft.simpan.core.domain.settings.SettingsRepository
import com.hahsoft.simpan.core.navigation.NavigationActions
import com.hahsoft.simpan.core.navigation.Navigator
import org.junit.Test
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.koinApplication
import org.koin.test.KoinTest
import org.koin.test.verify.verify

@OptIn(KoinExperimentalAPI::class)
class SettingsModuleTest : KoinTest {
    @Test
    fun moduleIsValid() {
        val application = koinApplication { modules(settingsModule) }
        try {
            settingsModule.verify(
                extraTypes = listOf(SettingsRepository::class, Navigator::class, NavigationActions::class),
            )
        } finally {
            application.close()
        }
    }
}
