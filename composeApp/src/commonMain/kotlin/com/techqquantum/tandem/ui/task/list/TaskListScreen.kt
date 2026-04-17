package com.techqquantum.tandem.ui.task.list

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.InvertColors
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.ui.*
import com.techqquantum.tandem.ui.components.neuConvex
import com.techqquantum.tandem.ui.components.neuFlat
import com.techqquantum.tandem.ui.task.components.TaskCard
import com.techqquantum.tandem.ui.task.components.TaskSectionHeader
import com.techqquantum.tandem.ui.task.model.TaskListUiEvent
import com.techqquantum.tandem.ui.task.model.TaskListUiState

@Composable
fun TaskListScreen(
    state: TaskListUiState,
    onEvent: (TaskListUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize().background(CuratorBase),
        containerColor = CuratorBase,
        topBar = {
            Surface(
                color = CuratorBase.copy(alpha = 0.85f),
                tonalElevation = 0.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .neuFlat(cornerRadius = 20.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search",
                                tint = CuratorPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Text(
                            text = "Digital Curator",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = CuratorOnSurface
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .neuFlat(cornerRadius = 18.dp)
                            .padding(2.dp)
                            .clip(CircleShape)
                            .background(CuratorSurfaceContainer)
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onEvent(TaskListUiEvent.NavigateToAdd) },
                modifier = Modifier
                    .padding(16.dp)
                    .size(56.dp)
                    .neuConvex(cornerRadius = 16.dp),
                containerColor = CuratorBase,
                elevation = FloatingActionButtonDefaults.elevation(0.dp, 0.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Task",
                    tint = CuratorPrimary,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(bottom = 100.dp), // Space for FAB
            contentPadding = PaddingValues(horizontal = 24.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(32.dp))
                
                Text(
                    text = "TUESDAY, OCT 24",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = CuratorPrimary.copy(alpha = 0.5f),
                    letterSpacing = 2.5.sp
                )
                
                Text(
                    text = "Today's Intentions",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Black,
                    lineHeight = 44.sp,
                    color = CuratorOnSurface,
                    modifier = Modifier.padding(top = 8.dp)
                )
                
                Spacer(modifier = Modifier.height(32.dp))
            }

            when (state) {
                is TaskListUiState.Loading -> {
                    item {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            CircularProgressIndicator(color = CuratorPrimary)
                            Spacer(modifier = Modifier.height(16.dp))
                            Text("Loading tasks...", color = CuratorOnSurface.copy(alpha = 0.6f))
                        }
                    }
                }
                is TaskListUiState.Error -> {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .neuFlat(cornerRadius = 24.dp)
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "Something went wrong",
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.error
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                state.message,
                                fontSize = 14.sp,
                                color = CuratorOnSurface.copy(alpha = 0.6f)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { onEvent(TaskListUiEvent.RetryLoad) }) {
                                Text("Retry")
                            }
                        }
                    }
                }
                is TaskListUiState.Success -> {
                    if (state.todayTasks.isEmpty() && state.upcomingTasks.isEmpty()) {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 48.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(80.dp)
                                        .neuFlat(cornerRadius = 40.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = null,
                                        tint = CuratorPrimary.copy(alpha = 0.5f),
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(24.dp))
                                Text(
                                    "No tasks yet",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = CuratorOnSurface
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    "Tap + to add your first intention",
                                    fontSize = 14.sp,
                                    color = CuratorOnSurface.copy(alpha = 0.5f)
                                )
                            }
                        }
                    } else {
                        // Today's Tasks
                        if (state.todayTasks.isNotEmpty()) {
                            item {
                                Box(modifier = Modifier.neuFlat(cornerRadius = 24.dp)) {
                                    Column {
                                        TaskSectionHeader(
                                            title = "Today's Tasks",
                                            actionText = "Today"
                                        )
                                        Column(
                                            modifier = Modifier.padding(horizontal = 8.dp).padding(bottom = 8.dp),
                                            verticalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            state.todayTasks.forEach { task ->
                                                TaskCard(
                                                    task = task,
                                                    onClick = { onEvent(TaskListUiEvent.NavigateToEdit(task.id)) },
                                                    onToggleCompletion = { onEvent(TaskListUiEvent.ToggleTaskCompletion(task.id)) }
                                                )
                                            }
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(32.dp))
                            }
                        }

                        // Upcoming Tasks
                        if (state.upcomingTasks.isNotEmpty() || state.completedTasks.isNotEmpty()) {
                            val combinedUpcoming = state.upcomingTasks + state.completedTasks
                            item {
                                Box(modifier = Modifier.neuFlat(cornerRadius = 24.dp)) {
                                    Column {
                                        TaskSectionHeader(
                                            title = "Upcoming",
                                            actionText = "View All"
                                        )
                                        Column(
                                            modifier = Modifier.padding(horizontal = 8.dp).padding(bottom = 8.dp),
                                            verticalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            combinedUpcoming.take(3).forEach { task ->
                                                TaskCard(
                                                    task = task,
                                                    onClick = { onEvent(TaskListUiEvent.NavigateToEdit(task.id)) },
                                                    onToggleCompletion = { onEvent(TaskListUiEvent.ToggleTaskCompletion(task.id)) }
                                                )
                                            }
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(32.dp))
                            }
                        }

                        item {
                            FocusFlowSection()
                            Spacer(modifier = Modifier.height(32.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FocusFlowSection() {
    Box(modifier = Modifier.neuFlat(cornerRadius = 24.dp)) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "FOCUS FLOW",
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.4.sp,
                color = CuratorOnSurface.copy(alpha = 0.4f),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
            )

            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                FocusFlowItem(
                    icon = Icons.Default.AutoAwesome,
                    title = "Review Notes",
                    duration = "10 MIN",
                    tint = CuratorPrimary,
                    modifier = Modifier.weight(1f)
                )
                FocusFlowItem(
                    icon = Icons.Default.InvertColors,
                    title = "Deep Work",
                    duration = "45 MIN",
                    tint = CuratorAccent,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun FocusFlowItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    duration: String,
    tint: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .neuConvex(cornerRadius = 22.dp)
            .clickable {}
            .padding(horizontal = 12.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .neuFlat(cornerRadius = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(24.dp))
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = title.uppercase(),
            fontSize = 10.sp,
            fontWeight = FontWeight.Black,
            color = CuratorOnSurface,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = duration,
            fontSize = 9.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 1.4.sp,
            color = tint
        )
    }
}
