package com.animia.mvp.ui.consultation

import android.graphics.Bitmap
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.animia.mvp.AnimIAApplication
import com.animia.mvp.data.ml.PhotoLoader
import com.animia.mvp.domain.port.AnimalSoundRecognizer
import com.animia.mvp.domain.model.ConsultationKind
import com.animia.mvp.domain.model.SavedConsultation
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.ConsultationHistory
import com.animia.mvp.domain.usecase.AskAssistantUseCase
import com.animia.mvp.domain.usecase.SummarizeArticleUseCase
import com.animia.mvp.domain.usecase.TranslateTitlesUseCase
import com.animia.mvp.domain.usecase.FindQuestionSubjectUseCase
import com.animia.mvp.domain.usecase.IdentifyAnimalFromPhotoUseCase
import com.animia.mvp.domain.usecase.LoadAnimalKnowledgeUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicLong

/**
 * État de l'écran de consultation. Ne fait qu'orchestrer : chaque règle métier
 * est dans un cas d'usage du domaine, injecté par le constructeur.
 */
class ChatViewModel(
    private val identifyAnimalFromPhoto: IdentifyAnimalFromPhotoUseCase<Bitmap>,
    private val loadAnimalKnowledge: LoadAnimalKnowledgeUseCase,
    private val findQuestionSubject: FindQuestionSubjectUseCase,
    private val askAssistant: AskAssistantUseCase,
    private val summarizeArticle: SummarizeArticleUseCase,
    private val consultationHistory: ConsultationHistory,
    private val soundRecognizer: AnimalSoundRecognizer,
    private val photoLoader: PhotoLoader,
    /** Null dans les tests qui ne s'en servent pas (spec US-34). */
    private val translateTitles: TranslateTitlesUseCase? = null
) : ViewModel() {

    private val idGenerator = AtomicLong(0)
    private var assistantContext: String = ""

    private var retryAction: (() -> Unit)? = null
    /** Résumés d'articles déjà rédigés pendant cette consultation (id → résumé). */
    private val articleSummaries = mutableMapOf<String, String>()
    /** Consultation en cours dans l'historique (US-13) : même id → même entrée, mise à jour. */
    private var consultationId: Long? = null
    private var consultationKind = ConsultationKind.SEARCH

    private val _state = MutableStateFlow(ChatUiState())
    val state: StateFlow<ChatUiState> = _state.asStateFlow()

    init {
        // Charge le modèle des cris en arrière-plan : la tuile « Cri » est grisée s'il ne marche pas (spec US-41).
        viewModelScope.launch(Dispatchers.Default) {
            val available = runCatching { soundRecognizer.isAvailable }.getOrDefault(false)
            if (!available) _state.update { it.copy(soundAvailable = false) }
        }
    }

    /** Toucher « Cri » quand il est indisponible : on explique, sans demander le micro. */
    fun explainSoundUnavailable() = fail(SOUND_UNAVAILABLE)

    // ---------- Question écrite ou dictée ----------

    fun sendUserText(text: String) {
        if (text.isBlank()) return
        if (!askAssistant.isAvailable) {
            _state.update { it.copy(error = "Clé Groq manquante. Voir INSTALLATION.md.") }
            return
        }
        val question = text.trim()
        if (!_state.value.hasConversation) consultationKind = ConsultationKind.SEARCH
        appendMessage(ChatRole.USER, question)
        viewModelScope.launch {
            if (_state.value.articles.isEmpty()) loadKnowledgeForQuestion(question)
            runChat()
        }
    }

    /** Fin de la dictée : le texte va dans le champ, l'utilisateur le corrige puis l'envoie. */
    fun onVoiceTranscript(text: String) = _state.update { it.copy(voiceDraft = text.trim(), partialVoice = "") }

    fun consumeVoiceDraft() = _state.update { it.copy(voiceDraft = null) }

    private suspend fun loadKnowledgeForQuestion(question: String) {
        _state.update { it.copy(status = Status.SEARCHING) }
        val subject = findQuestionSubject(question)
        _state.update {
            it.copy(
                currentAnimal = it.currentAnimal ?: subject.displayName,
                currentScientificName = it.currentScientificName ?: subject.scientificName
            )
        }
        loadKnowledge(scientificName = subject.scientificName, commonName = subject.searchName)
    }

    // ---------- Photo ----------

    fun onImagePicked(uri: Uri) {
        if (!_state.value.hasConversation) consultationKind = ConsultationKind.PHOTO
        val photoMessageId = appendMessage(ChatRole.USER, "", imageUri = uri.toString())
        identifyPhoto(uri, photoMessageId)
    }

    private fun identifyPhoto(uri: Uri, photoMessageId: Long) {
        viewModelScope.launch {
            _state.update { it.copy(status = Status.CLASSIFYING, error = null) }
            val photo = photoLoader.load(uri)
            if (photo == null) {
                fail("Impossible de lire l'image.")
                return@launch
            }
            try {
                val animal = identifyAnimalFromPhoto(photo)
                if (animal == null) {
                    appendMessage(ChatRole.ASSISTANT, NO_ANIMAL_ANSWER, isInfo = true)
                    _state.update { it.copy(status = Status.IDLE) }
                    return@launch
                }
                val intro = buildString {
                    append("J'ai pris en photo : ${animal.displayName}")
                    animal.scientificName?.let { append(" (*$it*)") }
                    append(". Peux-tu m'en parler ?")
                }
                val caption = "Identifié : ${animal.displayName}" + animal.scientificName?.let { " · $it" }.orEmpty()
                startConsultation(animal.displayName, animal.scientificName, animal.displayName, intro, photoMessageId, caption)
            } catch (t: Throwable) {
                fail(t, "Je n'ai pas pu identifier la photo.") { identifyPhoto(uri, photoMessageId) }
            }
        }
    }

    // ---------- Cri d'animal ----------

    /** Enregistre ~4 s au micro. La permission RECORD_AUDIO doit déjà être accordée. */
    fun recordAnimalSound() {
        if (_state.value.status == Status.RECORDING) return
        viewModelScope.launch {
            try {
                if (!soundRecognizer.isAvailable) {
                    _state.update { it.copy(soundAvailable = false) }
                    appendMessage(ChatRole.ASSISTANT, SOUND_UNAVAILABLE, isInfo = true)
                    return@launch
                }
                _state.update { it.copy(status = Status.RECORDING, error = null) }
                val heard = soundRecognizer.listenAndRecognize()
                if (heard == null) {
                    appendMessage(ChatRole.ASSISTANT, NO_SOUND_ANSWER, isInfo = true)
                    _state.update { it.copy(status = Status.IDLE) }
                    return@launch
                }
                if (!_state.value.hasConversation) consultationKind = ConsultationKind.PHOTO
                val intro = "J'ai entendu un cri qui ressemble à : ${heard.displayName}. Peux-tu m'en parler ?"
                startConsultation(heard.displayName, null, heard.searchName, intro, caption = "Cri reconnu : ${heard.displayName}")
            } catch (e: LinkageError) {
                // Bibliothèque native du modèle absente (ex. émulateur x86_64)
                appendMessage(ChatRole.ASSISTANT, SOUND_UNAVAILABLE, isInfo = true)
                _state.update { it.copy(status = Status.IDLE, soundAvailable = false) }
            } catch (t: Throwable) {
                fail(t, "Je n'ai pas pu écouter le cri.") { recordAnimalSound() }
            }
        }
    }

    // ---------- Réponse détaillée ----------

    /**
     * Bascule entre version courte et détaillée de la dernière réponse.
     * Premier clic : demande la version détaillée. Clics suivants : simple bascule.
     */
    fun toggleLastAnswerDetails() {
        val last = _state.value.messages.lastOrNull { it.role == ChatRole.ASSISTANT } ?: return
        if (last.expandedContent != null) {
            _state.update { state ->
                val expanded = state.expandedMessageIds
                state.copy(expandedMessageIds = if (last.id in expanded) expanded - last.id else expanded + last.id)
            }
            return
        }
        viewModelScope.launch {
            try {
                _state.update { it.copy(status = Status.THINKING, error = null) }
                val detailed = askAssistant.answerInDetail(
                    animal = _state.value.currentAnimal,
                    context = assistantContext,
                    history = history()
                )
                _state.update { state ->
                    if (detailed.isBlank()) return@update state.copy(status = Status.IDLE)
                    state.copy(
                        messages = state.messages.map {
                            if (it.id == last.id) it.copy(expandedContent = detailed) else it
                        },
                        expandedMessageIds = state.expandedMessageIds + last.id,
                        status = Status.IDLE
                    )
                }
            } catch (t: Throwable) {
                fail(t, "L'IA n'a pas pu détailler sa réponse.") { toggleLastAnswerDetails() }
            }
        }
    }

    // ---------- État de l'écran ----------

    fun setListening(listening: Boolean) {
        _state.update {
            val status = when {
                listening -> Status.LISTENING
                it.status == Status.LISTENING -> Status.IDLE
                else -> it.status
            }
            it.copy(status = status)
        }
    }

    fun updatePartialVoice(text: String) = _state.update { it.copy(partialVoice = text) }

    fun reportError(message: String) = fail(message)

    fun clearError() = _state.update { it.copy(error = null, canRetry = false) }

    /** Relance la dernière action échouée (bouton « Réessayer »). */
    fun retry() {
        _state.update { it.copy(inlineError = null) }
        val action = retryAction ?: return
        retryAction = null
        action()
    }

    // ---------- Détail d'un article ----------

    fun openArticle(article: ScientificArticle) {
        val cached = articleSummaries[article.id]
        _state.update { it.copy(openedArticle = ArticleDetailState(article, summary = cached)) }
        if (cached == null && !article.abstractText.isNullOrBlank()) summarize(article)
    }

    fun closeArticle() = _state.update { it.copy(openedArticle = null) }

    private fun summarize(article: ScientificArticle) {
        viewModelScope.launch {
            updateOpenedArticle(article.id) { it.copy(isSummarizing = true) }
            try {
                val summary = summarizeArticle(article)
                if (summary != null) articleSummaries[article.id] = summary
                updateOpenedArticle(article.id) { it.copy(summary = summary, isSummarizing = false) }
            } catch (t: Throwable) {
                updateOpenedArticle(article.id) { it.copy(isSummarizing = false) }
                fail(t, "Je n'ai pas pu résumer cet article.") { summarize(article) }
            }
        }
    }

    /** Ne modifie l'écran que s'il montre encore cet article (l'utilisateur a pu en changer). */
    private fun updateOpenedArticle(id: String, change: (ArticleDetailState) -> ArticleDetailState) =
        _state.update { state ->
            val opened = state.openedArticle?.takeIf { it.article.id == id } ?: return@update state
            state.copy(openedArticle = change(opened))
        }

    // ---------- Historique ----------

    /** Rouvre une consultation enregistrée, sans appel réseau (spec US-14). */
    fun restore(saved: SavedConsultation) {
        articleSummaries.clear()
        consultationId = saved.id
        consultationKind = saved.kind
        assistantContext = saved.articles.mapIndexed { i, a ->
            "[${i + 1}] ${a.title}\n${a.abstractText.orEmpty()}"
        }.joinToString("\n\n")
        val messages = saved.turns.map { turn ->
            val role = if (turn.speaker == Speaker.USER) ChatRole.USER else ChatRole.ASSISTANT
            ChatMessage(idGenerator.incrementAndGet(), role, turn.content, sentAt = saved.savedAt)
        }
        _state.value = ChatUiState(
            messages = messages,
            currentAnimal = saved.animal,
            currentScientificName = saved.scientificName,
            animalImageUrl = saved.imageUrl,
            articles = saved.articles
        )
        translateArticleTitles(saved.articles)
    }

    private fun saveToHistory() {
        val state = _state.value
        val id = consultationId ?: System.currentTimeMillis().also { consultationId = it }
        val saved = SavedConsultation(
            id = id,
            kind = consultationKind,
            savedAt = System.currentTimeMillis(),
            animal = state.currentAnimal,
            scientificName = state.currentScientificName,
            imageUrl = state.animalImageUrl,
            turns = history(),
            articles = state.articles
        )
        viewModelScope.launch {
            // L'historique est un confort : un échec d'écriture ne doit pas gêner la consultation.
            runCatching { consultationHistory.save(saved) }
        }
    }

    fun resetConversation() {
        consultationId = null
        articleSummaries.clear()
        assistantContext = ""
        _state.value = ChatUiState()
    }

    // ---------- Interne ----------

    /** Étapes communes une fois l'animal reconnu : infos, message d'intro, réponse IA. */
    private suspend fun startConsultation(
        displayName: String,
        scientificName: String?,
        searchName: String,
        intro: String,
        photoMessageId: Long? = null,
        caption: String? = null
    ) {
        _state.update {
            it.copy(currentAnimal = displayName, currentScientificName = scientificName, status = Status.SEARCHING)
        }
        loadKnowledge(scientificName = scientificName, commonName = searchName)
        if (photoMessageId != null) {
            // La photo est déjà dans le fil : on lui donne sa légende.
            _state.update { state ->
                state.copy(
                    messages = state.messages.map {
                        if (it.id == photoMessageId) it.copy(content = intro, caption = caption) else it
                    }
                )
            }
        } else {
            appendMessage(ChatRole.USER, intro, caption = caption)
        }
        runChat()
    }

    private suspend fun loadKnowledge(scientificName: String?, commonName: String?) {
        val knowledge = loadAnimalKnowledge(scientificName, commonName)
        assistantContext = knowledge.contextText
        _state.update {
            it.copy(articles = knowledge.articles, animalImageUrl = it.animalImageUrl ?: knowledge.imageUrl)
        }
        translateArticleTitles(knowledge.articles)
    }

    /** En parallèle de la réponse : ne la retarde pas ; les titres traduits arrivent ensuite. */
    private fun translateArticleTitles(articles: List<ScientificArticle>) {
        val translate = translateTitles ?: return
        if (articles.isEmpty()) return
        viewModelScope.launch {
            val titles = translate(articles)
            _state.update { if (it.articles == articles) it.copy(articleTitles = titles) else it }
        }
    }

    private fun runChat() {
        viewModelScope.launch {
            try {
                _state.update { it.copy(status = Status.THINKING, error = null) }
                val answer = askAssistant.answer(
                    animal = _state.value.currentAnimal,
                    context = assistantContext,
                    history = history()
                )
                if (answer.isNotBlank()) appendMessage(ChatRole.ASSISTANT, answer)
                _state.update { it.copy(status = Status.IDLE) }
                if (answer.isNotBlank()) saveToHistory()
            } catch (t: Throwable) {
                fail(t, "L'IA n'a pas pu répondre.") { runChat() }
            }
        }
    }

    private fun appendMessage(
        role: ChatRole,
        content: String,
        imageUri: String? = null,
        isInfo: Boolean = false,
        caption: String? = null
    ): Long {
        val message = ChatMessage(
            idGenerator.incrementAndGet(), role, content, imageUri = imageUri, isInfo = isInfo, caption = caption
        )
        // Un nouveau message de l'utilisateur efface l'erreur affichée dans le fil.
        _state.update {
            it.copy(messages = it.messages + message, inlineError = if (role == ChatRole.USER) null else it.inlineError)
        }
        return message.id
    }

    /** Historique envoyé à l'IA, sans les photos pas encore légendées. */
    private fun history() =
        _state.value.messages.filter { it.content.isNotBlank() && !it.isInfo }.map { it.toTurn() }

    private fun fail(message: String) {
        retryAction = null
        _state.update { it.copy(status = Status.IDLE, error = message, canRetry = false) }
    }

    /** Erreur technique : message compréhensible, et « Réessayer » si ça a une chance de marcher. */
    private fun fail(error: Throwable, fallback: String, retry: () -> Unit) {
        val retryable = isRetryable(error)
        retryAction = if (retryable) retry else null
        val message = userMessageFor(error, fallback)
        _state.update { it.copy(status = Status.IDLE, error = message, canRetry = retryable, inlineError = message, inlineCanRetry = retryable) }
    }

    companion object {
        const val NO_SOUND_ANSWER = "Je n'ai pas reconnu de cri d'animal. Approche-toi du son et réessaie."
        const val SOUND_UNAVAILABLE =
            "La reconnaissance des cris ne marche pas sur ce téléphone. Prends plutôt l'animal en photo."
        const val NO_ANIMAL_ANSWER =
            "Je ne reconnais pas d'animal sur cette photo. Essaie avec une photo plus nette, l'animal bien au centre."

        /** Factory : construit le ViewModel à partir du conteneur de l'application. */
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AnimIAApplication
                with(app.container) {
                    ChatViewModel(
                        identifyAnimalFromPhoto = identifyAnimalFromPhoto,
                        loadAnimalKnowledge = loadAnimalKnowledge,
                        findQuestionSubject = findQuestionSubject,
                        askAssistant = askAssistant,
                        summarizeArticle = summarizeArticle,
                        consultationHistory = consultationHistory,
                        soundRecognizer = soundRecognizer,
                        photoLoader = photoLoader,
                        translateTitles = translateTitles
                    )
                }
            }
        }
    }
}
