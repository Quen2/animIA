package com.animia.mvp.ui.kidszone.quiz

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.animia.mvp.domain.usecase.QuizGame
import com.animia.mvp.ui.components.KidsButton
import com.animia.mvp.ui.components.Mascot
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import com.animia.mvp.ui.theme.AnimIATheme

private val RightGreen = Color(0xFF38AC6D)

/** Quiz « Reconnais l'animal » (spec US-18a). */
@Composable
fun QuizScreen(viewModel: QuizViewModel, onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val state by viewModel.state.collectAsState()
    Column(
        Modifier
            .fillMaxSize()
            .background(AnimIATheme.colors.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
            .padding(bottom = LocalNavBarClearance.current + 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour", tint = AnimIATheme.colors.pale)
            }
            Text("Reconnais l'animal", style = AnimIATheme.typography.title, color = AnimIATheme.colors.pale,
                modifier = Modifier.semantics { heading() })
        }
        when (val s = state) {
            QuizUiState.Loading -> Waiting("Je prépare les questions…", loading = true)
            QuizUiState.NoPhotos -> {
                Waiting("Il faut internet pour voir les photos des animaux.", loading = false)
                KidsButton("Réessayer", onClick = viewModel::newGame)
            }
            is QuizUiState.Playing ->
                if (s.game.isOver) GameOver(s.game, onReplay = viewModel::newGame, onBack = onBack)
                else Question(s.game, onAnswer = viewModel::answer, onNext = viewModel::next)
        }
    }
}

@Composable
private fun ColumnScope.Waiting(message: String, loading: Boolean) {
    Spacer(Modifier.height(40.dp))
    Mascot(size = 160.dp, withBackground = false)
    if (loading) CircularProgressIndicator(color = AnimIATheme.colors.pale, modifier = Modifier.size(28.dp))
    Text(message, style = AnimIATheme.typography.subtitle, color = Color.White, textAlign = TextAlign.Center)
}

@Composable
private fun Question(game: QuizGame, onAnswer: (String) -> Unit, onNext: () -> Unit) {
    val question = game.current
    Text("Question ${game.index + 1} sur ${game.questions.size} · Score : ${game.score}",
        color = AnimIATheme.colors.pale, fontSize = 15.sp)
    AsyncImage(
        model = question.imageUrl,
        contentDescription = "Photo de l'animal à reconnaître",
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxWidth().height(230.dp).clip(RoundedCornerShape(24.dp)).background(AnimIATheme.colors.primary)
    )
    Text("Qui suis-je ?", style = AnimIATheme.typography.title, color = Color.White, fontSize = 24.sp)
    question.choices.forEach { name -> ChoiceButton(name, game, onAnswer) }
    if (game.answered) {
        Text(
            if (game.isCorrect) "Bravo !" else "Raté, c'était : ${question.animal.name}",
            style = AnimIATheme.typography.title,
            color = if (game.isCorrect) AnimIATheme.colors.accent else AnimIATheme.colors.highlight,
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
        )
        KidsButton(if (game.isLastQuestion) "Voir mon score" else "Question suivante", onClick = onNext)
    }
}

@Composable
private fun ChoiceButton(name: String, game: QuizGame, onAnswer: (String) -> Unit) {
    val isRight = name == game.current.animal.name
    val container = when {
        !game.answered -> AnimIATheme.colors.accent
        isRight -> RightGreen
        name == game.picked -> AnimIATheme.colors.primary
        else -> AnimIATheme.colors.accent.copy(alpha = 0.5f)
    }
    Button(
        onClick = { onAnswer(name) },
        enabled = !game.answered,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = container, contentColor = AnimIATheme.colors.text,
            disabledContainerColor = container,
            disabledContentColor = if (game.answered && (isRight || name == game.picked)) Color.White else AnimIATheme.colors.text
        ),
        modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
    ) {
        Text(name.replaceFirstChar { it.uppercase() }, style = AnimIATheme.typography.subtitle, fontSize = 18.sp)
    }
}

@Composable
private fun ColumnScope.GameOver(game: QuizGame, onReplay: () -> Unit, onBack: () -> Unit) {
    Spacer(Modifier.height(24.dp))
    Mascot(size = 160.dp, withBackground = false)
    Text("${game.score} bonnes réponses sur ${game.questions.size}",
        style = AnimIATheme.typography.title, color = Color.White, fontSize = 26.sp, textAlign = TextAlign.Center)
    Text(QuizGame.encouragement(game.score, game.questions.size),
        style = AnimIATheme.typography.subtitle, color = AnimIATheme.colors.pale, textAlign = TextAlign.Center)
    KidsButton("Rejouer", onClick = onReplay)
    KidsButton("Retour", onClick = onBack)
}
