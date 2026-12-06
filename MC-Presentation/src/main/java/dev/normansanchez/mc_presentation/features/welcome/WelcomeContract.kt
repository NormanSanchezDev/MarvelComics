package dev.normansanchez.mc_presentation.features.welcome

import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.button.MCButtonModel
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.text.MCTextModel

interface WelcomeContract: MVI<WelcomeContract.State, WelcomeContract.Effect, WelcomeContract.Event> {

    /**
     * Everything [WelcomeScreen] renders, built by [WelcomeProvider].
     *
     * @property tagline Label next to the logo in the header.
     * @property hero Artwork in the middle of the screen.
     * @property eyebrow Small accent line above the title.
     * @property watermark Faint oversized word drawn behind the title.
     * @property title Main headline.
     * @property body Description under the headline.
     * @property cta Primary button at the bottom.
     */
    data class State(
        val isLoading: Boolean,
        val tagline: MCTextModel,
        val hero: MCImageModel,
        val eyebrow: MCTextModel,
        val watermark: MCTextModel,
        val title: MCTextModel,
        val body: MCTextModel,
        val cta: MCButtonModel
    )

    sealed interface Effect {
        data object NavigateToSignIn : Effect
    }

    sealed interface Event {
        data object OnGetStartedClicked : Event
    }
}
