package dev.normansanchez.mc_core.generics

/**
 * Represents what a screen can render: a loading placeholder until its
 * content is ready, then the content itself.
 *
 * Every ViewModel starts in [Loading] and moves to [Content] once it has
 * built the ready-to-render state of its screen.
 *
 * ```
 * private val uiState = MutableStateFlow<ViewState<State>>(ViewState.Loading)
 * ```
 *
 * @param T the ready-to-render state of the screen.
 */
sealed interface ViewState<out T> {

    /**
     * The content of the screen is still being built.
     */
    data object Loading : ViewState<Nothing>

    /**
     * The content of the screen is ready.
     *
     * @property data the ready-to-render state of the screen.
     */
    data class Content<out T>(val data: T) : ViewState<T>
}

/**
 * Returns the ready-to-render state when this is [ViewState.Content], or `null` while loading.
 */
val <T> ViewState<T>.contentOrNull: T?
    get() = (this as? ViewState.Content)?.data