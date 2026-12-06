package dev.normansanchez.mc_presentation.features.home

import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.image.MCImageScrim
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_presentation.R

/**
 * Builds every model [HomeScreen] renders.
 *
 * Shared by [HomeViewModel] and the previews, so both show the same content.
 */
object HomeProvider {

    fun getInitialState(localizable: Localizable) = HomeContract.State(
        background = MCImageModel(
            image = R.drawable.home_background_img,
            scrim = MCImageScrim.VERTICAL
        ),
        eyebrow = MCTextModel(
            text = localizable.localized(R.string.home_eyebrow),
            type = MCTextType.LABEL_LARGE,
            color = MCTextColor.PRIMARY
        ),
        title = MCTextModel(
            text = localizable.localized(R.string.main_tab_home).uppercase(),
            type = MCTextType.DISPLAY_SMALL,
            color = MCTextColor.PRIMARY_TEXT
        ),
        subtitle = MCTextModel(
            text = localizable.localized(R.string.home_subtitle),
            type = MCTextType.BODY_LARGE,
            color = MCTextColor.SECONDARY_TEXT
        )
    )
}
