package dev.normansanchez.mc_navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

internal class BackStackNavigator(
    private val backStack: NavBackStack<NavKey>
): MCNavigator {

    override fun navigate(key: NavKey) {
        backStack.add(key)
    }

    override fun navigateAndClear(key: NavKey) {
        backStack.clear()
        backStack.add(key)
    }

    override fun back(): Boolean {
        if (backStack.size <= 1) return false
        backStack.removeAt(backStack.lastIndex)
        return true
    }

    override fun backTo(key: NavKey): Boolean {
        val index = backStack.lastIndexOf(key)
        if (index < 0) return false
        while (backStack.lastIndex > index) backStack.removeAt(backStack.lastIndex)
        return true
    }
}

interface MCNavigator {
    fun navigate(key: NavKey)
    fun navigateAndClear(key: NavKey)
    fun back(): Boolean
    fun backTo(key: NavKey): Boolean
}