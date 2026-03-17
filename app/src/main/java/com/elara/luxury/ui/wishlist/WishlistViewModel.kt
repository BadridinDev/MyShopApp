package com.elara.luxury.ui.wishlist

import androidx.lifecycle.ViewModel
import com.elara.luxury.ui.data.MockData
import com.elara.luxury.ui.data.WishlistItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class WishlistUiState(
    val items: List<WishlistItem> = emptyList()
)

class WishlistViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(WishlistUiState())
    val uiState: StateFlow<WishlistUiState> = _uiState

    init {
        _uiState.value = WishlistUiState(items = MockData.wishlistItems)
    }

    fun removeFromWishlist(item: WishlistItem) {
        val updated = _uiState.value.items.filter { it != item }
        _uiState.value = _uiState.value.copy(items = updated)
    }
}
