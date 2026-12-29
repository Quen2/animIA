package com.animia.mvp.domain.model

/**
 * Animal reconnu sur une photo (par l'IA de vision ou par les modèles locaux).
 *
 * @param confidence certitude de 0 à 100
 */
data class RecognizedAnimal(
    val commonName: String?,
    val scientificName: String?,
    val confidence: Int
) {
    val isIdentified: Boolean get() = commonName != null || scientificName != null
    val displayName: String get() = commonName ?: scientificName ?: "Animal"
}

/**
 * Animal reconnu à son cri.
 *
 * @param displayName nom affiché (français)
 * @param searchName  nom commun anglais, utilisé pour chercher les articles
 */
data class HeardAnimal(
    val displayName: String,
    val searchName: String
)

/** Noms d'animal extraits d'une question écrite (l'un ou l'autre peut manquer). */
data class AnimalNames(
    val commonName: String?,
    val scientificName: String?,
    /** Nom commun en français, pour l'affichage (spec US-32) ; [commonName] reste l'anglais de recherche. */
    val frenchName: String? = null
) {
    companion object {
        val NONE = AnimalNames(null, null)
    }
}

/** Sujet d'une question : ce qu'on affiche et ce qu'on cherche. */
data class QuestionSubject(
    val displayName: String,
    val scientificName: String?,
    val searchName: String
)
