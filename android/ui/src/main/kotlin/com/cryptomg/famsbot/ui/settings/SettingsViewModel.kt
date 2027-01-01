package com.cryptomg.famsbot.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cryptomg.famsbot.domain.model.SocialPageProfile
import com.cryptomg.famsbot.domain.model.TaskCategory
import com.cryptomg.famsbot.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val feedback = MutableStateFlow<String?>(null)

    val uiState: StateFlow<SettingsUiState> = combine(
        settingsRepository.settings,
        feedback
    ) { settings, message ->
        SettingsUiState(
            settings = settings,
            savedFeedback = message
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SettingsUiState()
    )

    fun onToggleRichGlass() {
        val current = uiState.value.settings.enableRichGlass
        viewModelScope.launch { settingsRepository.setRichGlassEnabled(!current) }
    }

    fun onToggleReduceMotion() {
        val current = uiState.value.settings.reduceMotion
        viewModelScope.launch { settingsRepository.setReduceMotion(!current) }
    }

    fun onToggleNotifications() {
        val current = uiState.value.settings.notificationsEnabled
        viewModelScope.launch { settingsRepository.setNotificationsEnabled(!current) }
    }

    fun onToggleAutoHideOverlay() {
        val current = uiState.value.settings.autoHideOverlayOnCapture
        viewModelScope.launch { settingsRepository.setAutoHideOverlayOnCapture(!current) }
    }

    fun onToggleCategory(category: TaskCategory) {
        viewModelScope.launch { settingsRepository.toggleCategory(category) }
    }

    fun onSaveSocialPage(profile: SocialPageProfile) {
        viewModelScope.launch {
            settingsRepository.updateSocialPage(profile)
            feedback.value = if (profile.url.isNotBlank() && !profile.url.startsWith("https://", ignoreCase = true)) {
                "Enregistré. Pour activer le bouton S'abonner, utilisez une URL HTTPS."
            } else {
                "Configuration de la page officielle enregistrée dans DataStore."
            }
        }
    }
}
