package com.animia.mvp.ui.consultation

import android.graphics.Bitmap
import android.net.Uri
import com.animia.mvp.data.ml.PhotoLoader
import com.animia.mvp.domain.model.AnimalNames
import com.animia.mvp.domain.model.ArticleSearchResult
import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.EncyclopediaEntry
import com.animia.mvp.domain.model.HeardAnimal
import com.animia.mvp.domain.model.SavedConsultation
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.domain.port.AnimalImageRecognizer
import com.animia.mvp.domain.port.AnimalNameExtractor
import com.animia.mvp.domain.port.AnimalSoundRecognizer
import com.animia.mvp.domain.port.ArticleRepository
import com.animia.mvp.domain.port.AssistantGateway
import com.animia.mvp.domain.port.ConsultationHistory
import com.animia.mvp.domain.port.EncyclopediaRepository
import com.animia.mvp.domain.usecase.AskAssistantUseCase
import com.animia.mvp.domain.usecase.FindQuestionSubjectUseCase
import com.animia.mvp.domain.usecase.IdentifyAnimalFromPhotoUseCase
import com.animia.mvp.domain.usecase.LoadAnimalKnowledgeUseCase
import com.animia.mvp.domain.usecase.SummarizeArticleUseCase
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response

/** Spec US-25-30 « ViewModel du chat testé » (et US-10 : erreurs, Réessayer ; US-13 : historique). */
@OptIn(ExperimentalCoroutinesApi::class)
class ChatViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(dispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    /** IA scriptée : chaque appel prend la réponse (ou l'erreur) suivante. */
    private class ScriptedAssistant(vararg replies: () -> String) : AssistantGateway {
        private val queue = ArrayDeque(replies.toList())
        override val isConfigured = true
        override suspend fun complete(turns: List<ConversationTurn>): String = queue.removeFirst()()
    }

    private class MemoryHistory : ConsultationHistory {
        val saved = mutableListOf<SavedConsultation>()
        override fun observe() = MutableStateFlow(saved.toList())
        override suspend fun save(consultation: SavedConsultation) { saved.removeAll { it.id == consultation.id }; saved += consultation }
        override suspend fun delete(id: Long) = Unit
        override suspend fun clear() = Unit
    }

    private val article = ScientificArticle("1", "Fox diet", "A", "J", "2020", "https://pubmed/1")
    private val history = MemoryHistory()

    private fun viewModel(assistant: AssistantGateway): ChatViewModel {
        val noPhoto = object : AnimalImageRecognizer<Bitmap> { override suspend fun recognize(photo: Bitmap) = null }
        val extractor = object : AnimalNameExtractor {
            override suspend fun extract(question: String) = AnimalNames("red fox", "Vulpes vulpes", frenchName = "renard roux")
        }
        val articles = object : ArticleRepository {
            override suspend fun search(scientificName: String?, commonName: String?) = ArticleSearchResult(listOf(article), "abstracts")
        }
        val encyclopedia = object : EncyclopediaRepository {
            override suspend fun findEntry(scientificName: String?, commonName: String?): EncyclopediaEntry? = null
            override suspend fun findImage(scientificName: String?, commonName: String?) = "https://img/fox.jpg"
        }
        val noSound = object : AnimalSoundRecognizer {
            override val isAvailable = false
            override suspend fun listenAndRecognize(): HeardAnimal? = null
        }
        val noLoader = object : PhotoLoader { override suspend fun load(uri: Uri): Bitmap? = null }
        return ChatViewModel(
            identifyAnimalFromPhoto = IdentifyAnimalFromPhotoUseCase(noPhoto, noPhoto),
            loadAnimalKnowledge = LoadAnimalKnowledgeUseCase(articles, encyclopedia),
            findQuestionSubject = FindQuestionSubjectUseCase(extractor),
            askAssistant = AskAssistantUseCase(assistant),
            summarizeArticle = SummarizeArticleUseCase(assistant),
            consultationHistory = history,
            soundRecognizer = noSound,
            photoLoader = noLoader
        )
    }

    private fun http(code: Int) = HttpException(Response.error<Any>(code, "".toResponseBody()))

    @Test
    fun `question - reponse, articles, nom francais et sauvegarde`() = runTest(dispatcher) {
        // 1er appel : la réponse (l'extracteur de noms est un faux à part).
        val vm = viewModel(ScriptedAssistant({ "Le renard roux mange des rongeurs." }))
        vm.sendUserText("Que mange le renard roux ?")
        advanceUntilIdle()

        val state = vm.state.value
        assertEquals(listOf("Que mange le renard roux ?", "Le renard roux mange des rongeurs."), state.messages.map { it.content })
        assertEquals("renard roux", state.currentAnimal)
        assertEquals(listOf(article), state.articles)
        assertEquals("https://img/fox.jpg", state.animalImageUrl)
        assertNull(state.error)
        assertEquals("renard roux", history.saved.single().animal)
    }

    @Test
    fun `cle refusee 401 - message sans Reessayer, rien de sauvegarde`() = runTest(dispatcher) {
        val vm = viewModel(ScriptedAssistant({ throw http(401) }))
        vm.sendUserText("Que mange le renard ?")
        advanceUntilIdle()

        assertEquals("Le service d'IA est indisponible pour le moment.", vm.state.value.error)
        assertFalse(vm.state.value.canRetry)
        assertTrue(history.saved.isEmpty())
    }

    @Test
    fun `coupure reseau - Reessayer donne la reponse une seule fois`() = runTest(dispatcher) {
        val vm = viewModel(ScriptedAssistant({ throw IOException("réseau") }, { "Des rongeurs." }))
        vm.sendUserText("Que mange le renard ?")
        advanceUntilIdle()
        assertTrue(vm.state.value.canRetry)

        vm.clearError()
        vm.retry()
        advanceUntilIdle()

        val contents = vm.state.value.messages.map { it.content }
        assertEquals(listOf("Que mange le renard ?", "Des rongeurs."), contents)
        assertNull(vm.state.value.error)
    }
}
