package com.hahsoft.simpan.feature.chat

import com.hahsoft.simpan.core.navigation.Navigator
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.koin.dsl.navigation3.navigation

@OptIn(KoinExperimentalAPI::class)
val chatModule =
    module {
        viewModelOf(::ChatViewModel)

        navigation<ChatRoute> { route ->
            val navigator = get<Navigator>()
            ChatRouteScreen(
                route = route,
                onBack = navigator::back,
            )
        }
    }
