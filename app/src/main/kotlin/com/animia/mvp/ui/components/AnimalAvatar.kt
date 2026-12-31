package com.animia.mvp.ui.components

import com.animia.mvp.ui.components.mascot.MascotMood
import com.animia.mvp.ui.components.mascot.AnimatedMascot
import com.animia.mvp.R
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Avatar circulaire pour l'animal en cours :
 * - Affiche la photo Wikipédia si dispo
 * - Sinon retombe sur la mascotte AnimIA
 */
@Composable
fun AnimalAvatar(imageUrl: String?, size: Dp = 72.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(AnimIATheme.colors.pale)
            .border(2.dp, AnimIATheme.colors.accent, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        if (!imageUrl.isNullOrBlank()) {
            AsyncImage(
                model = imageUrl,
                contentDescription = "Photo de l'animal",
                // La chenille tant que la photo charge : plus de rond vide (spec US-42).
                placeholder = painterResource(R.drawable.mascot),
                modifier = Modifier
                    .size(size)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        } else {
            AnimatedMascot(MascotMood.REPOS, size = size * 0.9f)
        }
    }
}
