package com.example.hydrationtracker

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Représente l'état d'hydratation de l'utilisateur.
 * currentMl : quantité bue en millilitres
 * goalMl : objectif journalier en millilitres (2000 ml = 2L)
 */
data class HydrationState(
    val currentMl: Int = 0,
    val goalMl: Int = 2000
) {
    // Progression entre 0f et 1f (peut dépasser 1f si l'objectif est dépassé,
    // on la limite donc à 1f pour l'affichage du cercle)
    val progress: Float
        get() = (currentMl.toFloat() / goalMl.toFloat()).coerceIn(0f, 1f)

    val isGoalReached: Boolean
        get() = currentMl >= goalMl
}

class HydrationViewModel : ViewModel() {

    private val _state = MutableStateFlow(HydrationState())
    val state: StateFlow<HydrationState> = _state.asStateFlow()

    companion object {
        const val INCREMENT_ML = 250
    }

    /** Ajoute une quantité d'eau (par défaut 250 ml). */
    fun addWater(amount: Int = INCREMENT_ML) {
        _state.value = _state.value.copy(
            currentMl = (_state.value.currentMl + amount)
                .coerceAtMost(_state.value.goalMl * 2) // évite les valeurs absurdes
        )
    }

    /** Retire une quantité d'eau, utile en cas d'erreur de saisie. */
    fun removeWater(amount: Int = INCREMENT_ML) {
        _state.value = _state.value.copy(
            currentMl = (_state.value.currentMl - amount).coerceAtLeast(0)
        )
    }

    /** Réinitialise la progression du jour à zéro. */
    fun reset() {
        _state.value = _state.value.copy(currentMl = 0)
    }
}
