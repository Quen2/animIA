package com.animia.mvp.ui.kidszone.seek

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.animia.mvp.AnimIAApplication
import com.animia.mvp.domain.model.Habitat
import com.animia.mvp.domain.model.KidsAnimals
import com.animia.mvp.domain.model.KidsScenes
import com.animia.mvp.domain.port.EncyclopediaRepository
import com.animia.mvp.domain.port.Speaker
import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.usecase.SeekFeedback
import com.animia.mvp.domain.usecase.SeekGame
import kotlin.random.Random
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SeekState(
    val habitat: Habitat,
    val game: SeekGame,
    val photos: Map<String, String> = emptyMap(),
    /** Change à chaque toucher, pour relancer l'animation même sur le même animal. */
    val tapCount: Int = 0,
    val lastTapped: String? = null
)

/** « Cherche et trouve » : décor au hasard, consigne prononcée, photos en arrière-plan (spec US-18c). */
class SeekViewModel(
    private val encyclopedia: EncyclopediaRepository,
    private val speaker: Speaker,
    private val random: Random = Random.Default
) : ViewModel() {

    private val _state = MutableStateFlow(newState())
    val state: StateFlow<SeekState> = _state.asStateFlow()

    init {
        loadPhotos()
        announce()
    }

    private fun newState(): SeekState {
        val habitat = Habitat.entries.random(random)
        return SeekState(habitat, SeekGame.start(KidsAnimals.ALL.filter { it.habitat == habitat }, random))
    }

    fun newGame() {
        _state.value = newState()
        loadPhotos()
        announce()
    }

    fun tap(animal: KidsAnimal) {
        val game = _state.value.game.tap(animal)
        _state.update { it.copy(game = game, tapCount = it.tapCount + 1, lastTapped = animal.name) }
        when (game.feedback) {
            SeekFeedback.Found -> speaker.say(if (game.isOver) "Bravo !" else "Bravo ! ${game.instruction}")
            is SeekFeedback.Wrong -> speaker.say("Non, c'est ${KidsScenes.withArticle(animal.name).lowercaseArticle()}")
            null -> Unit
        }
    }

    private fun announce() {
        _state.value.game.instruction?.let(speaker::say)
    }

    private fun loadPhotos() {
        val habitat = _state.value.habitat
        _state.value.game.animals.forEach { animal ->
            viewModelScope.launch {
                val url = runCatching { encyclopedia.findImage(animal.scientificName, animal.name) }.getOrNull()
                if (!url.isNullOrBlank()) _state.update {
                    if (it.habitat == habitat) it.copy(photos = it.photos + (animal.name to url)) else it
                }
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AnimIAApplication
                SeekViewModel(app.container.encyclopedia, app.container.speaker)
            }
        }
    }
}

/** « Le zèbre » → « le zèbre », pour le milieu d'une phrase. */
internal fun String.lowercaseArticle(): String = replaceFirstChar { it.lowercase() }
