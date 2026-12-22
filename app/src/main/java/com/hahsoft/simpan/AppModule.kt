package com.hahsoft.simpan

import com.hahsoft.simpan.core.navigation.NavigationState
import com.hahsoft.simpan.core.navigation.Navigator
import com.hahsoft.simpan.feature.chat.ChatRoute
import com.hahsoft.simpan.feature.chat.chatModule
import org.koin.core.module.Module
import org.koin.dsl.module

fun appModules(): List<Module> = listOf(appModule, chatModule)

val appModule =
    module {
        single<Navigator> { NavigationState(startRoute = ChatRoute()) }
    }
