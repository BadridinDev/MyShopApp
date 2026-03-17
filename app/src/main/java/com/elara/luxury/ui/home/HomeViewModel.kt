package com.elara.luxury.ui.home

import androidx.lifecycle.ViewModel
import com.elara.luxury.ui.data.Category
import com.elara.luxury.ui.data.MockData
import com.elara.luxury.ui.data.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class HomeUiState(
    val userName: String = "Sarah",
    val featuredProducts: List<Product> = emptyList(),
    val popularProducts: List<Product> = emptyList(),
    val categories: List<Category> = emptyList(),
    val selectedCategory: String = "Bags",
    val cartCount: Int = 3
)

class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        _uiState.value = HomeUiState(
            featuredProducts = MockData.products.take(3),
            popularProducts = MockData.products,
            categories = MockData.categories
        )
    }

    fun onCategorySelected(category: String) {
        _uiState.value = _uiState.value.copy(selectedCategory = category)
    }
}
