package com.animia.mvp.ui.kidszone.games

import com.animia.mvp.domain.model.Habitat
import com.animia.mvp.ui.theme.AnimIAColors

/** Jeux de la Kids Zone, chacun avec son onglet, son milieu et son thème (spec US-35). */
enum class KidsGame(
    val tab: String,
    val title: String,
    val description: String,
    val habitat: Habitat,
    val palette: AnimIAColors
) {
    QUIZ("Quiz", "Reconnais l'animal", "Une photo, trois noms : trouve le bon !", Habitat.FORET, AnimIAColors.KidsForest),
    MEMORY("Memory", "Memory des animaux", "Retourne les cartes et retrouve les paires.", Habitat.NEIGE, AnimIAColors.KidsSnow),
    SEEK("Cherche", "Cherche et trouve", "Trouve l'animal caché dans le décor.", Habitat.SAVANE, AnimIAColors.KidsSavanna);

    fun next(): KidsGame = entries[(ordinal + 1).mod(entries.size)]
    fun previous(): KidsGame = entries[(ordinal - 1).mod(entries.size)]
}
