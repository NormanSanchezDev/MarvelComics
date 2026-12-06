package dev.normansanchez.mc_presentation.features.more

import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.image.MCImageScrim
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_presentation.R

/**
 * Builds every model [MoreScreen] renders.
 *
 * Shared by [MoreViewModel] and the previews, so both show the same content.
 */
object MoreProvider {

    fun getInitialState(localizable: Localizable) = MoreContract.State(
        background = MCImageModel(
            image = R.drawable.more_background,
            scrim = MCImageScrim.VERTICAL
        ),
        eyebrow = MCTextModel(
            text = localizable.localized(R.string.more_eyebrow),
            type = MCTextType.LABEL_LARGE,
            color = MCTextColor.PRIMARY
        ),
        title = MCTextModel(
            text = localizable.localized(R.string.main_tab_more).uppercase(),
            type = MCTextType.DISPLAY_SMALL,
            color = MCTextColor.PRIMARY_TEXT
        ),
        subtitle = MCTextModel(
            text = localizable.localized(R.string.more_subtitle),
            type = MCTextType.BODY_LARGE,
            color = MCTextColor.SECONDARY_TEXT
        )
    )
}
