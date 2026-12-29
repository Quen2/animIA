package com.animia.mvp.ui.kidszone

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.animia.mvp.ui.kidszone.decor.DecorViewModel
import com.animia.mvp.ui.kidszone.games.KidsGame
import com.animia.mvp.ui.kidszone.memory.MemoryScreen
import com.animia.mvp.ui.kidszone.memory.MemoryViewModel
import com.animia.mvp.ui.kidszone.quiz.QuizScreen
import com.animia.mvp.ui.kidszone.quiz.QuizViewModel
import com.animia.mvp.ui.kidszone.seek.SeekScreen
import com.animia.mvp.ui.kidszone.seek.SeekViewModel
import com.animia.mvp.ui.theme.KidsPalette

/**
 * Page Kids Zone (spec US-35) : accueil avec le carré à onglets ; JOUER lance le jeu sélectionné.
 * Le jeu sélectionné vient de la racine, qui donne aussi son thème à la barre de navigation.
 */
@Composable
fun KidsZoneTab(selected: KidsGame, onSelect: (KidsGame) -> Unit) {
    var playing by rememberSaveable { mutableStateOf(false) }
    // Chaque lancement crée une nouvelle partie (nouvelle clé de ViewModel).
    var round by rememberSaveable { mutableIntStateOf(0) }
    val back = { playing = false }

    KidsPalette(selected.palette) {
        if (playing) {
            when (selected) {
                KidsGame.QUIZ -> QuizScreen(viewModel(key = "quiz$round", factory = QuizViewModel.Factory), onBack = back)
                KidsGame.MEMORY -> MemoryScreen(viewModel(key = "memory$round", factory = MemoryViewModel.Factory), onBack = back)
                KidsGame.SEEK -> SeekScreen(viewModel(key = "seek$round", factory = SeekViewModel.Factory), onBack = back)
            }
        } else {
            val kids: KidsZoneViewModel = viewModel(factory = KidsZoneViewModel.Factory)
            val funFact by kids.funFact.collectAsState()
            // Nouvelle anecdote à chaque arrivée sur l'accueil Kids Zone (spec US-19).
            LaunchedEffect(Unit) { kids.newFact() }
            val decor: DecorViewModel = viewModel(factory = DecorViewModel.Factory)
            val decorState by decor.state.collectAsState()
            LaunchedEffect(selected) { decor.show(selected.habitat) }
            KidsZoneScreen(
                funFact = funFact,
                onFunFactTap = kids::newFact,
                card = { modifier ->
                    GameCard(selected, onSelect, decorState, decor::tap, modifier, onPlay = { round++; playing = true })
                }
            )
        }
    }
}
