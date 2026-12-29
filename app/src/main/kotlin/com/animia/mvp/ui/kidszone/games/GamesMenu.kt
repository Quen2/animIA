package com.animia.mvp.ui.kidszone.games

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.ui.theme.AnimIATheme

/** Jeux de la Kids Zone. */
enum class KidsGame(val title: String, val description: String) {
    QUIZ("Reconnais l'animal", "Une photo, trois noms : trouve le bon !"),
    MEMORY("Memory des animaux", "Retrouve chaque animal et son nom."),
    SEEK("Cherche et trouve", "Trouve l'animal caché dans le décor.")
}

/** Menu des jeux, ouvert par JOUER (spec US-18 / US-18b). */
@Composable
fun GamesMenu(onPick: (KidsGame) -> Unit, onBack: () -> Unit) {
    GamePage("Choisis un jeu", onBack) {
        KidsGame.entries.forEach { game ->
            Column(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(AnimIATheme.colors.primary)
                    .clickable(role = Role.Button, onClick = { onPick(game) })
                    .padding(20.dp)
            ) {
                Text(game.title, style = AnimIATheme.typography.title, color = AnimIATheme.colors.pale, fontSize = 24.sp)
                Text(game.description, style = AnimIATheme.typography.subtitle, color = Color.White, fontSize = 16.sp)
            }
        }
    }
}
