package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.FunFact
import com.animia.mvp.domain.model.FunFacts
import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.model.KidsAnimals
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.AssistantGateway
import java.text.Normalizer
import kotlin.coroutines.cancellation.CancellationException
import kotlin.random.Random

/**
 * Anecdote pour enfants rédigée par l'IA, avec garde-fous (spec US-19).
 * Tout ce qui n'est pas sûr (erreur, vide, trop long, mot interdit) donne une anecdote de secours.
 */
class GetFunFactUseCase(
    private val assistant: AssistantGateway,
    private val bank: List<KidsAnimal> = KidsAnimals.ALL,
    private val random: Random = Random.Default
) {

    suspend operator fun invoke(): FunFact {
        val animal = bank.random(random)
        val text = try {
            assistant.complete(
                listOf(
                    ConversationTurn(Speaker.SYSTEM, AssistantPrompts.FUN_FACT),
                    ConversationTurn(Speaker.USER, "Animal : ${animal.name}")
                )
            ).trim().removeSurrounding("\"")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            "" // pas de réseau, service indisponible… : anecdote de secours
        }
        return if (isSafeForKids(text)) FunFact(animal.name, text) else FunFacts.FALLBACK.random(random)
    }

    companion object {
        const val MAX_CHARS = 220
        private const val MIN_CHARS = 15

        /** Mots refusés (sans accents) : mieux vaut une anecdote de secours qu'un texte qui fait peur. */
        private val FORBIDDEN = listOf(
            "mort", "mourir", "meurt", "tuer", "tue ", "sang", "cadavre", "poison", "venin",
            "danger", "peur", "attaque", "devore", "chasse", "proie", "blessure", "accouplement"
        )

        /**
         * Texte cassé renvoyé par le modèle (spec US-45) : retour à la ligne, parenthèses, Markdown,
         * notes en anglais (« (Need correct) »), phrase inachevée.
         */
        private val BROKEN = Regex("""[\n()\[\]{}*#_]|\b(need|correct|note|the|fact)\b""", RegexOption.IGNORE_CASE)

        fun isSafeForKids(text: String): Boolean {
            if (text.length < MIN_CHARS || text.length > MAX_CHARS) return false
            if (BROKEN.containsMatchIn(text) || text.last() !in ".!?") return false
            val plain = Normalizer.normalize(text.lowercase(), Normalizer.Form.NFD).replace(Regex("\\p{M}"), "")
            return FORBIDDEN.none { it in plain }
        }
    }
}
