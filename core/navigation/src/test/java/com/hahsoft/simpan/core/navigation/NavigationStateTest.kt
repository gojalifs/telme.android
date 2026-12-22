package com.hahsoft.simpan.core.navigation

import androidx.navigation3.runtime.NavKey
import org.junit.Assert.assertEquals
import org.junit.Test

private object FirstRoute : NavKey

private object SecondRoute : NavKey

class NavigationStateTest {
    @Test
    fun navigateAddsRouteToBackStack() {
        val navigation = NavigationState(FirstRoute)

        navigation.navigate(SecondRoute)

        assertEquals(listOf(FirstRoute, SecondRoute), navigation.backStack)
    }

    @Test
    fun backPopsLastRoute() {
        val navigation = NavigationState(FirstRoute)
        navigation.navigate(SecondRoute)

        navigation.back()

        assertEquals(listOf(FirstRoute), navigation.backStack)
    }

    @Test
    fun backKeepsStartRoute() {
        val navigation = NavigationState(FirstRoute)

        navigation.back()

        assertEquals(listOf(FirstRoute), navigation.backStack)
    }
}
