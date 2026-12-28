package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.RecognizedAnimal
import com.animia.mvp.domain.port.AnimalImageRecognizer
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Règle d'identification par photo (spec US-31), sans téléphone : la « photo » est une String. */
class IdentifyAnimalFromPhotoUseCaseTest {

    private val photo = "photo-de-test"
    private val fox = RecognizedAnimal("Renard roux", "Vulpes vulpes", confidence = 80)
    private val unsureFox = fox.copy(confidence = 10)
    private val wolf = RecognizedAnimal("Loup gris", "Canis lupus", confidence = 60)

    /** Faux reconnaisseur : renvoie [result] ou lève [error], et compte ses appels. */
    private class FakeRecognizer(
        private val result: RecognizedAnimal? = null,
        private val error: Exception? = null
    ) : AnimalImageRecognizer<String> {
        var calls = 0
            private set

        override suspend fun recognize(photo: String): RecognizedAnimal? {
            calls++
            error?.let { throw it }
            return result
        }
    }

    private fun useCase(online: FakeRecognizer, local: FakeRecognizer) =
        IdentifyAnimalFromPhotoUseCase(primary = online, fallback = local)

    @Test
    fun `IA en ligne sure d'elle - garde sa reponse sans appeler le modele local`() = runTest {
        val local = FakeRecognizer(wolf)

        val result = useCase(FakeRecognizer(fox), local)(photo)

        assertEquals(fox, result)
        assertEquals(0, local.calls)
    }

    @Test
    fun `IA en ligne peu sure - le modele local prend le relais`() = runTest {
        val result = useCase(FakeRecognizer(unsureFox), FakeRecognizer(wolf))(photo)

        assertEquals(wolf, result)
    }

    @Test
    fun `pas de reseau - le modele local prend le relais`() = runTest {
        val offline = FakeRecognizer(error = java.io.IOException("pas de réseau"))

        val result = useCase(offline, FakeRecognizer(wolf))(photo)

        assertEquals(wolf, result)
    }

    @Test
    fun `seule une reponse peu sure existe - on la garde faute de mieux`() = runTest {
        val result = useCase(FakeRecognizer(unsureFox), FakeRecognizer(null))(photo)

        assertEquals(unsureFox, result)
    }

    @Test
    fun `rien n'est reconnu - resultat vide`() = runTest {
        val nothing = RecognizedAnimal(commonName = null, scientificName = null, confidence = 90)
        val broken = FakeRecognizer(error = IllegalStateException("modèle absent"))

        val result = useCase(FakeRecognizer(nothing), broken)(photo)

        assertNull(result)
    }

    @Test
    fun `confiance pile au seuil - reponse en ligne gardee`() = runTest {
        val atThreshold = fox.copy(confidence = IdentifyAnimalFromPhotoUseCase.DEFAULT_MIN_CONFIDENCE)
        val local = FakeRecognizer(wolf)

        val result = useCase(FakeRecognizer(atThreshold), local)(photo)

        assertEquals(atThreshold, result)
        assertEquals(0, local.calls)
    }
}
