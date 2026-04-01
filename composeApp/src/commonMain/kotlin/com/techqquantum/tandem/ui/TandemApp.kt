package com.techqquantum.tandem.ui

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.*
import com.techqquantum.tandem.data.Task
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun TandemApp(viewModel: TaskViewModel) {
    val navigator = rememberListDetailPaneScaffoldNavigator<Task>()
    val tasks by viewModel.tasks.collectAsState()
    val scope = rememberCoroutineScope()

    NavigableListDetailPaneScaffold(
        navigator = navigator,
        listPane = {
            AnimatedPane {
                TaskListPane(
                    tasks = tasks,
                    onTaskClick = { task ->
                        scope.launch {
                            navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, task)
                        }
                    },
                    onTaskToggle = { viewModel.toggleTaskCompletion(it) },
                    onAddTask = {
                        scope.launch {
                            navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, null)
                        }
                    },
                    onImportTasks = { viewModel.importTasksFromJson(it) }
                )
            }
        },
        detailPane = {
            AnimatedPane {
                val selectedTask = navigator.currentDestination?.contentKey
                TaskDetailPane(
                    task = selectedTask,
                    onSave = { title, description, priority ->
                        if (selectedTask == null) {
                            viewModel.addTask(title, description, priority)
                        } else {
                            viewModel.updateTask(selectedTask.copy(title = title, description = description, priority = priority))
                        }
                        if (navigator.canNavigateBack()) {
                            scope.launch {
                                navigator.navigateBack()
                            }
                        }
                    },
                    onDelete = {
                        if (selectedTask != null) {
                            viewModel.deleteTask(selectedTask)
                            if (navigator.canNavigateBack()) {
                                scope.launch {
                                    navigator.navigateBack()
                                }
                            }
                        }
                    },
                    onBack = {
                        if (navigator.canNavigateBack()) {
                            scope.launch {
                                navigator.navigateBack()
                            }
                        }
                    }
                )
            }
        }
    )
}
