package com.animia.mvp.ui.components.mascot

import com.animia.mvp.ui.consultation.Status

/**
 * Humeurs de la chenille (spec US-48). L'ordre est le contrat avec le fichier Rive :
 * l'entrée nombre « humeur » reçoit [ordinal] (0 = REPOS … 7 = FETE). Ne pas réordonner.
 */
enum class MascotMood(val label: String) {
    REPOS("au repos"),
    SALUE("qui salue"),
    ECOUTE("qui écoute"),
    REFLECHIT("qui réfléchit"),
    PARLE("qui parle"),
    CONTENTE("contente"),
    DESOLEE("désolée"),
    FETE("qui fait la fête")
}

/** Humeur de la chenille de l'accueil selon ce que fait la consultation. */
fun moodFor(status: Status): MascotMood = when (status) {
    Status.IDLE -> MascotMood.REPOS
    Status.LISTENING, Status.RECORDING -> MascotMood.ECOUTE
    Status.CLASSIFYING, Status.SEARCHING, Status.THINKING -> MascotMood.REFLECHIT
}

/** Fin de partie : la fête à partir de la moitié des points, sinon contente pour encourager. */
fun endOfGameMood(score: Int, total: Int): MascotMood =
    if (total > 0 && score * 2 >= total) MascotMood.FETE else MascotMood.CONTENTE

/** Attente d'un jeu : réfléchit pendant le chargement, désolée s'il manque internet. */
fun waitingMood(loading: Boolean): MascotMood = if (loading) MascotMood.REFLECHIT else MascotMood.DESOLEE
