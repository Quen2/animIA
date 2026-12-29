package com.animia.mvp.ui.kidszone

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.animia.mvp.AnimIAApplication
import com.animia.mvp.domain.usecase.GetFunFactUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** Accueil Kids Zone : l'anecdote de la bulle FUN FACT (spec US-19). */
class KidsZoneViewModel(private val getFunFact: GetFunFactUseCase) : ViewModel() {

    /** Texte de la bulle ; [LOADING] pendant la recherche. */
    private val _funFact = MutableStateFlow(LOADING)
    val funFact: StateFlow<String> = _funFact.asStateFlow()

    private var job: Job? = null

    fun newFact() {
        if (job?.isActive == true) return
        _funFact.value = LOADING
        job = viewModelScope.launch {
            _funFact.value = "Le savais-tu ? " + getFunFact().text
        }
    }

    companion object {
        const val LOADING = "La chenille cherche une anecdote…"

        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AnimIAApplication
                KidsZoneViewModel(app.container.getFunFact)
            }
        }
    }
}
