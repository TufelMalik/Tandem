package com.techqquantum.tandem.ui.task.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techqquantum.tandem.ui.task.data.TaskRepository
import com.techqquantum.tandem.ui.task.model.Priority
import com.techqquantum.tandem.ui.task.model.Task
import com.techqquantum.tandem.ui.task.model.TaskFormUiEvent
import com.techqquantum.tandem.ui.task.model.TaskFormUiState
import com.techqquantum.tandem.ui.task.model.TaskStep
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
class TaskFormViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    private val _state = MutableStateFlow(TaskFormUiState())
    val state: StateFlow<TaskFormUiState> = _state.asStateFlow()

    fun onEvent(event: TaskFormUiEvent) {
        when (event) {
            is TaskFormUiEvent.LoadTask -> loadTask(event.taskId)
            is TaskFormUiEvent.UpdateTitle -> {
                _state.update { it.copy(title = event.title, titleError = null) }
            }
            is TaskFormUiEvent.UpdateDescription -> _state.update { it.copy(description = event.desc) }
            is TaskFormUiEvent.UpdateDueDate -> _state.update { it.copy(dueDate = event.dateMillis) }
            is TaskFormUiEvent.UpdateDueTime -> _state.update { it.copy(dueTime = event.time) }
            is TaskFormUiEvent.UpdateCategory -> _state.update { it.copy(category = event.category) }
            is TaskFormUiEvent.UpdatePriority -> _state.update { it.copy(priority = event.priority) }
            is TaskFormUiEvent.AddStep -> {
                val currentSteps = _state.value.steps.toMutableList()
                currentSteps.add(TaskStep(title = event.title))
                _state.update { it.copy(steps = currentSteps) }
            }
            is TaskFormUiEvent.ToggleStep -> {
                val currentSteps = _state.value.steps.toMutableList()
                val step = currentSteps[event.stepIndex]
                currentSteps[event.stepIndex] = step.copy(isCompleted = !step.isCompleted)
                _state.update { it.copy(steps = currentSteps) }
            }
            is TaskFormUiEvent.RemoveStep -> {
                val currentSteps = _state.value.steps.toMutableList()
                if (event.stepIndex in currentSteps.indices) {
                    currentSteps.removeAt(event.stepIndex)
                    _state.update { it.copy(steps = currentSteps) }
                }
            }
            is TaskFormUiEvent.SaveTask -> saveTask()
            is TaskFormUiEvent.DiscardChanges -> {
                // UI should navigate back
            }
        }
    }

    private fun loadTask(taskId: String) {
        _state.update { it.copy(isLoading = true, isEditMode = true, taskId = taskId) }
        viewModelScope.launch {
            repository.getTaskById(taskId)
                .onSuccess { task ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            title = task.title,
                            description = task.description ?: "",
                            dueDate = task.dueDate,
                            dueTime = task.dueTime,
                            category = task.category,
                            priority = task.priority,
                            steps = task.steps
                        )
                    }
                }
                .onFailure {
                    _state.update { it.copy(isLoading = false, errorMessage = "Failed to load task") }
                }
        }
    }

    private fun saveTask() {
        val currentState = _state.value
        
        if (currentState.title.isBlank()) {
            _state.update { it.copy(titleError = "Title is required") }
            return
        }

        _state.update { it.copy(isSaving = true, errorMessage = null) }

        viewModelScope.launch {
            val task = Task(
                id = currentState.taskId ?: Uuid.random().toString(),
                title = currentState.title,
                description = currentState.description.takeIf { it.isNotBlank() },
                dueDate = currentState.dueDate,
                dueTime = currentState.dueTime,
                category = currentState.category,
                priority = currentState.priority,
                steps = currentState.steps
            )

            val result = if (currentState.isEditMode) {
                repository.updateTask(task)
            } else {
                repository.createTask(task)
            }

            result
                .onSuccess {
                    _state.update { it.copy(isSaving = false, saveSuccess = true) }
                }
                .onFailure { error ->
                    _state.update { it.copy(isSaving = false, errorMessage = error.message) }
                }
        }
    }
}
