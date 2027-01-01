package com.cryptomg.famsbot.ui.automation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cryptomg.famsbot.domain.engine.TaskScheduler
import com.cryptomg.famsbot.domain.model.TaskCategory
import com.cryptomg.famsbot.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AutomationViewModel(
    private val taskScheduler: TaskScheduler,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    val uiState: StateFlow<AutomationUiState> = combine(
        taskScheduler.snapshot,
        settingsRepository.settings
    ) { snapshot, settings ->
        AutomationUiState(
            snapshot = snapshot,
            selectedCategories = settings.selectedCategories
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AutomationUiState()
    )

    fun onToggleCategory(category: TaskCategory) {
        viewModelScope.launch {
            settingsRepository.toggleCategory(category)
        }
    }

    fun onStartBot() = taskScheduler.requestStart()
    fun onPauseBot() = taskScheduler.requestPause()
    fun onStopBot() = taskScheduler.requestStop()
}
