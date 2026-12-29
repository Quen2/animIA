package com.animia.mvp.data.remote.groq

import android.graphics.Bitmap
import com.animia.mvp.data.ml.ImageLoader
import com.animia.mvp.domain.model.RecognizedAnimal
import com.animia.mvp.domain.port.AnimalImageRecognizer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Adaptateur : reconnaît l'animal avec le modèle de vision Groq (Llama 4 Scout).
 * Fiable même en basse résolution, toutes espèces. Renvoie null sans clé API.
 */
class GroqVisionRecognizer(
    private val api: GroqApi,
    private val apiKey: String
) : AnimalImageRecognizer<Bitmap> {

    override suspend fun recognize(photo: Bitmap): RecognizedAnimal? {
        if (apiKey.isBlank()) return null
        val base64 = withContext(Dispatchers.Default) { ImageLoader.toBase64Jpeg(photo) }
        val answer = LabeledAnswer(ask(base64))

        val animal = RecognizedAnimal(
            commonName = answer.text("COMMON"),
            scientificName = answer.text("SCIENTIFIC"),
            confidence = answer.int("CONFIDENCE") ?: 0
        )
        return animal.takeIf { it.isIdentified }
    }

    private suspend fun ask(base64Jpeg: String): String {
        val request = GroqVisionRequest(
            model = GroqModels.VISION,
            messages = listOf(
                GroqVisionMessage(
                    role = "user",
                    content = listOf(
                        GroqContentPart(type = "text", text = PROMPT),
                        GroqContentPart(
                            type = "image_url",
                            imageUrl = GroqImageUrl("data:image/jpeg;base64,$base64Jpeg")
                        )
                    )
                )
            )
        )
        return api.chatCompletionsVision(GroqAssistantGateway.bearer(apiKey), request)
            .choices.firstOrNull()?.message?.content?.trim().orEmpty()
    }

    private companion object {

        val PROMPT = """
            Tu es un zoologiste expert en identification d'animaux à partir de photos.
            Identifie l'animal principal sur l'image, même si la photo est floue ou mal cadrée.
            S'il n'y a pas d'animal réel clairement reconnaissable (objet, paysage, bâtiment, dessin
            ou image pixelisée sans animal), réponds N/A et CONFIDENCE: 0. Ne devine jamais un animal
            d'après des couleurs ou des formes.
            Réponds STRICTEMENT dans ce format, sans aucun autre texte :
            COMMON: <nom commun en français, ou N/A si aucun animal visible>
            SCIENTIFIC: <nom scientifique latin "Genus species", ou N/A si incertain>
            CONFIDENCE: <entier de 0 à 100 indiquant ta certitude>
        """.trimIndent()
    }
}
