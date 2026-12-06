package dev.normansanchez.mc_presentation.features.welcome

import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_designsystem.components.button.MCButtonModel
import dev.normansanchez.mc_designsystem.components.button.MCButtonType
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_presentation.R
import dev.normansanchez.mc_designsystem.R as DesignSystemR

/**
 * Builds every model [WelcomeScreen] renders.
 *
 * Shared by [WelcomeViewModel] and the previews, so both show the same content.
 */
object WelcomeProvider {

    const val WATERMARK_SCALE = 2.8f
    const val WATERMARK_ALPHA = 0.08f
    const val HERO_HEIGHT_FRACTION = 0.95f
    const val BODY_WIDTH_FRACTION = 0.85f

    fun getInitialState(localizable: Localizable, onGetStartedClicked: () -> Unit): WelcomeContract.State {
        return WelcomeContract.State(
            isLoading = false,
            tagline = tagline(localizable),
            hero = hero(),
            eyebrow = eyebrow(localizable),
            watermark = watermark(localizable),
            title = title(localizable),
            body = body(localizable),
            cta = cta(localizable, onGetStartedClicked)
        )
    }

    private fun tagline(localizable: Localizable) = MCTextModel(
        text = localizable.localized(R.string.welcome_tagline),
        type = MCTextType.LABEL_MEDIUM,
        color = MCTextColor.SECONDARY_TEXT,
        isBold = true
    )

    private fun hero() = MCImageModel(
        image = DesignSystemR.drawable.ironman,
        contentScale = ContentScale.Fit
    )

    private fun eyebrow(localizable: Localizable) = MCTextModel(
        text = localizable.localized(R.string.welcome_eyebrow),
        type = MCTextType.TITLE_MEDIUM,
        color = MCTextColor.PRIMARY,
        textAlign = TextAlign.Center,
        isBold = true
    )

    private fun watermark(localizable: Localizable) = MCTextModel(
        text = localizable.localized(R.string.welcome_watermark),
        type = MCTextType.DISPLAY_LARGE,
        color = MCTextColor.PRIMARY_TEXT,
        maxLines = 1
    )

    private fun title(localizable: Localizable) = MCTextModel(
        text = localizable.localized(R.string.welcome_title),
        type = MCTextType.DISPLAY_LARGE,
        color = MCTextColor.PRIMARY_TEXT,
        textAlign = TextAlign.Center
    )

    private fun body(localizable: Localizable) = MCTextModel(
        text = localizable.localized(R.string.welcome_body),
        type = MCTextType.BODY_MEDIUM,
        color = MCTextColor.SECONDARY_TEXT,
        textAlign = TextAlign.Center
    )

    private fun cta(localizable: Localizable, onGetStartedClicked: () -> Unit) = MCButtonModel(
        text = localizable.localized(R.string.get_started),
        type = MCButtonType.PRIMARY,
        onClick = onGetStartedClicked
    )
}
