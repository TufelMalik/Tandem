package com.techqquantum.tandem.ui.task.model

enum class Priority { LOW, MEDIUM, HIGH }

data class TaskStep(
    val title: String,
    val isCompleted: Boolean = false
)

data class Task(
    val id: String,
    val title: String,
    val description: String? = null,
    val category: String = "",
    val dueDate: Long? = null,
    val dueTime: String? = null,
    val priority: Priority = Priority.MEDIUM,
    val isStarred: Boolean = false,
    val isCompleted: Boolean = false,
    val steps: List<TaskStep> = emptyList(),
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L
)
