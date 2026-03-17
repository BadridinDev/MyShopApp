package com.elara.luxury.ui.orderhistory

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.elara.luxury.ui.data.MockData
import com.elara.luxury.ui.data.Order
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class OrderHistoryUiState(
    val orders: List<Order> = emptyList()
)

class OrderHistoryViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(OrderHistoryUiState())
    val uiState: StateFlow<OrderHistoryUiState> = _uiState

    init {
        _uiState.value = OrderHistoryUiState(orders = MockData.orders)
    }
}
