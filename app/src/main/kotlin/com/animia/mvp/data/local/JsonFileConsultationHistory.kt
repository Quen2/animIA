package com.animia.mvp.data.local

import com.animia.mvp.domain.model.ConsultationKind
import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.SavedConsultation
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.ConsultationHistory
import java.io.File
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

/**
 * Historique dans un fichier JSON du stockage privé de l'appli (spec US-13, design §1-2).
 * Adaptateur du port [ConsultationHistory] : on pourra passer à Room sans toucher l'UI.
 */
class JsonFileConsultationHistory(
    private val file: File,
    private val io: CoroutineDispatcher = Dispatchers.IO,
    private val maxEntries: Int = 100
) : ConsultationHistory {

    private val mutex = Mutex()
    private val entries = MutableStateFlow<List<SavedConsultation>?>(null)
    private val json = Json { ignoreUnknownKeys = true }

    override fun observe(): Flow<List<SavedConsultation>> =
        entries.onStart { ensureLoaded() }.filterNotNull()

    override suspend fun save(consultation: SavedConsultation) = update { list ->
        (listOf(consultation) + list.filter { it.id != consultation.id })
            .sortedByDescending { it.savedAt }
            .take(maxEntries)
    }

    override suspend fun delete(id: Long) = update { list -> list.filter { it.id != id } }

    override suspend fun clear() = update { emptyList() }

    private suspend fun update(change: (List<SavedConsultation>) -> List<SavedConsultation>) {
        mutex.withLock {
            val current = entries.value ?: read()
            val next = change(current)
            write(next)
            entries.value = next
        }
    }

    private suspend fun ensureLoaded() {
        if (entries.value != null) return
        mutex.withLock { if (entries.value == null) entries.value = read() }
    }

    private suspend fun read(): List<SavedConsultation> = withContext(io) {
        if (!file.exists()) return@withContext emptyList()
        try {
            json.decodeFromString(ListSerializer(SavedDto.serializer()), file.readText()).map { it.toDomain() }
        } catch (e: SerializationException) {
            emptyList()
        } catch (e: IllegalArgumentException) {
            emptyList()
        }
    }

    /** Écriture atomique : fichier temporaire puis renommage. */
    private suspend fun write(list: List<SavedConsultation>) = withContext(io) {
        file.parentFile?.mkdirs()
        val tmp = File(file.parentFile, file.name + ".tmp")
        tmp.writeText(json.encodeToString(ListSerializer(SavedDto.serializer()), list.map { SavedDto.from(it) }))
        if (!tmp.renameTo(file)) {
            file.delete()
            tmp.renameTo(file)
        }
    }
}

@Serializable
private data class TurnDto(val speaker: String, val content: String)

@Serializable
private data class ArticleDto(
    val id: String, val title: String, val authors: String, val journal: String,
    val year: String, val url: String, val abstractText: String? = null
)

@Serializable
private data class SavedDto(
    val id: Long, val kind: String, val savedAt: Long, val animal: String? = null,
    val scientificName: String? = null, val imageUrl: String? = null,
    val turns: List<TurnDto> = emptyList(), val articles: List<ArticleDto> = emptyList()
) {
    fun toDomain() = SavedConsultation(
        id, ConsultationKind.valueOf(kind), savedAt, animal, scientificName, imageUrl,
        turns.map { ConversationTurn(Speaker.valueOf(it.speaker), it.content) },
        articles.map { ScientificArticle(it.id, it.title, it.authors, it.journal, it.year, it.url, it.abstractText) }
    )

    companion object {
        fun from(c: SavedConsultation) = SavedDto(
            c.id, c.kind.name, c.savedAt, c.animal, c.scientificName, c.imageUrl,
            c.turns.map { TurnDto(it.speaker.name, it.content) },
            c.articles.map { ArticleDto(it.id, it.title, it.authors, it.journal, it.year, it.url, it.abstractText) }
        )
    }
}
