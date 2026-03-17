package com.elara.luxury.ui.productdetail

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.elara.luxury.ui.data.MockData
import com.elara.luxury.ui.data.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class ProductDetailUiState(
    val product: Product? = null,
    val selectedColor: Color? = null,
    val selectedSize: String = "",
    val isWishlisted: Boolean = false
)

class ProductDetailViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProductDetailUiState())
    val uiState: StateFlow<ProductDetailUiState> = _uiState

    fun loadProduct(productId: Int) {
        val product = MockData.products.find { it.id == productId }
        product?.let {
            _uiState.value = ProductDetailUiState(
                product = it,
                selectedColor = it.colors.firstOrNull(),
                selectedSize = it.sizes.firstOrNull() ?: ""
            )
        }
    }

    fun onColorSelected(color: Color) {
        _uiState.value = _uiState.value.copy(selectedColor = color)
    }

    fun onSizeSelected(size: String) {
        _uiState.value = _uiState.value.copy(selectedSize = size)
    }

    fun toggleWishlist() {
        _uiState.value = _uiState.value.copy(isWishlisted = !_uiState.value.isWishlisted)
    }
}
