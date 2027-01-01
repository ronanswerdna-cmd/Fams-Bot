package com.cryptomg.famsbot.data.local.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.cryptomg.famsbot.domain.model.Task
import com.cryptomg.famsbot.domain.model.TaskCategory
import com.cryptomg.famsbot.domain.model.TaskStatus

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey val taskId: String,
    val title: String,
    val category: String,
    val description: String,
    val taskLink: String?,
    val instructions: String,
    val proofRequirements: String,
    val status: String,
    val errorMessage: String?,
    val createdAtMillis: Long,
    val updatedAtMillis: Long
)

fun TaskEntity.toDomain(): Task = Task(
    taskId = taskId,
    title = title,
    category = runCatching { TaskCategory.valueOf(category) }.getOrDefault(TaskCategory.UNKNOWN),
    description = description,
    taskLink = taskLink,
    instructions = instructions,
    proofRequirements = proofRequirements,
    status = runCatching { TaskStatus.valueOf(status) }.getOrDefault(TaskStatus.DETECTED),
    errorMessage = errorMessage,
    createdAtMillis = createdAtMillis,
    updatedAtMillis = updatedAtMillis
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    taskId = taskId,
    title = title,
    category = category.name,
    description = description,
    taskLink = taskLink,
    instructions = instructions,
    proofRequirements = proofRequirements,
    status = status.name,
    errorMessage = errorMessage,
    createdAtMillis = createdAtMillis,
    updatedAtMillis = updatedAtMillis
)
