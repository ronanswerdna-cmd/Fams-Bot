package com.cryptomg.famsbot.ui.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cryptomg.famsbot.domain.model.Task
import com.cryptomg.famsbot.domain.model.TaskStatus
import com.cryptomg.famsbot.domain.repository.HistoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HistoryViewModel(
    private val historyRepository: HistoryRepository
) : ViewModel() {

    private val selectedFilter = MutableStateFlow<TaskStatus?>(null)
    private val selectedTask = MutableStateFlow<Task?>(null)

    val uiState: StateFlow<HistoryUiState> = combine(
        historyRepository.observeTasks(),
        selectedFilter,
        selectedTask
    ) { tasks, filter, active ->
        HistoryUiState(
            tasks = tasks,
            selectedFilter = filter,
            selectedTask = active
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HistoryUiState()
    )

    fun onSelectFilter(status: TaskStatus?) {
        selectedFilter.value = status
    }

    fun onSelectTask(task: Task?) {
        selectedTask.value = task
    }

    fun onClearHistory() {
        viewModelScope.launch {
            historyRepository.clearHistory()
            selectedTask.value = null
        }
    }
}
