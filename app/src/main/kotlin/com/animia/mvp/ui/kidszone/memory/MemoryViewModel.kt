package com.animia.mvp.ui.kidszone.memory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.animia.mvp.AnimIAApplication
import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.model.KidsAnimals
import com.animia.mvp.domain.usecase.MemoryGame
import com.animia.mvp.domain.usecase.PickAnimalsWithPhotosUseCase
import kotlin.random.Random
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface MemoryUiState {
    data object Loading : MemoryUiState
    data object NoPhotos : MemoryUiState
    data class Playing(val game: MemoryGame) : MemoryUiState
}

/** Memory des animaux : photos, puis partie ; recache une mauvaise paire après un délai (spec US-18b). */
class MemoryViewModel(
    private val pickAnimals: PickAnimalsWithPhotosUseCase,
    private val bank: List<KidsAnimal> = KidsAnimals.ALL,
    private val random: Random = Random.Default
) : ViewModel() {

    private val _state = MutableStateFlow<MemoryUiState>(MemoryUiState.Loading)
    val state: StateFlow<MemoryUiState> = _state.asStateFlow()

    init {
        newGame()
    }

    fun newGame() {
        _state.value = MemoryUiState.Loading
        viewModelScope.launch {
            val animals = pickAnimals(bank, MemoryGame.PAIRS, random)
            _state.value = if (animals.size < MemoryGame.PAIRS) MemoryUiState.NoPhotos
            else MemoryUiState.Playing(MemoryGame.start(animals, random))
        }
    }

    fun flip(index: Int) {
        val game = (_state.value as? MemoryUiState.Playing)?.game ?: return
        val next = game.flip(index)
        _state.value = MemoryUiState.Playing(next)
        if (next.mismatch && !game.mismatch) {
            viewModelScope.launch {
                delay(MISMATCH_DELAY_MS)
                val current = (_state.value as? MemoryUiState.Playing)?.game ?: return@launch
                _state.value = MemoryUiState.Playing(current.hideMismatch())
            }
        }
    }

    companion object {
        const val MISMATCH_DELAY_MS = 1_000L

        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AnimIAApplication
                MemoryViewModel(app.container.pickAnimalsWithPhotos)
            }
        }
    }
}
