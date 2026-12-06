package dev.normansanchez.marvelcomics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import dev.normansanchez.mc_designsystem.theme.MarvelComicsTheme
import dev.normansanchez.mc_presentation.features.welcome.WelcomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MarvelComicsTheme {
                WelcomeScreen(modifier = Modifier.fillMaxSize())
            }
        }
    }
}
