package dev.normansanchez.mc_presentation.features.characters

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_domain.characters.ObserveCharacters
import dev.normansanchez.mc_domain.characters.RefreshCharacters
import dev.normansanchez.mc_presentation.features.characters.CharactersProvider.getInitialState
import dev.normansanchez.mc_presentation.features.characters.CharactersProvider.getState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val localizable: Localizable,
    observeCharacters: ObserveCharacters,
    private val refreshCharacters: RefreshCharacters,
    private val savedStateHandle: SavedStateHandle
) : ViewModel(), CharactersContract {

    private val initialState = getInitialState(localizable)
    private val query = savedStateHandle.getStateFlow(QUERY_KEY, "")
    private val visibleCount = savedStateHandle.getStateFlow(VISIBLE_COUNT_KEY, PAGE_SIZE)
    private val hasFailed = MutableStateFlow(false)
    private var syncJob: Job? = null

    override val state: StateFlow<CharactersContract.State> =
        combine(observeCharacters(), query, visibleCount, hasFailed) { roster, query, visibleCount, hasFailed ->
            getState(
                initial = initialState,
                localizable = localizable,
                roster = roster,
                query = query,
                visibleCount = visibleCount,
                hasFailed = hasFailed,
                onRetryClicked = { event(CharactersContract.Event.OnRetryClicked) }
            )
        }.stateIn(viewModelScope, SharingStarted.Eagerly, initialState)

    private val uiEffect = MutableSharedFlow<CharactersContract.Effect>()
    override val effect: Flow<CharactersContract.Effect>
        get() = uiEffect.asSharedFlow()

    override fun event(event: CharactersContract.Event) {
        when (event) {
            CharactersContract.Event.OnStart -> sync(retry = false)
            CharactersContract.Event.OnRetryClicked -> sync(retry = true)
            is CharactersContract.Event.OnQueryChanged -> {
                savedStateHandle[QUERY_KEY] = event.value
                savedStateHandle[VISIBLE_COUNT_KEY] = PAGE_SIZE
            }
            CharactersContract.Event.OnLoadMore -> loadMore()
            is CharactersContract.Event.OnCharacterClicked ->
                sendEffect(CharactersContract.Effect.NavigateToCharacterDetail(event.id))
        }
    }

    private fun sync(retry: Boolean) {
        if (syncJob?.isActive == true) return
        syncJob = viewModelScope.launch {
            hasFailed.value = false
            try {
                refreshCharacters(retry)
            } catch (exception: CancellationException) {
                throw exception
            } catch (_: Exception) {
                hasFailed.value = true
            }
        }
    }

    private fun loadMore() {
        if (!state.value.hasMore) return
        savedStateHandle[VISIBLE_COUNT_KEY] = visibleCount.value + PAGE_SIZE
    }

    private fun sendEffect(effect: CharactersContract.Effect) {
        viewModelScope.launch { uiEffect.emit(effect) }
    }

    private companion object {
        const val QUERY_KEY = "characterQuery"
        const val VISIBLE_COUNT_KEY = "characterVisibleCount"
        const val PAGE_SIZE = 30
    }
}
