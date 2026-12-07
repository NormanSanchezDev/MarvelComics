package dev.normansanchez.mc_presentation.features.characterdetail

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_designsystem.components.button.MCIconButtonModel
import dev.normansanchez.mc_designsystem.components.button.MCIconButtonType
import dev.normansanchez.mc_designsystem.components.card.MCInfoFieldModel
import dev.normansanchez.mc_designsystem.components.image.MCImageScrim
import dev.normansanchez.mc_designsystem.components.image.MCRemoteImageModel
import dev.normansanchez.mc_designsystem.components.progress.MCStatBarModel
import dev.normansanchez.mc_designsystem.components.tag.MCTagModel
import dev.normansanchez.mc_designsystem.components.tag.MCTagType
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_domain.characters.CharacterDetails
import dev.normansanchez.mc_domain.characters.PowerStat
import dev.normansanchez.mc_presentation.R

/**
 * Builds every model [CharacterDetailScreen] renders.
 *
 * Shared by [CharacterDetailViewModel] and the previews, so both show the same content.
 * Unknown values are left out instead of being shown as placeholders.
 */
object CharacterDetailProvider {

    fun getInitialState(
        localizable: Localizable,
        onBackClicked: () -> Unit
    ) = CharacterDetailContract.State(
        back = MCIconButtonModel(
            icon = Icons.AutoMirrored.Outlined.ArrowBack,
            contentDescription = localizable.localized(R.string.character_back),
            onClick = onBackClicked,
            type = MCIconButtonType.FLOATING
        )
    )

    /**
     * Applies the loaded character to [initial]; a `null` [character] shows the missing message.
     */
    fun getState(
        initial: CharacterDetailContract.State,
        localizable: Localizable,
        character: CharacterDetails?
    ) = initial.copy(
        isLoading = false,
        missingMessage = if (character == null) getMissingMessage(localizable) else null,
        dossier = character?.let { getDossier(localizable, it) }
    )

    private fun getMissingMessage(localizable: Localizable) = MCTextModel(
        text = localizable.localized(R.string.character_missing),
        type = MCTextType.BODY_LARGE,
        color = MCTextColor.SECONDARY_TEXT
    )

    private fun getDossier(
        localizable: Localizable,
        character: CharacterDetails
    ) = CharacterDetailContract.Dossier(
        portrait = MCRemoteImageModel(
            url = character.portrait,
            contentDescription = character.summary.name,
            scrim = MCImageScrim.BACKGROUND_FADE,
            isRounded = false
        ),
        tags = getTags(localizable, character),
        name = MCTextModel(
            text = character.summary.name,
            type = MCTextType.DISPLAY_SMALL,
            color = MCTextColor.PRIMARY_TEXT,
            isBold = true
        ),
        realName = character.biography.fullName.known()
            ?.takeUnless { it.equals(character.summary.name, ignoreCase = true) }
            ?.let { MCTextModel(text = it, type = MCTextType.TITLE_MEDIUM, color = MCTextColor.SECONDARY_TEXT) },
        stats = getStats(localizable, character),
        sections = listOfNotNull(
            getSection(
                localizable, R.string.character_biography,
                R.string.character_aliases to character.biography.aliases.joinKnown(),
                R.string.character_alter_egos to character.biography.alterEgos,
                R.string.character_birth to character.biography.birthPlace,
                R.string.character_debut to character.biography.firstAppearance
            ),
            getSection(
                localizable, R.string.character_appearance,
                R.string.character_gender to character.appearance.gender,
                R.string.character_race to character.appearance.race,
                R.string.character_height to character.appearance.height.joinKnown(MEASURE_SEPARATOR),
                R.string.character_weight to character.appearance.weight.joinKnown(MEASURE_SEPARATOR),
                R.string.character_eyes to character.appearance.eyeColor,
                R.string.character_hair to character.appearance.hairColor
            ),
            getSection(
                localizable, R.string.character_work,
                R.string.character_occupation to character.occupation,
                R.string.character_base to character.base
            ),
            getSection(
                localizable, R.string.character_connections,
                R.string.character_groups to character.affiliations,
                R.string.character_relatives to character.relatives
            )
        )
    )

    private fun getTags(localizable: Localizable, character: CharacterDetails) = listOfNotNull(
        character.biography.alignment.known()?.let { getAlignmentTag(localizable, it) },
        character.biography.publisher.known()?.let { getTag(it, MCTagType.NEUTRAL) }
    )

    private fun getAlignmentTag(localizable: Localizable, alignment: String) = when (alignment.lowercase()) {
        ALIGNMENT_GOOD -> getTag(localizable.localized(R.string.character_alignment_good), MCTagType.POSITIVE)
        ALIGNMENT_BAD -> getTag(localizable.localized(R.string.character_alignment_bad), MCTagType.NEGATIVE)
        else -> getTag(localizable.localized(R.string.character_alignment_neutral), MCTagType.NEUTRAL)
    }

    private fun getTag(text: String, type: MCTagType) = MCTagModel(
        text = MCTextModel(text = text, type = MCTextType.LABEL_MEDIUM),
        type = type
    )

    private fun getStats(
        localizable: Localizable,
        character: CharacterDetails
    ): CharacterDetailContract.StatsSection? {
        val bars = PowerStat.entries.mapNotNull { stat ->
            character.stats[stat]?.let { value -> getStatBar(localizable, stat, value) }
        }
        if (bars.isEmpty()) return null
        return CharacterDetailContract.StatsSection(
            title = getSectionTitle(localizable, R.string.character_stats),
            stats = bars
        )
    }

    private fun getSectionTitle(localizable: Localizable, @StringRes title: Int) = MCTextModel(
        text = localizable.localized(title),
        type = MCTextType.TITLE_LARGE,
        color = MCTextColor.ON_SURFACE
    )

    private fun getStatBar(localizable: Localizable, stat: PowerStat, value: Int) = MCStatBarModel(
        label = MCTextModel(
            text = localizable.localized(stat.label()),
            type = MCTextType.BODY_MEDIUM,
            color = MCTextColor.ON_SURFACE
        ),
        value = MCTextModel(
            text = value.toString(),
            type = MCTextType.LABEL_LARGE,
            color = MCTextColor.PRIMARY
        ),
        progress = (value / MAX_STAT).coerceIn(0f, 1f)
    )

    /**
     * Card of the fields whose value is known; `null` when none is.
     */
    private fun getSection(
        localizable: Localizable,
        @StringRes title: Int,
        vararg fields: Pair<Int, String?>
    ): CharacterDetailContract.InfoSection? {
        val known = fields.mapNotNull { (label, value) ->
            value.known()?.let { getField(localizable, label, it) }
        }
        if (known.isEmpty()) return null
        return CharacterDetailContract.InfoSection(
            title = getSectionTitle(localizable, title),
            fields = known
        )
    }

    private fun getField(localizable: Localizable, @StringRes label: Int, value: String) = MCInfoFieldModel(
        label = MCTextModel(
            text = localizable.localized(label),
            type = MCTextType.LABEL_MEDIUM,
            color = MCTextColor.PRIMARY
        ),
        value = MCTextModel(
            text = value,
            type = MCTextType.BODY_MEDIUM,
            color = MCTextColor.ON_SURFACE
        )
    )

    /**
     * The trimmed value, or `null` when it is blank or one of the API's placeholders such as `-` or `null`.
     */
    private fun String?.known(): String? = this?.trim()?.takeUnless { it.isEmpty() || it.lowercase() in PLACEHOLDERS }

    private fun List<String>.joinKnown(separator: String = LIST_SEPARATOR): String? =
        mapNotNull { it.known() }.takeIf { it.isNotEmpty() }?.joinToString(separator)

    @StringRes
    private fun PowerStat.label() = when (this) {
        PowerStat.INTELLIGENCE -> R.string.character_intelligence
        PowerStat.STRENGTH -> R.string.character_strength
        PowerStat.SPEED -> R.string.character_speed
        PowerStat.DURABILITY -> R.string.character_durability
        PowerStat.POWER -> R.string.character_power
        PowerStat.COMBAT -> R.string.character_combat
    }

    private const val MAX_STAT = 100f
    private const val MEASURE_SEPARATOR = " / "
    private const val LIST_SEPARATOR = ", "
    private const val ALIGNMENT_GOOD = "good"
    private const val ALIGNMENT_BAD = "bad"
    private val PLACEHOLDERS = setOf("-", "null", "unknown", "0 cm", "0 kg", "no alter egos found.")
}
