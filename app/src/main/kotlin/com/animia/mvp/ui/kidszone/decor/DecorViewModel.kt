package com.animia.mvp.ui.kidszone.decor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.animia.mvp.AnimIAApplication
import com.animia.mvp.domain.model.Habitat
import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.model.KidsScene
import com.animia.mvp.domain.model.KidsScenes
import com.animia.mvp.domain.port.EncyclopediaRepository
import com.animia.mvp.domain.port.Speaker
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DecorState(
    val sceneIndex: Int = 0,
    /** Photo de chaque animal, par nom ; absente tant qu'elle n'est pas trouvée. */
    val photos: Map<String, String> = emptyMap(),
    /** Nom affiché dans la bulle après un toucher (« Le renard roux »). */
    val bubble: String? = null,
    /** Change à chaque toucher, pour relancer le rebond même sur le même animal. */
    val tapCount: Int = 0,
    val tapped: String? = null
) {
    val scene: KidsScene get() = KidsScenes.ALL[sceneIndex]
}

/** Décors de l'accueil Kids Zone : décor courant, photos, toucher d'un animal (spec US-20, US-21). */
class DecorViewModel(
    private val encyclopedia: EncyclopediaRepository,
    private val speaker: Speaker
) : ViewModel() {

    private val _state = MutableStateFlow(DecorState())
    val state: StateFlow<DecorState> = _state.asStateFlow()

    init {
        // Une seule recherche par animal, gardée en mémoire tant que la Kids Zone est ouverte.
        KidsScenes.ALL.flatMap { it.animals }.forEach { placed -> loadPhoto(placed.animal) }
    }

    private fun loadPhoto(animal: KidsAnimal) = viewModelScope.launch {
        val url = runCatching { encyclopedia.findImage(animal.scientificName, animal.name) }.getOrNull()
        if (!url.isNullOrBlank()) _state.update { it.copy(photos = it.photos + (animal.name to url)) }
    }

    /** Décor du jeu sélectionné (spec US-35). */
    fun show(habitat: Habitat) = _state.update {
        val index = KidsScenes.indexOf(habitat)
        if (index == it.sceneIndex) it else it.copy(sceneIndex = index, bubble = null, tapped = null)
    }

    fun nextScene() = _state.update { it.copy(sceneIndex = KidsScenes.next(it.sceneIndex), bubble = null, tapped = null) }

    fun previousScene() = _state.update { it.copy(sceneIndex = KidsScenes.previous(it.sceneIndex), bubble = null, tapped = null) }

    fun tap(animal: KidsAnimal) {
        val label = KidsScenes.withArticle(animal.name)
        _state.update { it.copy(bubble = label, tapped = animal.name, tapCount = it.tapCount + 1) }
        speaker.say(label)
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AnimIAApplication
                DecorViewModel(app.container.encyclopedia, app.container.speaker)
            }
        }
    }
}
