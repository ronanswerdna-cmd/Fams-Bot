package com.cryptomg.famsbot.core.logger

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class LogEntry(
    val id: Long,
    val module: String,
    val taskId: String?,
    val step: String,
    val message: String,
    val suggestedAction: String?,
    val timestampMillis: Long
)

interface CentralErrorLogger {
    val entries: StateFlow<List<LogEntry>>
    fun log(
        module: String,
        step: String,
        message: String,
        taskId: String? = null,
        suggestedAction: String? = null
    )
    fun clear()
}

/**
 * Implémentation légère en mémoire conservant les 200 dernières erreurs techniques.
 */
class InMemoryErrorLogger : CentralErrorLogger {
    private val _entries = MutableStateFlow<List<LogEntry>>(emptyList())
    override val entries: StateFlow<List<LogEntry>> = _entries.asStateFlow()
    private var nextId = 1L

    override fun log(
        module: String,
        step: String,
        message: String,
        taskId: String?,
        suggestedAction: String?
    ) {
        val entry = LogEntry(
            id = nextId++,
            module = module,
            taskId = taskId,
            step = step,
            message = message,
            suggestedAction = suggestedAction,
            timestampMillis = System.currentTimeMillis()
        )
        _entries.update { current -> (listOf(entry) + current).take(200) }
    }

    override fun clear() {
        _entries.value = emptyList()
    }
}
