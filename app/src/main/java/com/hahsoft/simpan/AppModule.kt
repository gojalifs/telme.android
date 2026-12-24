package com.hahsoft.simpan

import com.hahsoft.simpan.core.data.dataModule
import com.hahsoft.simpan.core.navigation.NavigationActions
import com.hahsoft.simpan.core.navigation.NavigationState
import com.hahsoft.simpan.core.navigation.Navigator
import com.hahsoft.simpan.feature.chat.ChatRoute
import com.hahsoft.simpan.feature.chat.chatModule
import com.hahsoft.simpan.feature.media.MediaRoute
import com.hahsoft.simpan.feature.media.mediaModule
import com.hahsoft.simpan.feature.settings.SettingsRoute
import com.hahsoft.simpan.feature.settings.settingsModule
import org.koin.core.module.Module
import org.koin.dsl.module

fun appModules(): List<Module> = listOf(appModule, dataModule, chatModule, settingsModule, mediaModule)

val appModule =
    module {
        single<Navigator> { NavigationState(startRoute = ChatRoute()) }
        single<NavigationActions> { AppNavigationActions(navigator = get()) }
    }

class AppNavigationActions(
    private val navigator: Navigator,
) : NavigationActions {
    override fun openChat(conversationId: String?) {
        navigator.navigate(ChatRoute(conversationId))
    }

    override fun openSettings() {
        navigator.navigate(SettingsRoute)
    }

    override fun openMedia() {
        navigator.navigate(MediaRoute)
    }
}
