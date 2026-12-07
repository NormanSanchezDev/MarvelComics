package dev.normansanchez.mc_presentation.features.home

import androidx.annotation.DrawableRes
import dev.normansanchez.mc_presentation.R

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
