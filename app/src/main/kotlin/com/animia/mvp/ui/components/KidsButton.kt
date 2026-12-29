package com.animia.mvp.ui.components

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

/** Bouton de la Kids Zone (Figma « Boutton ») : corail, libellé blanc en capitales, toucher ≥ 48 dp. */
@Composable
fun KidsButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.defaultMinSize(minHeight = 48.dp),
        shape = RoundedCornerShape(6.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = AnimIATheme.colors.action,
            contentColor = AnimIATheme.colors.text // prune sur corail : contraste ≈ 6:1 (spec US-32)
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
