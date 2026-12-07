package dev.normansanchez.mc_presentation.features.characterdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_domain.characters.ObserveCharacter
import dev.normansanchez.mc_presentation.features.characterdetail.CharacterDetailProvider.getInitialState
import dev.normansanchez.mc_presentation.features.characterdetail.CharacterDetailProvider.getState
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterDetailViewModel @Inject constructor(
    private val localizable: Localizable,
    observeCharacter: ObserveCharacter
) : ViewModel(), CharacterDetailContract {

    private val initialState = getInitialState(
        localizable = localizable,
        onBackClicked = { event(CharacterDetailContract.Event.OnBackClicked) }
    )
    private val characterId = MutableStateFlow<Int?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    override val state: StateFlow<CharacterDetailContract.State> = characterId
        .filterNotNull()
        .flatMapLatest { id -> observeCharacter(id) }
        .map { character -> getState(initialState, localizable, character) }
        .stateIn(viewModelScope, SharingStarted.Eagerly, initialState)

    private val uiEffect = MutableSharedFlow<CharacterDetailContract.Effect>()
    override val effect: Flow<CharacterDetailContract.Effect>
        get() = uiEffect.asSharedFlow()

    override fun event(event: CharacterDetailContract.Event) {
        when (event) {
            is CharacterDetailContract.Event.OnStart -> characterId.value = event.id
            CharacterDetailContract.Event.OnBackClicked -> sendEffect(CharacterDetailContract.Effect.NavigateBack)
        }
    }

    private fun sendEffect(effect: CharacterDetailContract.Effect) {
        viewModelScope.launch { uiEffect.emit(effect) }
    }
}
