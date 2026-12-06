package dev.normansanchez.mc_presentation.features.characters

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_domain.characters.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    localizable: Localizable,
    observe: ObserveCharacters,
    private val refresh: RefreshCharacters,
    private val savedState: SavedStateHandle
) : ViewModel(), CharactersContract {
    private val header = CharactersProvider.getInitialState(localizable)
    private val query = savedState.getStateFlow("characterQuery", "")
    private val failed = MutableStateFlow(false)
    private var syncing: Job? = null

    override val state = combine(observe(), query, failed) { roster, input, error ->
        header.copy(query = input, results = roster.matchNames(input), loading = roster.isEmpty() && !error,
            failed = error, hasCatalog = roster.isNotEmpty())
    }.stateIn(viewModelScope, SharingStarted.Eagerly, header)

    override val effect: Flow<CharactersContract.Effect> = emptyFlow()

    override fun event(event: CharactersContract.Event) {
        when (event) {
            is CharactersContract.Event.Search -> savedState["characterQuery"] = event.value
            CharactersContract.Event.Open -> sync(false)
            CharactersContract.Event.Retry -> sync(true)
        }
    }

    private fun sync(retry: Boolean) {
        if (syncing?.isActive == true) return
        syncing = viewModelScope.launch {
            failed.value = false
            try {
                refresh(retry)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                failed.value = true
            }
        }
    }
}

internal fun List<CharacterSummary>.matchNames(input: String): List<CharacterSummary> {
    val term = input.trim()
    if (term.isEmpty()) return this
    return filter { it.name.contains(term, ignoreCase = true) }
        .sortedByDescending { it.name.equals(term, ignoreCase = true) }
}

@HiltViewModel
class CharacterDetailViewModel @Inject constructor(private val observe: ObserveCharacter) : ViewModel() {
    fun character(id: Int) = observe(id)
}
