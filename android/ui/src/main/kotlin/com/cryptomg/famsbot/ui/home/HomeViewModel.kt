package com.cryptomg.famsbot.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cryptomg.famsbot.core.config.AppConstants
import com.cryptomg.famsbot.domain.engine.TaskScheduler
import com.cryptomg.famsbot.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
    private val taskScheduler: TaskScheduler,
    settingsRepository: SettingsRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        taskScheduler.snapshot,
        settingsRepository.settings
    ) { snapshot, settings ->
        val social = settings.socialPage
        HomeUiState(
            appName = AppConstants.APP_NAME,
            versionName = AppConstants.VERSION_NAME,
            signature = AppConstants.SIGNATURE,
            snapshot = snapshot,
            socialPage = SocialPageConfig(
                displayName = social.displayName.ifBlank { "Page officielle à configurer" },
                description = social.description.ifBlank {
                    "Renseignez votre nom, photo, description et lien officiel dans Paramètres."
                },
                url = social.url,
                isConfigured = social.isConfigured
            )
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState()
    )

    fun onStartBot() = taskScheduler.requestStart()
    fun onPauseBot() = taskScheduler.requestPause()
    fun onStopBot() = taskScheduler.requestStop()
}
