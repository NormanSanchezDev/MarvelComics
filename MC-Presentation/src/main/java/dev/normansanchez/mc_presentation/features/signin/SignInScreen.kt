package dev.normansanchez.mc_presentation.features.signin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.components.background.MCBackground
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_presentation.features.signin.navigation.SignInKey

/**
 * Placeholder sign-in screen that shows what the callback link carried.
 *
 * Replace with the real form when authentication is built.
 */
@Composable
fun SignInScreen(
    key: SignInKey,
    modifier: Modifier = Modifier
) {
    MCBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
        ) {
            MCText(model = MCTextModel(text = "SIGN IN", type = MCTextType.HEADLINE_LARGE))
            key.email?.let { MCText(model = MCTextModel(text = it)) }
            if (key.verified) MCText(model = MCTextModel(text = "Account verified"))
            key.error?.let { MCText(model = MCTextModel(text = "Error: $it")) }
        }
    }
}
