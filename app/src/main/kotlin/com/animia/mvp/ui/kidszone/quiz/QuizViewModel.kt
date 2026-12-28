package com.animia.mvp.ui.kidszone.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.animia.mvp.AnimIAApplication
import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.model.KidsAnimals
import com.animia.mvp.domain.port.EncyclopediaRepository
import com.animia.mvp.domain.usecase.QuizGame
import kotlin.random.Random
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface QuizUiState {
    data object Loading : QuizUiState
    data object NoPhotos : QuizUiState
    data class Playing(val game: QuizGame) : QuizUiState
}

/** Quiz « Reconnais l'animal » : prépare les photos puis suit la partie (spec US-18a). */
class QuizViewModel(
    private val encyclopedia: EncyclopediaRepository,
    private val bank: List<KidsAnimal> = KidsAnimals.ALL,
    private val random: Random = Random.Default
) : ViewModel() {

    private val _state = MutableStateFlow<QuizUiState>(QuizUiState.Loading)
    val state: StateFlow<QuizUiState> = _state.asStateFlow()

    init {
        newGame()
    }

    fun newGame() {
        _state.value = QuizUiState.Loading
        viewModelScope.launch {
            // On cherche les photos de 10 candidats en parallèle et on garde les 5 premiers qui en ont une.
            val candidates = bank.shuffled(random).take(CANDIDATES)
            val withPhotos = candidates
                .map { animal -> async { animal to runCatching { encyclopedia.findImage(animal.scientificName, animal.name) }.getOrNull() } }
                .awaitAll()
                .filter { (_, url) -> !url.isNullOrBlank() }
                .take(QuizGame.QUESTIONS)
            _state.value = if (withPhotos.size < QuizGame.QUESTIONS) {
                QuizUiState.NoPhotos
            } else {
                QuizUiState.Playing(QuizGame(withPhotos.map { (animal, url) ->
                    QuizGame.questionFor(animal, bank, random).copy(imageUrl = url)
                }))
            }
        }
    }

    fun answer(name: String) = updateGame { it.answer(name) }

    fun next() = updateGame { it.next() }

    private fun updateGame(change: (QuizGame) -> QuizGame) = _state.update { state ->
        if (state is QuizUiState.Playing) QuizUiState.Playing(change(state.game)) else state
    }

    companion object {
        private const val CANDIDATES = 10

        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AnimIAApplication
                QuizViewModel(app.container.encyclopedia)
            }
        }
    }
}
