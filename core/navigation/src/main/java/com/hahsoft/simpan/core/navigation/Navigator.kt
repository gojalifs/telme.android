package com.hahsoft.simpan.core.navigation

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.NavKey

interface Navigator {
    val backStack: SnapshotStateList<NavKey>

    fun navigate(route: NavKey)

    fun back()
}

interface NavigationActions {
    fun openChat(conversationId: String?)

    fun openSettings()

    fun openMedia()
}

class NavigationState(
    startRoute: NavKey,
) : Navigator {
    override val backStack = mutableStateListOf(startRoute)

    override fun navigate(route: NavKey) {
        backStack.add(route)
    }

    override fun back() {
        if (backStack.size > 1) {
            backStack.removeAt(backStack.lastIndex)
        }
    }
}
