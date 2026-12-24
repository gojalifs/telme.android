package com.hahsoft.simpan.feature.chat

import com.hahsoft.simpan.core.domain.chat.ObserveChatMessagesUseCase
import com.hahsoft.simpan.core.domain.chat.SendChatMessageUseCase
import com.hahsoft.simpan.core.navigation.NavigationActions
import com.hahsoft.simpan.core.navigation.Navigator
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.koin.dsl.navigation3.navigation

@OptIn(KoinExperimentalAPI::class)
val chatModule =
    module {
        factoryOf(::ObserveChatMessagesUseCase)
        factoryOf(::SendChatMessageUseCase)
        viewModelOf(::ChatViewModel)

        navigation<ChatRoute> { route ->
            val navigator = get<Navigator>()
            val actions = get<NavigationActions>()
            ChatRouteScreen(
                route = route,
                onBack = navigator::back,
                onOpenSettings = actions::openSettings,
            )
        }
    }
