package dev.normansanchez.mc_designsystem.components.characters

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import dev.normansanchez.mc_designsystem.animation.MCMotion
import dev.normansanchez.mc_designsystem.foundations.MCSpacing

@Composable
fun MCEntrance(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    var shown by rememberSaveable { mutableStateOf(false) }
    val visible = remember { MutableTransitionState(shown).apply { targetState = true } }
    LaunchedEffect(visible.currentState) { if (visible.currentState) shown = true }
    AnimatedVisibility(
        visibleState = visible, modifier = modifier,
        enter = fadeIn(MCMotion.effects()) + slideInVertically(MCMotion.spatial()) { it.coerceAtMost(64) / 2 }
    ) { content() }
}

@Composable
fun MCCharacterSearch(value: String, onChange: (String) -> Unit, label: String, clearLabel: String) {
    OutlinedTextField(
        value = value, onValueChange = onChange, modifier = Modifier.fillMaxWidth(),
        singleLine = true, label = { Text(label) }, shape = MaterialTheme.shapes.large,
        leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
        trailingIcon = {
            if (value.isNotEmpty()) IconButton(onClick = { onChange("") }) {
                Icon(Icons.Outlined.Close, contentDescription = clearLabel)
            }
        },
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedContainerColor = MaterialTheme.colorScheme.surface
        )
    )
}

@Composable
fun MCCharacterPortrait(url: String?, modifier: Modifier = Modifier) {
    Box(modifier.clip(MaterialTheme.shapes.large).background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center) {
        Icon(Icons.Outlined.Person, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        AsyncImage(model = url, contentDescription = null, modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop, alignment = Alignment.TopCenter)
    }
}

@Composable
fun MCPowerBar(label: String, value: Int?, unknown: String) {
    var entered by rememberSaveable { mutableStateOf(false) }
    val progress by animateFloatAsState(
        if (entered) (value ?: 0) / 100f else 0f, MCMotion.slowEffects(), label = label
    )
    LaunchedEffect(Unit) { entered = true }
    Column(verticalArrangement = Arrangement.spacedBy(MCSpacing.extraSmall)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Text(value?.toString() ?: unknown, style = MaterialTheme.typography.labelLarge)
        }
        if (value != null) LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().height(6.dp))
    }
}
