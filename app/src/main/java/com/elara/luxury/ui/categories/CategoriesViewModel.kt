package com.elara.luxury.ui.categories

import androidx.lifecycle.ViewModel
import com.elara.luxury.ui.data.Category
import com.elara.luxury.ui.data.MockData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class CategoriesUiState(
    val categories: List<Category> = emptyList()
)

class CategoriesViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CategoriesUiState())
    val uiState: StateFlow<CategoriesUiState> = _uiState

    init {
        _uiState.value = CategoriesUiState(categories = MockData.categories)
    }
}
