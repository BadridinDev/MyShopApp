package com.elara.luxury.ui.ordersuccess

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class OrderSuccessUiState(
    val orderId: String = "ELARA00123",
    val subtotal: Double = 1260.0,
    val continueShopping: Double = 30.0,
    val summary: Double = 10.0,
    val total: Double = 1230.0
)

class OrderSuccessViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(OrderSuccessUiState())
    val uiState: StateFlow<OrderSuccessUiState> = _uiState
}
