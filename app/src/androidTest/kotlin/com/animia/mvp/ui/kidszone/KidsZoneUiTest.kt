package com.animia.mvp.ui.kidszone

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.animia.mvp.ui.kidszone.decor.DecorState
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
        // Les particules du décor s'animent sans fin : on avance l'horloge à la main.
        compose.mainClock.autoAdvance = false
        compose.setContent {
            var selected by remember { mutableStateOf(KidsGame.QUIZ) }
            AnimIATheme(Universe.KIDS) {
                GameCard(selected, onSelect = { selected = it; picked = it }, decor = DecorState(), onTapAnimal = {})
            }
        }
        compose.mainClock.advanceTimeBy(100)
        compose.onNodeWithText("Memory").performClick()
        compose.mainClock.advanceTimeBy(600)
        compose.onNodeWithText("Memory").assertIsSelected()
        assertEquals(KidsGame.MEMORY, picked)
    }

    @Test
    fun accueilJouerEtBulleTransmis() {
        var played = 0
        var tapped = 0
        compose.setContent {
            AnimIATheme(Universe.KIDS) {
                KidsZoneScreen(funFact = "Le savais-tu ? Test.", onPlay = { played++ }, onFunFactTap = { tapped++ })
            }
        }
        compose.onNodeWithText("JOUER").performClick()
        compose.onNodeWithText("Le savais-tu ? Test.").performClick()
        assertEquals(1, played)
        assertEquals(1, tapped)
    }
}
