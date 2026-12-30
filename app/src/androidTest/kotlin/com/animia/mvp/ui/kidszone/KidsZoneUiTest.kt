package com.animia.mvp.ui.kidszone

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.animia.mvp.ui.kidszone.games.KidsGame
import com.animia.mvp.ui.theme.AnimIATheme
import com.animia.mvp.ui.theme.Universe
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

/** Spec US-35 « Un onglet par jeu » et accueil Kids Zone. */
class KidsZoneUiTest {

    @get:Rule
    val compose = createComposeRule()

    @Test
    fun ongletMemorySelectionneLeJeu() {
        var picked = KidsGame.QUIZ
        // Les animations de changement de jeu : on avance l'horloge à la main.
        compose.mainClock.autoAdvance = false
        compose.setContent {
            var selected by remember { mutableStateOf(KidsGame.QUIZ) }
            AnimIATheme(Universe.KIDS) {
                GameCard(selected, onSelect = { selected = it; picked = it })
            }
        }
        compose.mainClock.advanceTimeBy(100)
        compose.onNodeWithText("Memory").performClick()
        compose.mainClock.advanceTimeBy(600)
        compose.onNodeWithText("Memory").assertIsSelected()
        assertEquals(KidsGame.MEMORY, picked)
    }

    @Test
    fun jouerDansLeCarreLanceLeJeu() {
        var played = 0
        compose.mainClock.autoAdvance = false
        compose.setContent {
            AnimIATheme(Universe.KIDS) {
                GameCard(KidsGame.SEEK, onSelect = {}, onPlay = { played++ })
            }
        }
        compose.mainClock.advanceTimeBy(100)
        compose.onNodeWithText("Jouer ↗").performClick()
        assertEquals(1, played)
    }

    @Test
    fun bulleFunFactTransmise() {
        var tapped = 0
        // Le décor en fond (particules) s'anime sans fin : on avance l'horloge à la main (spec US-45).
        compose.mainClock.autoAdvance = false
        compose.setContent {
            AnimIATheme(Universe.KIDS) {
                KidsZoneScreen(funFact = "Le savais-tu ? Test.", onFunFactTap = { tapped++ })
            }
        }
        compose.mainClock.advanceTimeBy(100)
        compose.onNodeWithText("Le savais-tu ? Test.").performClick()
        assertEquals(1, tapped)
    }
}
