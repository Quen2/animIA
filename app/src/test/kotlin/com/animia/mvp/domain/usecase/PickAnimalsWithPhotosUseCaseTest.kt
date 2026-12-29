package com.animia.mvp.domain.usecase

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

    @Test
    fun `animaux sans photo remplaces par d'autres`() = runTest {
        val noPhoto = setOf("lion", "girafe", "zèbre")
        val picked = PickAnimalsWithPhotosUseCase(FakeEncyclopedia { name -> if (name in noPhoto) null else "url/$name" })(
            KidsAnimals.ALL, 6, Random(1)
        )
        assertEquals(6, picked.size)
        assertTrue(picked.none { it.animal.name in noPhoto })
        assertEquals(6, picked.map { it.animal }.toSet().size)
    }

    @Test
    fun `pas de reseau - liste vide, sans exception`() = runTest {
        val picked = PickAnimalsWithPhotosUseCase(FakeEncyclopedia { throw IOException() })(KidsAnimals.ALL, 5, Random(1))
        assertTrue(picked.isEmpty())
    }
}
