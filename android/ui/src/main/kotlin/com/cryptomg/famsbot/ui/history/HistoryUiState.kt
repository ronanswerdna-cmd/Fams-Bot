package com.cryptomg.famsbot.ui.history

import androidx.compose.runtime.Immutable
import com.cryptomg.famsbot.domain.model.Task
import com.cryptomg.famsbot.domain.model.TaskStatus

@Immutable
data class HistoryUiState(
    val tasks: List<Task> = emptyList(),
    val selectedFilter: TaskStatus? = null,
    val selectedTask: Task? = null
) {
    val filteredTasks: List<Task>
        get() = if (selectedFilter == null) tasks else tasks.filter { it.status == selectedFilter }
}
