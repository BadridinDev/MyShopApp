package com.elara.luxury.ui.settings

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class SettingsUiState(
    val name: String = "Sarah J.",
    val notificationsEnabled: Boolean = false,
    val privacyEnabled: Boolean = false,
    val avatarInitials: String = "SJ"
)

class SettingsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState

    fun toggleNotifications() {
        _uiState.value = _uiState.value.copy(
            notificationsEnabled = !_uiState.value.notificationsEnabled
        )
    }

    fun togglePrivacy() {
        _uiState.value = _uiState.value.copy(
            privacyEnabled = !_uiState.value.privacyEnabled
        )
    }
}
