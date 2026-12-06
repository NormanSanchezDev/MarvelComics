package dev.normansanchez.mc_domain.characters

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

data class CharacterSummary(val id: Int, val name: String, val thumbnail: String?)

enum class PowerStat { INTELLIGENCE, STRENGTH, SPEED, DURABILITY, POWER, COMBAT }

data class Biography(
    val fullName: String?, val aliases: List<String>, val alterEgos: String?,
    val birthPlace: String?, val firstAppearance: String?, val publisher: String?, val alignment: String?
)

data class Appearance(
    val gender: String?, val race: String?, val height: List<String>, val weight: List<String>,
    val eyeColor: String?, val hairColor: String?
)

data class CharacterDetails(
    val summary: CharacterSummary, val portrait: String?, val stats: Map<PowerStat, Int?>,
    val biography: Biography, val appearance: Appearance, val occupation: String?, val base: String?,
    val affiliations: String?, val relatives: String?
)

interface CharactersRepository {
    fun observeRoster(): Flow<List<CharacterSummary>>
    fun observeCharacter(id: Int): Flow<CharacterDetails?>
    suspend fun refreshIfNeeded(retry: Boolean = false)
}

class ObserveCharacters @Inject constructor(private val repository: CharactersRepository) {
    operator fun invoke() = repository.observeRoster()
}

class ObserveCharacter @Inject constructor(private val repository: CharactersRepository) {
    operator fun invoke(id: Int) = repository.observeCharacter(id)
}

class RefreshCharacters @Inject constructor(private val repository: CharactersRepository) {
    suspend operator fun invoke(retry: Boolean = false) = repository.refreshIfNeeded(retry)
}
