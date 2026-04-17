package com.techqquantum.tandem.ui.task.data

import com.techqquantum.tandem.ui.task.model.Priority
import com.techqquantum.tandem.ui.task.model.Task
import com.techqquantum.tandem.ui.task.model.TaskStep
import kotlinx.coroutines.delay

class TaskRepository {
    private val tasks = mutableListOf<Task>(
        Task(
            id = "1",
            title = "Curate Summer Portfolio",
            description = "Select 12 key visual narratives for the exhibit.",
            priority = Priority.HIGH,
            category = "Design",
            isCompleted = false
        ),
        Task(
            id = "2",
            title = "Typography Review",
            dueTime = "2:30 PM",
            priority = Priority.MEDIUM,
            category = "Review",
            isCompleted = false
        ),
        Task(
            id = "3",
            title = "Revise Brand Strategy for Curator V2",
            description = "The V2 rollout requires a shift from 'Utility' to 'Curation'. We need to emphasize the whitespace and the editorial nature of the typography. Review the palette from the high-fashion moodboards.",
            priority = Priority.HIGH,
            category = "Editorial Strategy",
            dueDate = 1698150000000L, // Mock date
            dueTime = "4:00 PM",
            steps = listOf(
                TaskStep("Audit current typography system", false),
                TaskStep("Define new color roles", true)
            ),
            isCompleted = false
        ),
        Task(
            id = "4",
            title = "Order Premium Linens",
            isCompleted = true
        )
    )

    suspend fun getTasks(): Result<List<Task>> {
        delay(500) // Simulate network/DB delay
        return Result.success(tasks.toList())
    }

    suspend fun getTaskById(id: String): Result<Task> {
        delay(300)
        val task = tasks.find { it.id == id }
        return if (task != null) {
            Result.success(task)
        } else {
            Result.failure(Exception("Task not found"))
        }
    }

    suspend fun createTask(task: Task): Result<Task> {
        delay(400)
        tasks.add(task)
        return Result.success(task)
    }

    suspend fun updateTask(task: Task): Result<Task> {
        delay(400)
        val index = tasks.indexOfFirst { it.id == task.id }
        return if (index != -1) {
            tasks[index] = task
            Result.success(task)
        } else {
            Result.failure(Exception("Task not found to update"))
        }
    }

    suspend fun deleteTask(id: String): Result<Unit> {
        delay(300)
        val removed = tasks.removeAll { it.id == id }
        return if (removed) {
            Result.success(Unit)
        } else {
            Result.failure(Exception("Task not found to delete"))
        }
    }

    suspend fun toggleTaskCompletion(id: String): Result<Task> {
        val index = tasks.indexOfFirst { it.id == id }
        return if (index != -1) {
            val task = tasks[index]
            val updatedTask = task.copy(isCompleted = !task.isCompleted)
            tasks[index] = updatedTask
            Result.success(updatedTask)
        } else {
            Result.failure(Exception("Task not found to toggle"))
        }
    }
}
