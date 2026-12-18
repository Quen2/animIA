package com.animia.mvp.domain.port

import android.graphics.Bitmap
import com.animia.mvp.domain.model.AnimalNames
import com.animia.mvp.domain.model.ArticleSearchResult
import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.EncyclopediaEntry
import com.animia.mvp.domain.model.HeardAnimal
import com.animia.mvp.domain.model.RecognizedAnimal

/*
 * Ports (architecture hexagonale) : ce dont le domaine a besoin, sans dire comment.
 * Les adaptateurs du package `data` les implémentent (Groq, PubMed, Wikipédia, TFLite…).
 * Chaque interface est petite et ciblée (ISP).
 *
 * Compromis assumé : Bitmap est un type Android. Le sortir du domaine demanderait un
 * type image maison et une conversion de plus, sans gain réel pour ce projet.
 */

/** Reconnaît un animal sur une photo. Renvoie null si rien n'est reconnu. */
interface AnimalImageRecognizer {
    suspend fun recognize(photo: Bitmap): RecognizedAnimal?
}

/** Écoute le micro et reconnaît un animal à son cri. */
interface AnimalSoundRecognizer {
    val isAvailable: Boolean
    suspend fun listenAndRecognize(): HeardAnimal?
}

/** Source d'articles scientifiques. */
interface ArticleRepository {
    suspend fun search(scientificName: String?, commonName: String?): ArticleSearchResult
}

/** Source encyclopédique (texte + photo de l'animal). */
interface EncyclopediaRepository {
    suspend fun findEntry(scientificName: String?, commonName: String?): EncyclopediaEntry?
    suspend fun findImage(scientificName: String?, commonName: String?): String?
}

/** Assistant conversationnel (LLM). */
interface AssistantGateway {
    val isConfigured: Boolean
    suspend fun complete(turns: List<ConversationTurn>): String
}

/** Trouve l'animal dont parle une question écrite. */
interface AnimalNameExtractor {
    suspend fun extract(question: String): AnimalNames
}
