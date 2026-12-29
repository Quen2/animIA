package com.animia.mvp.di

import android.content.Context
import com.animia.mvp.BuildConfig
import com.animia.mvp.data.audio.YamnetSoundRecognizer
import com.animia.mvp.data.ml.AndroidPhotoLoader
import com.animia.mvp.data.ml.PhotoLoader
import com.animia.mvp.data.ml.TfliteImageRecognizer
import com.animia.mvp.data.remote.RetrofitFactory
import com.animia.mvp.data.remote.groq.GroqApi
import com.animia.mvp.data.remote.groq.GroqAssistantGateway
import com.animia.mvp.data.remote.groq.GroqVisionRecognizer
import com.animia.mvp.data.remote.groq.LlmAnimalNameExtractor
import com.animia.mvp.data.remote.pubmed.PubMedApi
import com.animia.mvp.data.remote.pubmed.PubMedArticleRepository
import com.animia.mvp.data.remote.wikipedia.WikipediaApi
import com.animia.mvp.data.remote.wikipedia.WikipediaEncyclopediaRepository
import com.animia.mvp.domain.port.AnimalSoundRecognizer
import com.animia.mvp.domain.port.AssistantGateway
import com.animia.mvp.data.local.JsonFileConsultationHistory
import com.animia.mvp.data.local.SharedPrefsOnboardingStore
import com.animia.mvp.domain.port.OnboardingStore
import com.animia.mvp.domain.port.ConsultationHistory
import com.animia.mvp.domain.port.EncyclopediaRepository
import com.animia.mvp.domain.port.Speaker
import com.animia.mvp.data.device.AndroidTextToSpeechSpeaker
import com.animia.mvp.domain.usecase.AskAssistantUseCase
import com.animia.mvp.domain.usecase.GetFunFactUseCase
import com.animia.mvp.domain.usecase.PickAnimalsWithPhotosUseCase
import com.animia.mvp.data.device.AndroidNetworkStatus
import java.io.File
import com.animia.mvp.domain.usecase.SummarizeArticleUseCase
import com.animia.mvp.domain.usecase.TranslateTitlesUseCase
import com.animia.mvp.domain.usecase.FindQuestionSubjectUseCase
import com.animia.mvp.domain.usecase.IdentifyAnimalFromPhotoUseCase
import com.animia.mvp.domain.usecase.LoadAnimalKnowledgeUseCase

/**
 * Point d'assemblage unique de l'app (injection de dépendances manuelle).
 * C'est le seul endroit qui connaît les classes concrètes : tout le reste dépend
 * des ports du domaine (DIP). Une seule instance, portée par [com.animia.mvp.AnimIAApplication].
 */
class AppContainer(context: Context) {

    private val appContext = context.applicationContext
    private val groqApiKey = BuildConfig.GROQ_API_KEY

    // --- Adaptateurs (data) ---

    private val groqApi: GroqApi by lazy {
        RetrofitFactory.create(GroqAssistantGateway.BASE_URL, connectTimeoutSec = 20, readTimeoutSec = 60)
    }

    private val assistant: AssistantGateway by lazy { GroqAssistantGateway(groqApi, groqApiKey) }

    private val pubMedApi: PubMedApi by lazy {
        RetrofitFactory.create(
            PubMedArticleRepository.BASE_URL,
            connectTimeoutSec = 15,
            readTimeoutSec = 30,
            acceptsPlainText = true
        )
    }

    private val wikipediaEditions by lazy {
        listOf(
            "fr" to wikipediaApi(WikipediaEncyclopediaRepository.FRENCH_URL),
            "en" to wikipediaApi(WikipediaEncyclopediaRepository.ENGLISH_URL)
        )
    }

    private fun wikipediaApi(baseUrl: String): WikipediaApi =
        RetrofitFactory.create(
            baseUrl,
            connectTimeoutSec = 10,
            readTimeoutSec = 15,
            userAgent = RetrofitFactory.APP_USER_AGENT
        )

    val photoLoader: PhotoLoader by lazy { AndroidPhotoLoader(appContext) }

    val soundRecognizer: AnimalSoundRecognizer by lazy { YamnetSoundRecognizer(appContext) }

    // --- Cas d'usage (domain) ---

    val identifyAnimalFromPhoto by lazy {
        IdentifyAnimalFromPhotoUseCase(
            primary = GroqVisionRecognizer(groqApi, groqApiKey),
            fallback = TfliteImageRecognizer(appContext)
        )
    }

    /** Wikipédia : fiches et photos (consultation, jeux de la Kids Zone). */
    val encyclopedia: EncyclopediaRepository by lazy { WikipediaEncyclopediaRepository(wikipediaEditions) }

    val loadAnimalKnowledge by lazy {
        LoadAnimalKnowledgeUseCase(articles = PubMedArticleRepository(pubMedApi), encyclopedia = encyclopedia)
    }

    val findQuestionSubject by lazy { FindQuestionSubjectUseCase(LlmAnimalNameExtractor(assistant)) }

    val askAssistant by lazy { AskAssistantUseCase(assistant) }
    val summarizeArticle by lazy { SummarizeArticleUseCase(assistant) }
    val translateTitles by lazy { TranslateTitlesUseCase(assistant) }
    val getFunFact by lazy { GetFunFactUseCase(assistant) }
    val pickAnimalsWithPhotos by lazy { PickAnimalsWithPhotosUseCase(encyclopedia, AndroidNetworkStatus(appContext)) }
    val speaker: Speaker by lazy { AndroidTextToSpeechSpeaker(appContext) }

    /** « Tutoriel vu » (US-03). */
    val onboardingStore: OnboardingStore by lazy { SharedPrefsOnboardingStore(appContext) }

    /** Historique des consultations (US-13), dans le stockage privé de l'appli. */
    val consultationHistory: ConsultationHistory by lazy {
        JsonFileConsultationHistory(File(appContext.filesDir, "history.json"))
    }
}
