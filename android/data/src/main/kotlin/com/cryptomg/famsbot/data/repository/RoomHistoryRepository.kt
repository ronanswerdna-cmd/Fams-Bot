package com.cryptomg.famsbot.data.repository

import com.cryptomg.famsbot.data.local.db.TaskDao
import com.cryptomg.famsbot.data.local.db.toDomain
import com.cryptomg.famsbot.data.local.db.toEntity
import com.cryptomg.famsbot.domain.model.Task
import com.cryptomg.famsbot.domain.repository.HistoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomHistoryRepository(
    private val taskDao: TaskDao
) : HistoryRepository {

    override fun observeTasks(): Flow<List<Task>> =
        taskDao.observeAll().map { entities -> entities.map { it.toDomain() } }

    override suspend fun upsertTask(task: Task) {
        taskDao.upsert(task.toEntity())
    }

    override suspend fun deleteTask(taskId: String) {
        taskDao.deleteById(taskId)
    }

    override suspend fun clearHistory() {
        taskDao.clearAll()
    }
}
