package com.animia.mvp.ui.consultation

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.consultation.components.AskActions
import com.animia.mvp.ui.consultation.components.AskLiveState
import com.animia.mvp.ui.consultation.components.AskPanel
import com.animia.mvp.ui.theme.AnimIATheme
import com.animia.mvp.ui.theme.Universe
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

/** Spec US-40 : identification mise en avant, saisie compacte, texte agrandi supporté. */
class AskPanelTest {

    @get:Rule
    val compose = createComposeRule()

    private val calls = mutableListOf<String>()
    private val actions = AskActions(
        onSend = { calls += "send:$it" },
        onCamera = { calls += "photo" },
        onGallery = { calls += "galerie" },
        onVoiceToggle = { calls += "voix" },
        onSound = { calls += "cri" }
    )

    @Test
    fun accueilTuilesIdentification() {
        compose.setContent { AnimIATheme(Universe.CONSULTATION) { AskPanel(actions, AskLiveState()) } }
        compose.onNodeWithText("Photo").performClick()
        compose.onNodeWithText("Cri").performClick()
        compose.onNodeWithText("Galerie").performClick()
        compose.onNodeWithText("Voix").performClick()
        assertEquals(listOf("photo", "cri", "galerie", "voix"), calls)
    }

    @Test
    fun conversationMenuPlus() {
        compose.setContent { AnimIATheme(Universe.CONSULTATION) { AskPanel(actions, AskLiveState(), compact = true) } }
        compose.onNodeWithContentDescription("Ajouter une photo ou un cri").performClick()
        compose.onNodeWithText("Galerie").performClick()
        compose.onNodeWithContentDescription("Dicter une question").performClick()
        assertEquals(listOf("galerie", "voix"), calls)
    }

    /** Texte système à 130 % : les pilules restent sur une ligne (pas de « Gal/eri/e »). */
    @Test
    fun texteAgrandiLibellesSurUneLigne() {
        compose.setContent {
            val density = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(density.density, fontScale = 1.3f)) {
                AnimIATheme(Universe.CONSULTATION) { AskPanel(actions, AskLiveState()) }
            }
        }
        listOf("Galerie", "Voix", "Photo").forEach { label ->
            val height = compose.onNodeWithText(label, useUnmergedTree = true).getUnclippedBoundsInRoot().let { it.bottom - it.top }
            assertTrue("$label sur plusieurs lignes ($height)", height <= 40.dp)
        }
    }
}
