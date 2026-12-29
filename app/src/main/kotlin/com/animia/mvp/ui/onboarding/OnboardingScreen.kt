package com.animia.mvp.ui.onboarding

import androidx.compose.foundation.layout.height
import com.animia.mvp.ui.components.ForestTitleShadow
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.heading
import androidx.compose.foundation.layout.width
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.R
import com.animia.mvp.ui.components.DialogBubble
import com.animia.mvp.ui.components.Mascot
import com.animia.mvp.ui.theme.AnimIATheme

/** Tutoriel d'introduction (Figma « Intro - 4/5/6 ») : les bulles de la chenille s'empilent (spec US-01, US-02). */
@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    var step by rememberSaveable { mutableIntStateOf(0) }
    val flow = OnboardingFlow(current = step)
    Box(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.bg_forest),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onFinish, modifier = Modifier.heightIn(min = 48.dp)) {
                    Text("Passer", color = Color.White, fontSize = 16.sp)
                }
            }
            AppTitle()
            Spacer(Modifier.weight(1f))
            // La plus récente en haut, comme dans la maquette.
            Column(verticalArrangement = Arrangement.spacedBy(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                flow.visibleSteps.withIndex().reversed().forEach { (index, text) ->
                    key(index) { AppearingBubble(text) }
                }
            }
            Mascot(size = 180.dp, withBackground = false)
            Spacer(Modifier.weight(0.3f))
            BottomControls(flow, onNext = { step++ }, onFinish = onFinish)
        }
    }
}

@Composable
private fun AppearingBubble(text: String) {
    val visible = remember { MutableTransitionState(false).apply { targetState = true } }
    AnimatedVisibility(visibleState = visible, enter = fadeIn() + expandVertically()) {
        DialogBubble(text = text, modifier = Modifier.fillMaxWidth(0.85f))
    }
}

@Composable
private fun BottomControls(flow: OnboardingFlow, onNext: () -> Unit, onFinish: () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Row(
            Modifier.weight(1f).clearAndSetSemantics { contentDescription = flow.progressLabel },
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            flow.steps.indices.forEach { i ->
                Box(
                    Modifier
                        .size(if (i == flow.current) 12.dp else 8.dp)
                        .background(if (i <= flow.current) Color.White else Color.White.copy(alpha = 0.45f), CircleShape)
                        .align(Alignment.CenterVertically)
                )
            }
        }
        Button(
            onClick = if (flow.isLast) onFinish else onNext,
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AnimIATheme.colors.primary),
            modifier = Modifier.heightIn(min = 48.dp)
        ) {
            Text(if (flow.isLast) "Débuter l'expérience" else "Suivant", fontSize = 16.sp)
        }
    }
}

/** Titre « AnimIA » blanc, ombré et souligné (maquette « Intro »). */
@Composable
private fun AppTitle() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "AnimIA",
            style = AnimIATheme.typography.appTitle.copy(color = Color.White, shadow = ForestTitleShadow),
            modifier = Modifier.semantics { heading() }
        )
        Box(Modifier.width(256.dp).height(3.dp).background(Color.White))
    }
}
