package com.example

import com.example.data.DlxDemoRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ChampionRushScoringTest {

    @Test
    fun calculateStandings_computesPointsAndEligibilityCorrectly() {
        val standings = DlxDemoRepository.calculateStandings()

        assertEquals(12, standings.size)
        val first = standings.first()
        assertEquals(1, first.rank)
        assertEquals(first.totalKills + first.totalPlacementPoints, first.totalPoints)
        assertTrue(first.totalPoints >= 80)
        assertTrue(first.isChampionRushEligible)

        val twelfth = standings.last()
        assertEquals(12, twelfth.rank)
        assertFalse(twelfth.isChampionRushEligible)
    }
}
