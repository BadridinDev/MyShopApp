package com.elara.luxury.ui.search

import androidx.lifecycle.ViewModel
import com.elara.luxury.ui.data.MockData
import com.elara.luxury.ui.data.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class SearchUiState(
    val query: String = "",
    val suggestedTags: List<String> = emptyList(),
    val results: List<Product> = emptyList(),
    val recentSearches: List<String> = listOf("Luxury Bags", "Samsara", "Luxury Bags")
)

class SearchViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState

    init {
        _uiState.value = SearchUiState(
            suggestedTags = MockData.suggestedTags,
            results = MockData.products
        )
    }

    fun onQueryChange(query: String) {
        val results = if (query.isEmpty()) MockData.products
        else MockData.products.filter {
            it.name.contains(query, ignoreCase = true) ||
            it.category.contains(query, ignoreCase = true)
        }
        _uiState.value = _uiState.value.copy(query = query, results = results)
    }

    fun onTagClick(tag: String) {
        onQueryChange(tag)
    }
}
