package com.animia.mvp.ui.navigation.placeholder

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.components.DialogBubble
import com.animia.mvp.ui.components.Mascot
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import com.animia.mvp.ui.theme.AnimIATheme

/** Écran d'attente d'une section pas encore livrée. À supprimer quand son US livre l'écran. */
@Composable
fun ComingSoonScreen(sectionName: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AnimIATheme.colors.background)
            .statusBarsPadding()
            .padding(bottom = LocalNavBarClearance.current)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DialogBubble("Bientôt ici : $sectionName !")
        Spacer(Modifier.height(8.dp))
        Mascot(size = 180.dp, withBackground = false)
    }
}
