package com.techqquantum.tandem.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techqquantum.tandem.data.Task
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun TandemApp(viewModel: TaskViewModel) {
    val navigator = rememberListDetailPaneScaffoldNavigator<Task>()
    val tasks by viewModel.tasks.collectAsState()
    val scope = rememberCoroutineScope()

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface),
        color = MaterialTheme.colorScheme.surface
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 16.dp)
        ) {
            NavigableListDetailPaneScaffold(
                navigator = navigator,
                listPane = {
                    AnimatedPane {
                        Surface(
                            modifier = Modifier.fillMaxSize(),
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            tonalElevation = 2.dp,
                            shadowElevation = 0.dp
                        ) {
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
                    }
                },
                detailPane = {
                    AnimatedPane {
                        val selectedTask = navigator.currentDestination?.contentKey
                        Surface(
                            modifier = Modifier.fillMaxSize(),
                            color = MaterialTheme.colorScheme.surface,
                            tonalElevation = 4.dp,
                            shadowElevation = 6.dp,
                            shape = MaterialTheme.shapes.extraLarge
                        ) {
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
                }
            )
        }
    }
}
