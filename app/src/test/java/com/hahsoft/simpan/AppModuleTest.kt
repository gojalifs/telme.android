package com.hahsoft.simpan

import com.hahsoft.simpan.core.navigation.NavigationActions
import com.hahsoft.simpan.core.navigation.Navigator
import com.hahsoft.simpan.feature.chat.ChatRoute
import com.hahsoft.simpan.feature.media.MediaRoute
import com.hahsoft.simpan.feature.settings.SettingsRoute
import org.junit.Assert.assertEquals
import org.junit.Test
import org.koin.core.context.stopKoin
import org.koin.dsl.koinApplication

class AppModuleTest {
    @Test
    fun appModulesResolveCoreDependencies() {
        val application =
            koinApplication {
                modules(appModules())
            }
        try {
            val navigator = application.koin.get<Navigator>()
            val actions = application.koin.get<NavigationActions>()

            assertEquals(listOf(ChatRoute()), navigator.backStack)

            actions.openSettings()
            assertEquals(listOf(ChatRoute(), SettingsRoute), navigator.backStack)

            actions.openMedia()
            assertEquals(listOf(ChatRoute(), SettingsRoute, MediaRoute), navigator.backStack)

            actions.openChat("42")
            assertEquals(
                listOf(ChatRoute(), SettingsRoute, MediaRoute, ChatRoute("42")),
                navigator.backStack,
            )

            navigator.back()
            assertEquals(listOf(ChatRoute(), SettingsRoute, MediaRoute), navigator.backStack)
        } finally {
            application.close()
            stopKoin()
        }
    }
}
