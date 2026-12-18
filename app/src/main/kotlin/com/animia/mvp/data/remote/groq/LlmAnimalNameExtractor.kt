package com.animia.mvp.data.remote.groq

import com.animia.mvp.domain.model.AnimalNames
import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.AnimalNameExtractor
import com.animia.mvp.domain.port.AssistantGateway

/**
 * Adaptateur : demande à l'assistant IA le nom de l'animal d'une question en français
 * (nom commun anglais + nom latin), pour fiabiliser la recherche d'articles.
 */
class LlmAnimalNameExtractor(private val assistant: AssistantGateway) : AnimalNameExtractor {

    override suspend fun extract(question: String): AnimalNames {
        val reply = assistant.complete(
            listOf(
                ConversationTurn(Speaker.SYSTEM, PROMPT),
                ConversationTurn(Speaker.USER, question)
            )
        )
        val answer = LabeledAnswer(reply)
        return AnimalNames(
            commonName = answer.text("COMMON"),
            scientificName = answer.text("SCIENTIFIC")
        )
    }

    private companion object {
        val PROMPT = """
            Tu es un extracteur d'entités. À partir d'une question en français,
            identifie l'animal principal mentionné.
            Réponds STRICTEMENT au format suivant, rien d'autre :
            COMMON: <english common name, 1-3 mots, minuscule>
            SCIENTIFIC: <Latin binomial Genus species, ou N/A si inconnu>

            Exemples :
            Question : "Parle-moi du tigre du Bengale"
            COMMON: bengal tiger
            SCIENTIFIC: Panthera tigris tigris

            Question : "Qu'est-ce qu'un axolotl ?"
            COMMON: axolotl
            SCIENTIFIC: Ambystoma mexicanum

            Question : "Donne-moi des infos sur les pandas"
            COMMON: giant panda
            SCIENTIFIC: Ailuropoda melanoleuca

            Si aucun animal n'est identifiable :
            COMMON: N/A
            SCIENTIFIC: N/A
        """.trimIndent()
    }
}
