package com.cryptomg.famsbot.domain.repository

import com.cryptomg.famsbot.domain.model.AppSettings
import com.cryptomg.famsbot.domain.model.SocialPageProfile
import com.cryptomg.famsbot.domain.model.Task
import com.cryptomg.famsbot.domain.model.TaskCategory
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val settings: Flow<AppSettings>

    suspend fun setRichGlassEnabled(enabled: Boolean)
    suspend fun setReduceMotion(enabled: Boolean)
    suspend fun setNotificationsEnabled(enabled: Boolean)
    suspend fun setAutoHideOverlayOnCapture(enabled: Boolean)
    suspend fun toggleCategory(category: TaskCategory)
    suspend fun updateSocialPage(profile: SocialPageProfile)
}

interface HistoryRepository {
    fun observeTasks(): Flow<List<Task>>
    suspend fun upsertTask(task: Task)
    suspend fun deleteTask(taskId: String)
    suspend fun clearHistory()
}
