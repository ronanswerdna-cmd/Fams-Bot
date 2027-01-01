package com.cryptomg.famsbot.ui.automation

import androidx.compose.runtime.Immutable
import com.cryptomg.famsbot.domain.model.TaskCategory
import com.cryptomg.famsbot.domain.state.BotSnapshot

@Immutable
data class AutomationUiState(
    val snapshot: BotSnapshot = BotSnapshot(),
    val selectedCategories: Set<TaskCategory> = TaskCategory.selectableDefaults
)
