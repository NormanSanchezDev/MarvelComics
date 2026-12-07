package dev.normansanchez.marvelcomics

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import dev.normansanchez.mc_designsystem.theme.MarvelComicsTheme
import dev.normansanchez.mc_navigation.MCNavEntryInstaller
import dev.normansanchez.mc_presentation.features.appentry.AppEntryRoute
import javax.inject.Inject

/**
 * Single activity of the app. Hosts [AppEntryRoute] and forwards callback links to it.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var installers: Set<@JvmSuppressWildcards MCNavEntryInstaller>

    private var link by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        link = intent?.dataString
        setContent {
            MarvelComicsTheme {
                AppEntryRoute(
                    link = link,
                    installers = installers,
                    onLinkHandled = ::clearLink,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        link = intent.dataString
    }

    private fun clearLink() {
        link = null
        intent?.data = null
    }
}
