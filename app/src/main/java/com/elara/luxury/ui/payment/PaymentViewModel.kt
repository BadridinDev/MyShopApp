package com.elara.luxury.ui.payment

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class PaymentUiState(
    val savedCards: List<SavedCard> = emptyList(),
    val selectedCardId: String = "1",
    val newCardNumber: String = ""
)

data class SavedCard(
    val id: String,
    val lastFour: String,
    val type: String,
    val isDefault: Boolean = false
)

class PaymentViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PaymentUiState())
    val uiState: StateFlow<PaymentUiState> = _uiState

    init {
        _uiState.value = PaymentUiState(
            savedCards = listOf(
                SavedCard("1", "•••• •••• •••• 4532", "Visa", true),
                SavedCard("2", "•••• •••• •••• 8821", "Mastercard")
            ),
            selectedCardId = "1"
        )
    }

    fun selectCard(id: String) {
        _uiState.value = _uiState.value.copy(selectedCardId = id)
    }
}
