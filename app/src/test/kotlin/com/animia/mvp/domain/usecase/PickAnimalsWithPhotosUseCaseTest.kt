package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.port.NetworkStatus
import com.animia.mvp.domain.model.EncyclopediaEntry
import com.animia.mvp.domain.model.KidsAnimals
import com.animia.mvp.domain.port.EncyclopediaRepository
import java.io.IOException
import kotlin.random.Random
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-18a / US-18b « Photos et réseau ». */
class PickAnimalsWithPhotosUseCaseTest {

    private class FakeEncyclopedia(private val photo: (String?) -> String?) : EncyclopediaRepository {
        override suspend fun findEntry(scientificName: String?, commonName: String?): EncyclopediaEntry? = null
        override suspend fun findImage(scientificName: String?, commonName: String?): String? = photo(commonName)
    }

    /** Banque sans photos choisies : on teste le secours Wikipédia. */
    private val bankWithoutChosen = KidsAnimals.ALL.map { it.copy(photoUrl = null) }

    @Test
    fun `photo choisie utilisee sans appeler Wikipedia`() = runTest {
        val picked = PickAnimalsWithPhotosUseCase(FakeEncyclopedia { error("pas d'appel attendu") })(KidsAnimals.ALL, 6, Random(1))
        assertEquals(6, picked.size)
        assertTrue(picked.all { it.imageUrl == it.animal.photoUrl })
    }

    @Test
    fun `hors ligne - liste vide pour afficher le message`() = runTest {
        val picked = PickAnimalsWithPhotosUseCase(FakeEncyclopedia { "url" }, NetworkStatus { false })(KidsAnimals.ALL, 6, Random(1))
        assertTrue(picked.isEmpty())
    }

    @Test
    fun `animaux sans photo remplaces par d'autres`() = runTest {
        val noPhoto = setOf("lion", "girafe", "zèbre")
        val picked = PickAnimalsWithPhotosUseCase(FakeEncyclopedia { name -> if (name in noPhoto) null else "url/$name" })(
            bankWithoutChosen, 6, Random(1)
        )
        assertEquals(6, picked.size)
        assertTrue(picked.none { it.animal.name in noPhoto })
        assertEquals(6, picked.map { it.animal }.toSet().size)
    }

    @Test
    fun `pas de reseau - liste vide, sans exception`() = runTest {
        val picked = PickAnimalsWithPhotosUseCase(FakeEncyclopedia { throw IOException() })(bankWithoutChosen, 5, Random(1))
        assertTrue(picked.isEmpty())
    }
}
