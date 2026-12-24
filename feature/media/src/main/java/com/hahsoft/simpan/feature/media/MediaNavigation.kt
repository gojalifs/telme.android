package com.hahsoft.simpan.feature.media

import com.hahsoft.simpan.core.domain.media.ObserveMediaUseCase
import com.hahsoft.simpan.core.domain.media.RefreshMediaUseCase
import com.hahsoft.simpan.core.navigation.Navigator
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.koin.dsl.navigation3.navigation

@OptIn(KoinExperimentalAPI::class)
val mediaModule =
    module {
        factoryOf(::ObserveMediaUseCase)
        factoryOf(::RefreshMediaUseCase)
        viewModelOf(::MediaViewModel)

        navigation<MediaRoute> { route ->
            val navigator = get<Navigator>()
            MediaRouteScreen(
                onBack = navigator::back,
            )
        }
    }
