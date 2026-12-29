package com.animia.mvp.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Couleurs nommées par rôle, pour que les deux univers partagent les mêmes composants.
 * Valeurs : variables de la page Figma « Charte graphique ».
 */
@Immutable
data class AnimIAColors(
    /** Fond des écrans. */
    val background: Color,
    /** Couleur de marque : barres, bulle foncée, titres. */
    val primary: Color,
    /** Boutons d'action. */
    val action: Color,
    /** Accent vif. */
    val accent: Color,
    /** Teinte pâle : bulle claire, zones vides. */
    val pale: Color,
    /** Mise en avant douce (Fun Fact, encarts). */
    val highlight: Color,
    val neutral: Color = Neutral,
    val surface: Color = Color.White,
    val onPrimary: Color = Color.White,
    val text: Color = Color(0xFF1B1B1B),
    val textMuted: Color = Color(0xFF6B6B6B),
    /**
     * Variante de [primary] pour le texte de taille normale et les fonds derrière un texte blanc :
     * contraste d'au moins 4,5:1 (spec US-32c). [primary] reste pour les titres, barres et icônes.
     */
    val primaryStrong: Color = primary,
    /** Légende posée sur une photo assombrie (skill verdant-dusk-field). */
    val soft: Color = textMuted,
    /** Filet discret d'une carte / filet du verre (skill verdant-dusk-field, spec US-38). */
    val line: Color = Color.Transparent,
    val lineStrong: Color = Color.Transparent,
    /** Étoiles et notes. */
    val star: Color = Color(0xFFE99C00)
) {
    companion object {
        private val Neutral = Color(0xFFF4F4F4)

        /**
         * Consultation : direction sombre inspirée d'Agroverde (spec US-33) — fond vert presque noir,
         * texte blanc, accent vert clair. Le vert de la charte (#2F8F5B) reste dans la mascotte.
         */
        // Tokens mesurés du skill Kōbō verdant-dusk-field (spec US-38).
        val Consultation = AnimIAColors(
            background = Color(0xFF141611),  // --bg
            primary = Color(0xFF8FD19E),     // --accent : état actif, donnée
            action = Color(0xFFFFFFFF),      // --pill : boutons pilule blancs
            accent = Color(0xFF57B060),
            pale = Color(0xFF1A1F19),        // bulle de la mascotte = carte
            highlight = Color(0xFF1A1F19),
            neutral = Color(0xFF212620),     // --surface-2 assombri (#232822 → 4,46:1 avec --muted) : champ, pilule sombre
            surface = Color(0xFF1A1F19),     // --surface : cartes
            onPrimary = Color(0xFF141611),   // --on-pill
            text = Color(0xFFF4F5F1),        // --text
            textMuted = Color(0xFF8A8D86),   // --muted
            primaryStrong = Color(0xFF8FD19E),
            soft = Color(0xFFB5B8B1),        // --soft : légendes sur photo
            line = Color(0x12FFFFFF),        // --line : blanc 7 %
            lineStrong = Color(0x24FFFFFF)   // --line-strong : blanc 14 %
        )
        val Kids = AnimIAColors(
            background = Color(0xFF610A3C), // Background kids 1
            primary = Color(0xFF4B5674),    // Background kids 2
            action = Color(0xFFF3A18A),     // button kids 1
            accent = Color(0xFFB3ECF2),     // button kids 2
            pale = Color(0xFFFDD2A7),       // FDD2A7
            highlight = Color(0xFFFAD29E)   // Fun fact
        )

        /**
         * Thèmes des jeux de la Kids Zone, repris de la maquette Figma (spec US-39) : page claire,
         * carré foncé, titre coloré. text = texte sur la page, onPrimary = texte sur le carré.
         */
        val KidsForest = kidsLight(
            page = Color(0xFFF3A18A), square = Color(0xFF610A3C), title = Color(0xFFC37071),
            text = Color(0xFF610A3C), onSquare = Color.White, card = Color(0xFFFDE3DA)
        )
        val KidsSnow = kidsLight(
            page = Color(0xFFB3ECF2), square = Color(0xFF4B5674), title = Color(0xFF637991),
            text = Color(0xFF3A4360), onSquare = Color.White, card = Color(0xFFE6F9FB)
        )
        val KidsSavanna = kidsLight(
            page = Color(0xFFFDD2A7), square = Color(0xFFD2A370), title = Color(0xFFF5C99D),
            text = Color(0xFF5C3A17), onSquare = Color(0xFF3B250E), card = Color(0xFFFFEEDC)
        )

        private fun kidsLight(page: Color, square: Color, title: Color, text: Color, onSquare: Color, card: Color) =
            AnimIAColors(
                background = page, primary = square, action = page, accent = title, pale = onSquare,
                highlight = card, surface = card, onPrimary = onSquare, text = text, textMuted = text,
                primaryStrong = square
            )
    }
}
