package com.animia.mvp.ui.onboarding

import androidx.compose.ui.unit.dp
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.animia.mvp.ui.theme.AnimIATheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

/** Spec US-25-30 « Interface testée » : tutoriel complet (US-01 à US-03) ; US-37 « Zones de toucher ». */
class OnboardingScreenTest {

    @get:Rule
    val compose = createComposeRule()

    @Test
    fun suivantDeuxFoisPuisDebuterTermineLeTutorielUneFois() {
        var finished = 0
        compose.setContent { AnimIATheme { OnboardingScreen(onFinish = { finished++ }) } }

        compose.onNodeWithText("Bienvenue !").assertIsDisplayed()
        compose.onNodeWithText("Suivant", substring = true).performClick()
        compose.onNodeWithText("Suivant", substring = true).performClick()
        compose.onNodeWithText("Débuter l'expérience", substring = true).assertIsDisplayed().performClick()

        assertEquals(1, finished)
    }

    @Test
    fun passerTermineTout() {
        var finished = 0
        compose.setContent { AnimIATheme { OnboardingScreen(onFinish = { finished++ }) } }
        compose.onNodeWithText("Passer").performClick()
        assertEquals(1, finished)
    }

    @Test
    fun boutonsAuMoins48dp() {
        compose.setContent { AnimIATheme { OnboardingScreen(onFinish = {}) } }
        compose.onNodeWithTag("passer").assertHeightIsAtLeast(48.dp)
        compose.onNodeWithTag("suivant").assertHeightIsAtLeast(48.dp)
    }
}
