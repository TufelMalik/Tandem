package com.techqquantum.tandem.ui.task.model

// ----- Task List Screen State & Events -----

sealed interface TaskListUiState {
    data object Loading : TaskListUiState
    data class Success(
        val todayTasks: List<Task> = emptyList(),
        val upcomingTasks: List<Task> = emptyList(),
        val completedTasks: List<Task> = emptyList()
    ) : TaskListUiState
    data class Error(val message: String) : TaskListUiState
}

sealed interface TaskListUiEvent {
    data object LoadTasks : TaskListUiEvent
    data object RetryLoad : TaskListUiEvent
    data class ToggleTaskCompletion(val taskId: String) : TaskListUiEvent
    data class NavigateToEdit(val taskId: String) : TaskListUiEvent
    data object NavigateToAdd : TaskListUiEvent
    data class DeleteTask(val taskId: String) : TaskListUiEvent
}

// ----- Task Form Screen State & Events -----

data class TaskFormUiState(
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val isEditMode: Boolean = false,
    val taskId: String? = null,
    val title: String = "",
    val titleError: String? = null,
    val description: String = "",
    val dueDate: Long? = null,
    val dueTime: String? = null,
    val category: String = "",
    val priority: Priority = Priority.MEDIUM,
    val steps: List<TaskStep> = emptyList(),
    val saveSuccess: Boolean = false,
    val errorMessage: String? = null
)

sealed interface TaskFormUiEvent {
    data class LoadTask(val taskId: String) : TaskFormUiEvent
    data class UpdateTitle(val title: String) : TaskFormUiEvent
    data class UpdateDescription(val desc: String) : TaskFormUiEvent
    data class UpdateDueDate(val dateMillis: Long?) : TaskFormUiEvent
    data class UpdateDueTime(val time: String?) : TaskFormUiEvent
    data class UpdateCategory(val category: String) : TaskFormUiEvent
    data class UpdatePriority(val priority: Priority) : TaskFormUiEvent
    data class AddStep(val title: String) : TaskFormUiEvent
    data class ToggleStep(val stepIndex: Int) : TaskFormUiEvent
    data class RemoveStep(val stepIndex: Int) : TaskFormUiEvent
    data object SaveTask : TaskFormUiEvent
    data object DiscardChanges : TaskFormUiEvent
}
