package com.techqquantum.tandem.ui.task.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.techqquantum.tandem.ui.task.form.TaskFormScreen
import com.techqquantum.tandem.ui.task.list.TaskListScreen
import com.techqquantum.tandem.ui.task.model.TaskFormUiEvent
import com.techqquantum.tandem.ui.task.model.TaskListUiEvent
import com.techqquantum.tandem.ui.task.viewmodel.TaskFormViewModel
import com.techqquantum.tandem.ui.task.viewmodel.TaskListViewModel
import org.koin.compose.viewmodel.koinViewModel

object TaskRoutes {
    const val TASK_LIST = "task_list"
    const val TASK_ADD = "task_add"
    const val TASK_EDIT = "task_edit/{taskId}"
    fun editRoute(taskId: String) = "task_edit/$taskId"
}

@Composable
fun TaskNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = TaskRoutes.TASK_LIST) {
        
        composable(TaskRoutes.TASK_LIST) {
            val viewModel: TaskListViewModel = koinViewModel()
            val state by viewModel.state.collectAsState()
            
            // Reload tasks when returning to this screen
            LaunchedEffect(Unit) {
                viewModel.onEvent(TaskListUiEvent.LoadTasks)
            }

            TaskListScreen(
                state = state,
                onEvent = { event ->
                    when (event) {
                        is TaskListUiEvent.NavigateToAdd -> navController.navigate(TaskRoutes.TASK_ADD)
                        is TaskListUiEvent.NavigateToEdit -> navController.navigate(TaskRoutes.editRoute(event.taskId))
                        else -> viewModel.onEvent(event)
                    }
                }
            )
        }

        composable(TaskRoutes.TASK_ADD) {
            val viewModel: TaskFormViewModel = koinViewModel()
            val state by viewModel.state.collectAsState()

            LaunchedEffect(state.saveSuccess) {
                if (state.saveSuccess) {
                    navController.popBackStack()
                }
            }

            TaskFormScreen(
                state = state,
                onEvent = { event ->
                    when (event) {
                        is TaskFormUiEvent.DiscardChanges -> navController.popBackStack()
                        else -> viewModel.onEvent(event)
                    }
                }
            )
        }

        composable(TaskRoutes.TASK_EDIT) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId") ?: return@composable
            val viewModel: TaskFormViewModel = koinViewModel()
            val state by viewModel.state.collectAsState()

            LaunchedEffect(taskId) {
                if (!state.isEditMode) {
                    viewModel.onEvent(TaskFormUiEvent.LoadTask(taskId))
                }
            }

            LaunchedEffect(state.saveSuccess) {
                if (state.saveSuccess) {
                    navController.popBackStack()
                }
            }

            TaskFormScreen(
                state = state,
                onEvent = { event ->
                    when (event) {
                        is TaskFormUiEvent.DiscardChanges -> navController.popBackStack()
                        else -> viewModel.onEvent(event)
                    }
                }
            )
        }
    }
}
