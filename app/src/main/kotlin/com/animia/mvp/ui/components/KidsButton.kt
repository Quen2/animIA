package com.animia.mvp.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.theme.AnimIATheme
import com.animia.mvp.ui.theme.Universe

/**
 * Bouton de la Kids Zone (Figma « Boutton ») : libellé en capitales, toucher ≥ 48 dp.
 * Par défaut dans la couleur du carré (posé sur la page) ; dans le carré, couleur de la page (spec US-39).
 */
@Composable
fun KidsButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = AnimIATheme.colors.primary,
    contentColor: Color = AnimIATheme.colors.onPrimary
) {
    Button(
        onClick = onClick,
        modifier = modifier.defaultMinSize(minHeight = 48.dp),
        shape = RoundedCornerShape(6.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Text(text = label.uppercase(), style = AnimIATheme.typography.game)
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF4F4F4)
@Composable
private fun KidsButtonPreview() {
    AnimIATheme(Universe.KIDS) {
        KidsButton("Jouer", onClick = {}, modifier = Modifier.padding(16.dp))
    }
}
