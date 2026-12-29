package com.animia.mvp.domain.port

import com.animia.mvp.domain.model.AnimalNames
import com.animia.mvp.domain.model.ArticleSearchResult
import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.EncyclopediaEntry
import com.animia.mvp.domain.model.HeardAnimal
import com.animia.mvp.domain.model.RecognizedAnimal
import com.animia.mvp.domain.model.SavedConsultation
import kotlinx.coroutines.flow.Flow

/*
 * Ports (architecture hexagonale) : ce dont le domaine a besoin, sans dire comment.
 * Les adaptateurs du package `data` les implémentent (Groq, PubMed, Wikipédia, TFLite…).
 * Chaque interface est petite et ciblée (ISP).
 *
 * Le domaine n'importe rien d'Android : le port photo est générique sur le type d'image (P),
 * les adaptateurs le fixent à Bitmap. C'est ce qui permet de tester les règles sans téléphone.
 */

/** Reconnaît un animal sur une photo de type [P]. Renvoie null si rien n'est reconnu. */
interface AnimalImageRecognizer<in P> {
    suspend fun recognize(photo: P): RecognizedAnimal?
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

/** État du réseau : les jeux Kids préviennent l'enfant au lieu d'afficher des cartes vides (spec US-36). */
fun interface NetworkStatus {
    fun isOnline(): Boolean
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

/** Historique des consultations, conservé sur le téléphone (spec US-13 à US-15). */
interface ConsultationHistory {
    /** Toutes les consultations, plus récentes d'abord. */
    fun observe(): Flow<List<SavedConsultation>>
    /** Ajoute ou remplace (même id) une consultation. */
    suspend fun save(consultation: SavedConsultation)
    suspend fun delete(id: Long)
    suspend fun clear()
}

/** Mémorise que le tutoriel d'introduction a été vu (spec US-03). */
interface OnboardingStore {
    val isDone: Boolean
    fun markDone()
}

/** Voix de l'appli : prononce un court texte (spec US-21). Ne fait rien si aucune voix n'est disponible. */
interface Speaker {
    fun say(text: String)
}
