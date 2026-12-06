package dev.normansanchez.mc_presentation.features.characters

import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.image.MCImageScrim
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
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
        )
    )
}
