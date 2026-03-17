package com.elara.luxury.ui.checkout

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class CheckoutUiState(
    val fullName: String = "123 Green Street",
    val address: String = "Noarmer Colimda, CA 10703",
    val deliveryMethod: String = "Oceana Sta",
    val deliveryAddress: String = "Noarmer Colimda, CA 10258",
    val paymentMethod: String = "Visa",
    val subtotal: Double = 1260.0,
    val delivery: Double = 30.0,
    val summary: Double = 10.0,
    val total: Double = 1300.0
)

class CheckoutViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CheckoutUiState())
    val uiState: StateFlow<CheckoutUiState> = _uiState
}
