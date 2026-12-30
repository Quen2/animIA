package com.animia.mvp.ui.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.animia.mvp.AnimIAApplication
import com.animia.mvp.domain.model.SavedConsultation
import com.animia.mvp.domain.port.ConsultationHistory
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Écran Historique : observe le port et supprime des entrées (spec US-13, US-15). */
class HistoryViewModel(private val history: ConsultationHistory) : ViewModel() {

    /** null tant que le fichier n'est pas lu. */
    val consultations: StateFlow<List<SavedConsultation>?> =
        history.observe().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    /** Dernière consultation supprimée, pour « Annuler » (spec US-42). */
    private var lastDeleted: SavedConsultation? = null

    fun delete(consultation: SavedConsultation) {
        lastDeleted = consultation
        viewModelScope.launch { history.delete(consultation.id) }
    }

    fun undoDelete() {
        val consultation = lastDeleted ?: return
        lastDeleted = null
        viewModelScope.launch { history.save(consultation) }
    }

    fun clearAll() {
        viewModelScope.launch { history.clear() }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AnimIAApplication
                HistoryViewModel(app.container.consultationHistory)
            }
        }
    }
}
