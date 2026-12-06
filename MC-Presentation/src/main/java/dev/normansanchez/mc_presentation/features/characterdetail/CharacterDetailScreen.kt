package dev.normansanchez.mc_presentation.features.characterdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_core.localizable.AndroidLocalizable
import dev.normansanchez.mc_designsystem.animation.MCEntrance
import dev.normansanchez.mc_designsystem.components.button.MCIconButton
import dev.normansanchez.mc_designsystem.components.card.MCInfoCard
import dev.normansanchez.mc_designsystem.components.card.MCInfoField
import dev.normansanchez.mc_designsystem.components.image.MCRemoteImage
import dev.normansanchez.mc_designsystem.components.progress.MCLoading
import dev.normansanchez.mc_designsystem.components.progress.MCStatBar
import dev.normansanchez.mc_designsystem.components.tag.MCTagRow
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_domain.characters.Appearance
import dev.normansanchez.mc_domain.characters.Biography
import dev.normansanchez.mc_domain.characters.CharacterDetails
import dev.normansanchez.mc_domain.characters.CharacterSummary
import dev.normansanchez.mc_domain.characters.PowerStat

/**
 * Character profile: edge to edge portrait with name and tags, power stats and dossier sections.
 *
 * The portrait runs behind the status bar, the back button floats over it, and the list scrolls
 * behind the navigation bar.
 *
 * @param uiState Models to render.
 */
@Composable
fun CharacterDetailScreen(
    uiState: CharacterDetailContract.State,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(modifier = Modifier.fillMaxSize()) {
            when {
                uiState.isLoading -> MCLoading(modifier = Modifier.align(Alignment.Center))
                uiState.dossier != null -> CharacterDossier(dossier = uiState.dossier)
                uiState.missingMessage != null -> MCText(
                    model = uiState.missingMessage.copy(textAlign = TextAlign.Center),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .safeDrawingPadding()
                        .padding(MCSpacing.large)
                )
            }
            MCIconButton(
                model = uiState.back,
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal))
                    .padding(MCSpacing.small)
            )
        }
    }
}

@Composable
private fun CharacterDossier(dossier: CharacterDetailContract.Dossier) {
    val bottomInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = bottomInset + MCSpacing.large),
        verticalArrangement = Arrangement.spacedBy(MCSpacing.medium)
    ) {
        item(key = HERO_KEY) {
            CharacterHero(dossier = dossier)
        }
        dossier.stats?.let { stats ->
            item(key = STATS_KEY) {
                MCEntrance(modifier = Modifier.padding(horizontal = MCSpacing.large)) {
                    MCInfoCard(title = stats.title) {
                        stats.stats.forEach { stat -> MCStatBar(model = stat) }
                    }
                }
            }
        }
        items(items = dossier.sections, key = { section -> section.title.text }) { section ->
            MCEntrance(modifier = Modifier.padding(horizontal = MCSpacing.large)) {
                MCInfoCard(title = section.title) {
                    section.fields.forEach { field -> MCInfoField(model = field) }
                }
            }
        }
    }
}

/**
 * Portrait that fades into the background, with tags, name and real name over its lower part.
 */
@Composable
private fun CharacterHero(dossier: CharacterDetailContract.Dossier) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(HERO_HEIGHT)
    ) {
        MCRemoteImage(
            model = dossier.portrait,
            modifier = Modifier.fillMaxSize()
        )
        MCEntrance(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(horizontal = MCSpacing.large)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(MCSpacing.small)) {
                if (dossier.tags.isNotEmpty()) {
                    MCTagRow(tags = dossier.tags)
                }
                Column {
                    MCText(model = dossier.name)
                    dossier.realName?.let { realName -> MCText(model = realName) }
                }
            }
        }
    }
}

private val HERO_HEIGHT = 440.dp
private const val HERO_KEY = "hero"
private const val STATS_KEY = "stats"

/**
 * Character used by the previews, with some unknown values so they show what is left out.
 */
private val previewCharacter = CharacterDetails(
    summary = CharacterSummary(id = 346, name = "Iron Man", thumbnail = null),
    portrait = null,
    stats = mapOf(
        PowerStat.INTELLIGENCE to 100,
        PowerStat.STRENGTH to 85,
        PowerStat.SPEED to 58,
        PowerStat.DURABILITY to 85,
        PowerStat.POWER to 100,
        PowerStat.COMBAT to null
    ),
    biography = Biography(
        fullName = "Tony Stark",
        aliases = listOf("Iron Knight", "Hogan Potts", "Spare Parts Man"),
        alterEgos = "-",
        birthPlace = "Long Island, New York",
        firstAppearance = "Tales of Suspense #39 (March, 1963)",
        publisher = "Marvel Comics",
        alignment = "good"
    ),
    appearance = Appearance(
        gender = "Male",
        race = "Human",
        height = listOf("6'6", "198 cm"),
        weight = listOf("425 lb", "191 kg"),
        eyeColor = "Blue",
        hairColor = "Black"
    ),
    occupation = "Inventor, Industrialist",
    base = "Seattle, Washington",
    affiliations = "Avengers, Illuminati, Stark Resilient",
    relatives = "Howard Anthony Stark (father, deceased), Maria Stark (mother, deceased)"
)

/**
 * Builds the loaded state with [previewCharacter], using strings read from the preview's resources.
 */
@Composable
private fun rememberPreviewState(): CharacterDetailContract.State {
    val context = LocalContext.current
    return remember(context) {
        val localizable = AndroidLocalizable(context)
        CharacterDetailProvider.getState(
            initial = CharacterDetailProvider.getInitialState(localizable = localizable, onBackClicked = {}),
            localizable = localizable,
            character = previewCharacter
        )
    }
}

@Composable
fun CharacterDetailScreenPreview() {
    CharacterDetailScreen(uiState = rememberPreviewState())
}

@DarkPreview
@Composable
fun CharacterDetailScreenPreviewDark() {
    CharacterDetailScreen(uiState = rememberPreviewState())
}
