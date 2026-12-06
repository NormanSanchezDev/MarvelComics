package dev.normansanchez.mc_presentation.features.home

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.normansanchez.mc_core.localizable.Localizable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emptyFlow
import javax.inject.Inject

/**
 * Holds the state of the Home tab.
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    localizable: Localizable
) : ViewModel(), HomeContract {

    private val uiState = MutableStateFlow(HomeProvider.getInitialState(localizable))
    override val state: StateFlow<HomeContract.State> = uiState.asStateFlow()

    override val effect: Flow<HomeContract.Effect> = emptyFlow()

    override fun event(event: HomeContract.Event) = Unit
}
