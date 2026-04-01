package com.techqquantum.tandem.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techqquantum.tandem.data.Priority
import com.techqquantum.tandem.data.Task
import com.techqquantum.tandem.data.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    val tasks: StateFlow<List<Task>> = repository.allTasks
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addTask(title: String, description: String, priority: Priority = Priority.MEDIUM) {
        viewModelScope.launch {
            val newTask = Task(
                title = title,
                description = description,
                priority = priority
            )
            repository.insert(newTask)
        }
    }

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            repository.update(task.copy(isCompleted = !task.isCompleted))
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.delete(task)
        }
    }
    
    fun updateTask(task: Task) {
        viewModelScope.launch {
            repository.update(task)
        }
    }

    fun importTasksFromJson(jsonString: String) {
        viewModelScope.launch {
            try {
                val importedTasks = Json.decodeFromString<List<Task>>(jsonString)
                importedTasks.forEach { task ->
                    // Insert as new task (reset id to 0)
                    repository.insert(task.copy(id = 0))
                }
            } catch (e: Exception) {
                // Handle parse error
                e.printStackTrace()
            }
        }
    }
}
