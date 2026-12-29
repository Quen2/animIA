package com.animia.mvp.ui.onboarding

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.animia.mvp.ui.theme.AnimIATheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

/** Spec US-25-30 « Interface testée » : tutoriel complet (US-01 à US-03). */
class OnboardingScreenTest {

    @get:Rule
    val compose = createComposeRule()

    @Test
    fun suivantDeuxFoisPuisDebuterTermineLeTutorielUneFois() {
        var finished = 0
        compose.setContent { AnimIATheme { OnboardingScreen(onFinish = { finished++ }) } }

        compose.onNodeWithText("Suivant").performClick()
        compose.onNodeWithText("Suivant").performClick()
        compose.onNodeWithText("Débuter l'expérience").assertIsDisplayed().performClick()

        assertEquals(1, finished)
    }

    @Test
    fun passerTermineTout() {
        var finished = 0
        compose.setContent { AnimIATheme { OnboardingScreen(onFinish = { finished++ }) } }
        compose.onNodeWithText("Passer").performClick()
        assertEquals(1, finished)
    }
}
