package com.animia.mvp.ui.navigation

import dev.chrisbanes.haze.haze
import dev.chrisbanes.haze.HazeState
import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.animia.mvp.AnimIAApplication
import com.animia.mvp.ui.consultation.ChatScreen
import com.animia.mvp.ui.consultation.ChatViewModel
import com.animia.mvp.ui.history.HistoryScreen
import com.animia.mvp.ui.kidszone.KidsZoneTab
import com.animia.mvp.ui.onboarding.OnboardingScreen
import com.animia.mvp.ui.settings.SettingsScreen
import com.animia.mvp.ui.theme.AnimIATheme
import com.animia.mvp.ui.theme.KidsPalette
import com.animia.mvp.ui.kidszone.games.KidsGame
import kotlinx.coroutines.launch

/**
 * Racine de l'app (spec US-33) : trois pages glissables (Historique, Accueil, Kids Zone), la barre en
 * pilule par-dessus, les Réglages et le tutoriel posés au-dessus du tout.
 */
@OptIn(ExperimentalLayoutApi::class, ExperimentalFoundationApi::class)
@Composable
fun AnimIAApp() {
    val pages = TopLevelDestination.entries
    val pager = rememberPagerState(initialPage = TopLevelDestination.START.ordinal) { pages.size }
    val scope = rememberCoroutineScope()
    val current = pages[pager.currentPage]
    val goTo = { destination: TopLevelDestination -> scope.launch { pager.animateScrollToPage(destination.ordinal) }; Unit }

    val onboardingStore = (LocalContext.current.applicationContext as AnimIAApplication).container.onboardingStore
    var showOnboarding by rememberSaveable { mutableStateOf(!onboardingStore.isDone) }
    var showSettings by rememberSaveable { mutableStateOf(false) }
    var overlayOnPage by rememberSaveable { mutableStateOf(false) }
    // Jeu choisi dans la Kids Zone : donne aussi son thème à la barre (spec US-35).
    var kidsGame by rememberSaveable { mutableStateOf(KidsGame.QUIZ) }
    // Partagé avec l'Accueil (même ViewModel au niveau de l'activité) : rouvrir une consultation.
    val chat: ChatViewModel = viewModel(factory = ChatViewModel.Factory)

    // Pages claires de la Kids Zone : icônes foncées ; consultation sombre : icônes claires (spec US-39).
    StatusBarIcons(dark = current == TopLevelDestination.KIDS_ZONE && !showSettings && !showOnboarding)
    BackHandler(enabled = current != TopLevelDestination.START && !showSettings) { goTo(TopLevelDestination.START) }

    AnimIATheme(current.universe) {
        val keyboardOpen = WindowInsets.isImeVisible
        val clearance = if (keyboardOpen) 0.dp else
            NavBarClearance + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
        val pagesGlass = remember { HazeState() }
        Box(Modifier.fillMaxSize()) {
            Box(Modifier.fillMaxSize().haze(pagesGlass)) { CompositionLocalProvider(LocalNavBarClearance provides clearance) {
                HorizontalPager(
                    state = pager,
                    beyondViewportPageCount = pages.size - 1,
                    userScrollEnabled = !keyboardOpen && !overlayOnPage,
                    key = { pages[it].name }
                ) { index ->
                    val page = pages[index]
                    CompositionLocalProvider(LocalPageActive provides (page == current && !showSettings)) {
                        AnimIATheme(page.universe) {
                            when (page) {
                                TopLevelDestination.HISTORY -> HistoryScreen(
                                    onBack = null,
                                    onOpen = { saved -> chat.restore(saved); goTo(TopLevelDestination.HOME) }
                                )
                                TopLevelDestination.HOME -> ChatScreen(
                                    viewModel = chat,
                                    onOpenSettings = { showSettings = true },
                                    onOverlayChange = { overlayOnPage = it }
                                )
                                TopLevelDestination.KIDS_ZONE -> KidsZoneTab(kidsGame, onSelect = { kidsGame = it })
                            }
                        }
                    }
                }
            } }
            if (!showOnboarding && !keyboardOpen && !overlayOnPage) {
                val bar = @Composable {
                    AnimIABottomBar(current = current, onSelect = goTo, modifier = Modifier.align(Alignment.BottomCenter), backdrop = pagesGlass)
                }
                if (current == TopLevelDestination.KIDS_ZONE) KidsPalette(kidsGame.palette) { bar() } else bar()
            }
            if (showSettings) {
                AnimIATheme(TopLevelDestination.HOME.universe) {
                    BackHandler { showSettings = false }
                    SettingsScreen(
                        onBack = { showSettings = false },
                        onReplayTutorial = { showSettings = false; showOnboarding = true }
                    )
                }
            }
            if (showOnboarding) {
                AnimIATheme(TopLevelDestination.HOME.universe) {
                    OnboardingScreen(onFinish = {
                        onboardingStore.markDone()
                        showOnboarding = false
                        goTo(TopLevelDestination.HOME)
                    })
                }
            }
        }
    }
}

/** Vrai pour la page affichée : ses Retour internes (jeux) ne s'activent que là. */
val LocalPageActive = compositionLocalOf { true }

/** Icônes de la barre d'état : foncées sur fond clair, claires sur fond sombre. */
@Composable
private fun StatusBarIcons(dark: Boolean) {
    val view = LocalView.current
    if (view.isInEditMode) return
    SideEffect {
        val window = (view.context as Activity).window
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = dark
    }
}
