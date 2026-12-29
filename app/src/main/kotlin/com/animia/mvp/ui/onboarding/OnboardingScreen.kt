package com.animia.mvp.ui.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.ui.components.DialogBubble
import com.animia.mvp.ui.components.DialogBubbleVariant
import com.animia.mvp.ui.components.Mascot
import com.animia.mvp.ui.consultation.components.ForestBackdrop
import com.animia.mvp.ui.consultation.components.PillButton
import com.animia.mvp.ui.theme.AnimIATheme
/**
 * Tutoriel d'introduction (Figma « Intro - 4/5/6 ») : les bulles de la chenille s'empilent (spec US-01, US-02).
 * Style sombre façon Agroverde (spec US-37) : fond forêt assombri, grand titre blanc, bouton pilule blanc.
 */
@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    var step by rememberSaveable { mutableIntStateOf(0) }
    val flow = OnboardingFlow(current = step)
    Box(Modifier.fillMaxSize()) {
        ForestBackdrop()
        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 8.dp)
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("AnimIA", style = AnimIATheme.typography.appTitle.copy(color = Color.White, fontSize = 20.sp))
                Spacer(Modifier.weight(1f))
                TextButton(onClick = onFinish, modifier = Modifier.heightIn(min = 48.dp).testTag("passer")) {
                    Text("Passer", color = Color.White.copy(alpha = 0.8f), fontSize = 16.sp)
                }
            }
            Spacer(Modifier.height(20.dp))
            StepPill(flow)
            Spacer(Modifier.height(12.dp))
            AnimatedContent(targetState = flow.title, transitionSpec = { fadeIn() togetherWith fadeOut() }, label = "titre") { title ->
                Text(
                    title,
                    color = Color.White,
                    fontSize = 40.sp,
                    lineHeight = 44.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.semantics { heading() }
                )
            }
            Spacer(Modifier.weight(1f))
            // La plus récente en haut, comme dans la maquette.
            Column(
                Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                flow.visibleSteps.withIndex().reversed().forEach { (index, text) ->
                    key(index) { AppearingBubble(text) }
                }
            }
            Box(Modifier.padding(start = 8.dp)) { Mascot(size = 160.dp, withBackground = false) }
            Spacer(Modifier.height(16.dp))
            PillButton(
                label = if (flow.isLast) "Débuter l'expérience  ↗" else "Suivant  ↗",
                filled = true,
                onClick = { if (flow.isLast) onFinish() else step++ },
                modifier = Modifier.fillMaxWidth().testTag("suivant")
            )
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun AppearingBubble(text: String) {
    val visible = remember { MutableTransitionState(false).apply { targetState = true } }
    AnimatedVisibility(visibleState = visible, enter = fadeIn() + expandVertically()) {
        DialogBubble(text = text, variant = DialogBubbleVariant.NIGHT, modifier = Modifier.fillMaxWidth(0.9f))
    }
}

/** « 1 / 3 » dans une pilule à filet, lu « Étape 1 sur 3 » par TalkBack. */
@Composable
private fun StepPill(flow: OnboardingFlow) {
    Text(
        "${flow.current + 1} / ${flow.steps.size}",
        color = Color.White,
        fontSize = 14.sp,
        modifier = Modifier
            .border(1.dp, Color.White.copy(alpha = 0.5f), RoundedCornerShape(50))
            .padding(horizontal = 14.dp, vertical = 6.dp)
            .clearAndSetSemantics { contentDescription = flow.progressLabel }
    )
}
