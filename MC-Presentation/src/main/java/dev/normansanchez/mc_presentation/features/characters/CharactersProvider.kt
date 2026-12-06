package dev.normansanchez.mc_presentation.features.characters

import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_designsystem.components.button.MCButtonModel
import dev.normansanchez.mc_designsystem.components.button.MCButtonType
import dev.normansanchez.mc_designsystem.components.card.MCPortraitCardModel
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.image.MCImageScrim
import dev.normansanchez.mc_designsystem.components.image.MCRemoteImageModel
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.components.textfield.MCSearchFieldModel
import dev.normansanchez.mc_domain.characters.CharacterSummary
import dev.normansanchez.mc_presentation.R

/**
 * Builds every model [CharactersScreen] renders.
 *
 * Shared by [CharactersViewModel] and the previews, so both show the same content.
 */
object CharactersProvider {

    fun getInitialState(localizable: Localizable) = CharactersContract.State(
        background = MCImageModel(
            image = R.drawable.bck,
            scrim = MCImageScrim.VERTICAL
        ),
        eyebrow = MCTextModel(
            text = localizable.localized(R.string.characters_eyebrow),
            type = MCTextType.LABEL_LARGE,
            color = MCTextColor.PRIMARY
        ),
        title = MCTextModel(
            text = localizable.localized(R.string.main_tab_characters).uppercase(),
            type = MCTextType.DISPLAY_SMALL,
            color = MCTextColor.PRIMARY_TEXT
        ),
        subtitle = MCTextModel(
            text = localizable.localized(R.string.characters_subtitle),
            type = MCTextType.BODY_LARGE,
            color = MCTextColor.SECONDARY_TEXT
        ),
        search = MCSearchFieldModel(
            value = "",
            label = MCTextModel(text = localizable.localized(R.string.character_search)),
            clearDescription = localizable.localized(R.string.character_clear)
        )
    )

    /**
     * Applies the roster, the query and the sync result to [initial].
     *
     * @param hasFailed Whether the last sync failed.
     * @param visibleCount How many matching characters to show.
     * @param onRetryClicked Action of the retry button shown on failure.
     */
    fun getState(
        initial: CharactersContract.State,
        localizable: Localizable,
        roster: List<CharacterSummary>,
        query: String,
        visibleCount: Int,
        hasFailed: Boolean,
        onRetryClicked: () -> Unit
    ): CharactersContract.State {
        val matches = roster.matchNames(query)
        return initial.copy(
            search = initial.search.copy(value = query),
            isLoading = roster.isEmpty() && !hasFailed,
            failure = if (hasFailed) getFailure(localizable, roster.isNotEmpty(), onRetryClicked) else null,
            emptyMessage = if (roster.isNotEmpty() && matches.isEmpty()) getEmptyMessage(localizable) else null,
            characters = matches.take(visibleCount).map(::getCharacterItem),
            hasMore = matches.size > visibleCount
        )
    }

    private fun getFailure(
        localizable: Localizable,
        hasCatalog: Boolean,
        onRetryClicked: () -> Unit
    ) = CharactersContract.Failure(
        message = MCTextModel(
            text = localizable.localized(if (hasCatalog) R.string.character_stale else R.string.character_error),
            type = MCTextType.BODY_MEDIUM,
            color = MCTextColor.ON_SURFACE
        ),
        retry = MCButtonModel(
            text = localizable.localized(R.string.character_retry),
            type = MCButtonType.TEXT,
            onClick = onRetryClicked
        )
    )

    private fun getEmptyMessage(localizable: Localizable) = MCTextModel(
        text = localizable.localized(R.string.character_empty),
        type = MCTextType.BODY_LARGE,
        color = MCTextColor.SECONDARY_TEXT
    )

    private fun getCharacterItem(character: CharacterSummary) = CharactersContract.CharacterItem(
        id = character.id,
        card = MCPortraitCardModel(
            image = MCRemoteImageModel(url = character.thumbnail),
            title = MCTextModel(
                text = character.name,
                type = MCTextType.TITLE_MEDIUM,
                maxLines = 1
            )
        )
    )
}

/**
 * Characters whose name contains [input], ignoring case, with an exact match first.
 *
 * A blank [input] keeps the whole list.
 */
internal fun List<CharacterSummary>.matchNames(input: String): List<CharacterSummary> {
    val term = input.trim()
    if (term.isEmpty()) return this
    return filter { it.name.contains(term, ignoreCase = true) }
        .sortedByDescending { it.name.equals(term, ignoreCase = true) }
}
