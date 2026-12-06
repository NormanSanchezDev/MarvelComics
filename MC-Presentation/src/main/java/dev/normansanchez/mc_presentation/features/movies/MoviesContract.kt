package dev.normansanchez.mc_presentation.features.movies

import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.button.MCButtonModel
import dev.normansanchez.mc_designsystem.components.card.MCInfoFieldModel
import dev.normansanchez.mc_designsystem.components.carousel.MCFeatureSlideModel
import dev.normansanchez.mc_designsystem.components.tag.MCTagModel
import dev.normansanchez.mc_designsystem.components.text.MCTextModel

interface MoviesContract : MVI<MoviesContract.State, MoviesContract.Effect, MoviesContract.Event> {

    /**
     * Everything [MoviesScreen] renders, built by [MoviesProvider].
     *
     * @property railTitle Header of the thumbnail rail.
     * @property slides One full screen slide per film, in release order.
     * @property details Section shown under the carousel for each film, in the same order as [slides].
     */
    data class State(
        val railTitle: MCTextModel,
        val slides: List<MCFeatureSlideModel>,
        val details: List<Details>
    )

    /**
     * More about one film, reached by scrolling down from the carousel.
     *
     * @property title Film title.
     * @property tags Short facts such as the phase and the release year.
     * @property synopsisTitle Header of the plot summary.
     * @property synopsis Plot summary.
     * @property infoTitle Header of the facts card.
     * @property fields Labeled facts, such as the director and the runtime.
     * @property website Opens the film's page on marvel.com.
     */
    data class Details(
        val title: MCTextModel,
        val tags: List<MCTagModel>,
        val synopsisTitle: MCTextModel,
        val synopsis: MCTextModel,
        val infoTitle: MCTextModel,
        val fields: List<MCInfoFieldModel>,
        val website: MCButtonModel
    )

    sealed interface Effect {

        /**
         * Opens [url] outside the app, in the browser.
         */
        data class OpenUrl(val url: String) : Effect
    }

    sealed interface Event {

        /**
         * The user tapped play on the film at [index].
         */
        data class OnPlayClicked(val index: Int) : Event

        /**
         * The user tapped the website button in the details of the film at [index].
         */
        data class OnWebsiteClicked(val index: Int) : Event
    }
}
