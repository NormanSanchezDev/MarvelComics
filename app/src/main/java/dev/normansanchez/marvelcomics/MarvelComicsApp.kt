package dev.normansanchez.marvelcomics

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application entry point that hosts the Hilt singleton component for every module.
 */
@HiltAndroidApp
class MarvelComicsApp : Application()
