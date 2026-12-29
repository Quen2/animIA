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
import com.animia.mvp.ui.kidszone.decor.DecorScene
import com.animia.mvp.ui.kidszone.decor.DecorViewModel
import com.animia.mvp.ui.kidszone.games.GamesMenu
import com.animia.mvp.ui.kidszone.games.KidsGame
import com.animia.mvp.ui.kidszone.memory.MemoryScreen
import com.animia.mvp.ui.kidszone.memory.MemoryViewModel
import com.animia.mvp.ui.kidszone.quiz.QuizScreen
import com.animia.mvp.ui.kidszone.seek.SeekScreen
import com.animia.mvp.ui.kidszone.seek.SeekViewModel
import com.animia.mvp.ui.kidszone.quiz.QuizViewModel

/**
 * Onglet Kids Zone : accueil avec Fun Fact (US-19) → menu des jeux (US-18) → un jeu (US-18a, US-18b, US-18c).
 * Retour remonte d'un niveau.
 */
@Composable
fun KidsZoneTab() {
    var inMenu by rememberSaveable { mutableStateOf(false) }
    var game by rememberSaveable { mutableStateOf<KidsGame?>(null) }
    // Chaque lancement crée une nouvelle partie (nouvelle clé de ViewModel).
    var round by rememberSaveable { mutableIntStateOf(0) }

    when (val current = game) {
        KidsGame.QUIZ -> QuizScreen(
            viewModel(key = "quiz$round", factory = QuizViewModel.Factory),
            onBack = { game = null }
        )
        KidsGame.MEMORY -> MemoryScreen(
            viewModel(key = "memory$round", factory = MemoryViewModel.Factory),
            onBack = { game = null }
        )
        KidsGame.SEEK -> SeekScreen(
            viewModel(key = "seek$round", factory = SeekViewModel.Factory),
            onBack = { game = null }
        )
        null -> if (inMenu) {
            GamesMenu(onPick = { round++; game = it }, onBack = { inMenu = false })
        } else {
            val kids: KidsZoneViewModel = viewModel(factory = KidsZoneViewModel.Factory)
            val funFact by kids.funFact.collectAsState()
            // Nouvelle anecdote à chaque arrivée sur l'accueil Kids Zone (spec US-19).
            LaunchedEffect(Unit) { kids.newFact() }
            val decor: DecorViewModel = viewModel(factory = DecorViewModel.Factory)
            val decorState by decor.state.collectAsState()
            KidsZoneScreen(
                funFact = funFact,
                onPlay = { inMenu = true },
                onFunFactTap = kids::newFact,
                decor = { DecorScene(decorState, decor::previousScene, decor::nextScene, decor::tap) }
            )
        }
    }
}
