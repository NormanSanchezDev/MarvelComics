package dev.normansanchez.mc_presentation.features.characters

import dev.normansanchez.mc_domain.characters.CharacterSummary
import org.junit.Assert.assertEquals
import org.junit.Test

class CharacterSearchTest {
    private val roster = listOf("Hawkeye", "Hulk", "Iron Man", "Red Hulk", "She-Hulk")
        .mapIndexed { id, name -> CharacterSummary(id, name, null) }

    @Test fun substringSearchPreservesIdsAndIgnoresCase() {
        assertEquals(roster, roster.matchNames("  "))
        assertEquals(listOf(0, 1, 3, 4), roster.matchNames("h").map { it.id })
        assertEquals(roster.matchNames("h"), roster.matchNames("H"))
        assertEquals(listOf(1, 3, 4), roster.matchNames(" HULK ").map { it.id })
        assertEquals(1, roster.reversed().matchNames("hulk").first().id)
        assertEquals(emptyList<CharacterSummary>(), roster.matchNames("xyz"))
    }
}
