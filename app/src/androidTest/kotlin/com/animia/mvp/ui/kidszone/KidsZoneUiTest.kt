package com.animia.mvp.ui.kidszone

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.animia.mvp.ui.kidszone.games.GamesMenu
import com.animia.mvp.ui.kidszone.games.KidsGame
import com.animia.mvp.ui.theme.AnimIATheme
import com.animia.mvp.ui.theme.Universe
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

/** Spec US-25-30 « Interface testée » : accueil Kids Zone et menu des jeux. */
class KidsZoneUiTest {

    @get:Rule
    val compose = createComposeRule()

    @Test
    fun menuAfficheLesTroisJeuxEtTransmetLeChoix() {
        var picked: KidsGame? = null
        compose.setContent { AnimIATheme(Universe.KIDS) { GamesMenu(onPick = { picked = it }, onBack = {}) } }

        KidsGame.entries.forEach { compose.onNodeWithText(it.title).assertIsDisplayed() }
        compose.onNodeWithText("Memory des animaux").performClick()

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
