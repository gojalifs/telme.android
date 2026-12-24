package com.hahsoft.simpan.feature.settings

import com.hahsoft.simpan.core.domain.settings.ObserveSettingsUseCase
import com.hahsoft.simpan.core.domain.settings.SaveSettingsUseCase
import com.hahsoft.simpan.core.navigation.NavigationActions
import com.hahsoft.simpan.core.navigation.Navigator
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.koin.dsl.navigation3.navigation

@OptIn(KoinExperimentalAPI::class)
val settingsModule =
    module {
        factoryOf(::ObserveSettingsUseCase)
        factoryOf(::SaveSettingsUseCase)
        viewModelOf(::SettingsViewModel)

        navigation<SettingsRoute> {
            val navigator = get<Navigator>()
            val actions = get<NavigationActions>()
            SettingsRouteScreen(
                onOpenMedia = actions::openMedia,
                onBack = navigator::back,
            )
        }
    }
