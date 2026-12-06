package dev.normansanchez.mc_presentation.features.movies

import androidx.annotation.DrawableRes
import dev.normansanchez.mc_presentation.R

/**
 * Film shown in the Movies carousel and its details section.
 *
 * @property title Release title.
 * @property runtimeMinutes Running time in minutes.
 * @property releaseYear Year of the theatrical release.
 * @property phase Phase of the Marvel Cinematic Universe the film belongs to, from 1.
 * @property director Credited director or directors.
 * @property synopsis Short plot summary.
 * @property poster Artwork drawable, used as backdrop and thumbnail.
 * @property url Page on marvel.com opened by play and by the website button.
 */
data class MovieFeature(
    val title: String,
    val runtimeMinutes: Int,
    val releaseYear: Int,
    val phase: Int,
    val director: String,
    val synopsis: String,
    @param:DrawableRes val poster: Int,
    val url: String
)

/**
 * Placeholder Movies content until a movies API is wired.
 */
object MoviesMocks {

    val saga = listOf(
        MovieFeature(
            title = "Iron Man",
            runtimeMinutes = 126,
            releaseYear = 2008,
            phase = 1,
            director = "Jon Favreau",
            synopsis = "After escaping captivity, billionaire engineer Tony Stark builds a suit of " +
                "armor and decides to fight the weapons he once sold.",
            poster = R.drawable.movie_poster_iron_man,
            url = "https://www.marvel.com/movies/iron-man"
        ),
        MovieFeature(
            title = "The Avengers",
            runtimeMinutes = 143,
            releaseYear = 2012,
            phase = 1,
            director = "Joss Whedon",
            synopsis = "Nick Fury brings together Earth's mightiest heroes to stop Loki and an " +
                "alien army from taking New York.",
            poster = R.drawable.movie_poster_the_avengers,
            url = "https://www.marvel.com/movies/the-avengers"
        ),
        MovieFeature(
            title = "Captain America: The Winter Soldier",
            runtimeMinutes = 136,
            releaseYear = 2014,
            phase = 2,
            director = "Anthony Russo, Joe Russo",
            synopsis = "Steve Rogers uncovers a conspiracy inside S.H.I.E.L.D. while a masked " +
                "assassin from his past hunts him down.",
            poster = R.drawable.movie_poster_the_winter_soldier,
            url = "https://www.marvel.com/movies/captain-america-the-winter-soldier"
        ),
        MovieFeature(
            title = "Guardians of the Galaxy",
            runtimeMinutes = 121,
            releaseYear = 2014,
            phase = 2,
            director = "James Gunn",
            synopsis = "A team of unlikely outlaws must keep a powerful orb out of the hands of " +
                "the fanatic Ronan.",
            poster = R.drawable.movie_poster_guardians_of_the_galaxy,
            url = "https://www.marvel.com/movies/guardians-of-the-galaxy"
        ),
        MovieFeature(
            title = "Thor: Ragnarok",
            runtimeMinutes = 130,
            releaseYear = 2017,
            phase = 3,
            director = "Taika Waititi",
            synopsis = "Stranded on a far planet and stripped of his hammer, Thor races home to " +
                "stop Hela from destroying Asgard.",
            poster = R.drawable.movie_poster_thor_ragnarok,
            url = "https://www.marvel.com/movies/thor-ragnarok"
        ),
        MovieFeature(
            title = "Avengers: Endgame",
            runtimeMinutes = 181,
            releaseYear = 2019,
            phase = 3,
            director = "Anthony Russo, Joe Russo",
            synopsis = "The surviving Avengers gather for one last stand to undo the damage " +
                "Thanos caused across the universe.",
            poster = R.drawable.movie_poster_avengers_endgame,
            url = "https://www.marvel.com/movies/avengers-endgame"
        )
    )
}
