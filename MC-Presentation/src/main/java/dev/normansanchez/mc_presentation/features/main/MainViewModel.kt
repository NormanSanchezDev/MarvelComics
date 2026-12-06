package dev.normansanchez.mc_presentation.features.main

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.normansanchez.mc_core.localizable.Localizable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

/**
 * Holds the selected tab of the main shell.
 *
 * The selection is kept in [SavedStateHandle], so it survives process death.
 */
@HiltViewModel
class MainViewModel @Inject constructor(
    private val saved: SavedStateHandle,
    localizable: Localizable
) : ViewModel(), MainContract {

    private val uiState = MutableStateFlow(
        MainProvider.getInitialState(
            localizable = localizable,
            selected = MainTab.fromId(saved[SELECTED_TAB] ?: MainTab.HOME.ordinal)
        )
    )
    override val state: StateFlow<MainContract.State> = uiState.asStateFlow()

    override val effect: Flow<MainContract.Effect> = emptyFlow()

    override fun event(event: MainContract.Event) {
        when (event) {
            is MainContract.Event.OnTabSelected -> select(MainTab.fromId(event.id))
        }
    }

    private fun select(tab: MainTab) {
        saved[SELECTED_TAB] = tab.ordinal
        uiState.update { it.copy(selected = tab) }
    }

    private companion object {
        const val SELECTED_TAB = "selected_tab"
    }
}
