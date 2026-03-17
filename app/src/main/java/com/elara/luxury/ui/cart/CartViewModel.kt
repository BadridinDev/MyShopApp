package com.elara.luxury.ui.cart

import androidx.lifecycle.ViewModel
import com.elara.luxury.ui.data.CartItem
import com.elara.luxury.ui.data.MockData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val subtotal: Double = 0.0,
    val total: Double = 0.0
)

class CartViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState

    init {
        val items = MockData.cartItems.toMutableList()
        updateTotals(items)
    }

    fun onIncreaseQuantity(item: CartItem) {
        val items = _uiState.value.items.toMutableList()
        val index = items.indexOf(item)
        if (index >= 0) {
            items[index] = item.copy(quantity = item.quantity + 1)
            updateTotals(items)
        }
    }

    fun onDecreaseQuantity(item: CartItem) {
        val items = _uiState.value.items.toMutableList()
        val index = items.indexOf(item)
        if (index >= 0 && item.quantity > 1) {
            items[index] = item.copy(quantity = item.quantity - 1)
            updateTotals(items)
        }
    }

    fun onRemoveItem(item: CartItem) {
        val items = _uiState.value.items.filter { it != item }
        updateTotals(items)
    }

    private fun updateTotals(items: List<CartItem>) {
        val subtotal = items.sumOf { it.product.price * it.quantity }
        _uiState.value = CartUiState(
            items = items,
            subtotal = subtotal,
            total = subtotal
        )
    }
}
