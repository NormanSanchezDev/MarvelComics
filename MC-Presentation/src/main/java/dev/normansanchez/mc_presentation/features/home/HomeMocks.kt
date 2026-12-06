package dev.normansanchez.mc_presentation.features.home

import androidx.annotation.DrawableRes
import dev.normansanchez.mc_presentation.R

/**
 * Movie shown in the recommended carousel.
 *
 * @property title Release title.
 * @property year Release year.
 * @property poster Artwork drawable.
 */
data class HomeMovie(
    val title: String,
    val year: Int,
    @param:DrawableRes val poster: Int
)

/**
 * Comic shown in the most visited list.
 *
 * @property title Series name and issue number.
 * @property year Cover year.
 * @property creators Writers and artists, comma separated.
 * @property visits Formatted visit count.
 * @property cover Cover drawable.
 */
data class HomeComic(
    val title: String,
    val year: Int,
    val creators: String,
    val visits: String,
    @param:DrawableRes val cover: Int
)

/**
 * Placeholder Home content until the movies and comics APIs are wired.
 */
object HomeMocks {

    val recommendedMovies = listOf(
        HomeMovie(title = "Iron Man", year = 2008, poster = R.drawable.home_background_secondary),
        HomeMovie(title = "The Avengers", year = 2012, poster = R.drawable.home_poster_the_avengers),
        HomeMovie(title = "Captain America: The Winter Soldier", year = 2014, poster = R.drawable.home_poster_the_winter_soldier),
        HomeMovie(title = "Guardians of the Galaxy", year = 2014, poster = R.drawable.home_poster_guardians_of_the_galaxy),
        HomeMovie(title = "Thor: Ragnarok", year = 2017, poster = R.drawable.home_poster_thor_ragnarok),
        HomeMovie(title = "Avengers: Endgame", year = 2019, poster = R.drawable.home_poster_avengers_endgame)
    )

    val mostVisitedComics = listOf(
        HomeComic(
            title = "Amazing Fantasy #15",
            year = 1962,
            creators = "Stan Lee, Steve Ditko",
            visits = "128K",
            cover = R.drawable.bck
        ),
        HomeComic(
            title = "Fantastic Four #1",
            year = 1961,
            creators = "Stan Lee, Jack Kirby",
            visits = "96K",
            cover = R.drawable.more_background
        ),
        HomeComic(
            title = "The Avengers #1",
            year = 1963,
            creators = "Stan Lee, Jack Kirby",
            visits = "87K",
            cover = R.drawable.home_background
        ),
        HomeComic(
            title = "The Infinity Gauntlet #1",
            year = 1991,
            creators = "Jim Starlin, George Pérez",
            visits = "74K",
            cover = R.drawable.movies_background_secondary
        ),
        HomeComic(
            title = "Tales of Suspense #39",
            year = 1963,
            creators = "Stan Lee, Don Heck",
            visits = "61K",
            cover = R.drawable.home_background_secondary
        )
    )
}
