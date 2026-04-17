package com.techqquantum.tandem.ui.task.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techqquantum.tandem.ui.task.data.TaskRepository
import com.techqquantum.tandem.ui.task.model.TaskListUiEvent
import com.techqquantum.tandem.ui.task.model.TaskListUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TaskListViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    private val _state = MutableStateFlow<TaskListUiState>(TaskListUiState.Loading)
    val state: StateFlow<TaskListUiState> = _state.asStateFlow()

    init {
        loadTasks()
    }

    fun onEvent(event: TaskListUiEvent) {
        when (event) {
            is TaskListUiEvent.LoadTasks -> loadTasks()
            is TaskListUiEvent.RetryLoad -> loadTasks()
            is TaskListUiEvent.ToggleTaskCompletion -> toggleCompletion(event.taskId)
            is TaskListUiEvent.DeleteTask -> deleteTask(event.taskId)
            is TaskListUiEvent.NavigateToAdd -> {} // Handled in UI
            is TaskListUiEvent.NavigateToEdit -> {} // Handled in UI
        }
    }

    private fun loadTasks() {
        _state.value = TaskListUiState.Loading
        viewModelScope.launch {
            repository.getTasks()
                .onSuccess { tasks ->
                    val today = tasks.filter { !it.isCompleted && it.dueDate == null } // simplified condition for mock
                    val upcoming = tasks.filter { !it.isCompleted && it.dueDate != null }
                    val completed = tasks.filter { it.isCompleted }

                    _state.value = TaskListUiState.Success(
                        todayTasks = today,
                        upcomingTasks = upcoming,
                        completedTasks = completed
                    )
                }
                .onFailure { error ->
                    _state.value = TaskListUiState.Error(error.message ?: "Failed to load tasks")
                }
        }
    }

    private fun toggleCompletion(taskId: String) {
        viewModelScope.launch {
            repository.toggleTaskCompletion(taskId)
                .onSuccess {
                    // Reload to reorganize
                    loadTasks()
                }
        }
    }

    private fun deleteTask(taskId: String) {
        viewModelScope.launch {
            repository.deleteTask(taskId)
                .onSuccess {
                    loadTasks()
                }
        }
    }
}
