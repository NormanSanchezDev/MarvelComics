package dev.normansanchez.mc_navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey

interface MCNavEntryInstaller {
    fun EntryProviderScope<NavKey>.install(navigator: MCNavigator)
}