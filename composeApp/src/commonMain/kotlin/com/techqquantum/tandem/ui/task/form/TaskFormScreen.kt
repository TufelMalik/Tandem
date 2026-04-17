package com.techqquantum.tandem.ui.task.form

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Label
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.ui.*
import com.techqquantum.tandem.ui.components.neuFlat
import com.techqquantum.tandem.ui.components.neuPressed
import com.techqquantum.tandem.ui.components.neuPrimaryButton
import com.techqquantum.tandem.ui.task.components.MetadataChip
import com.techqquantum.tandem.ui.task.components.PrioritySelector
import com.techqquantum.tandem.ui.task.components.StepItem
import com.techqquantum.tandem.ui.task.components.TaskSectionHeader
import com.techqquantum.tandem.ui.task.model.TaskFormUiEvent
import com.techqquantum.tandem.ui.task.model.TaskFormUiState

@Composable
fun TaskFormScreen(
    state: TaskFormUiState,
    onEvent: (TaskFormUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize().background(CuratorBase),
        containerColor = CuratorBase,
        topBar = {
            Surface(color = CuratorBase.copy(alpha = 0.9f), tonalElevation = 0.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .neuFlat(cornerRadius = 16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu",
                            tint = CuratorOnSurface,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Text(
                        text = "INTENTIONS",
                        fontWeight = FontWeight.Black,
                        fontSize = 20.sp,
                        letterSpacing = 0.5.sp,
                        color = CuratorOnSurface
                    )
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .neuFlat(cornerRadius = 24.dp)
                            .padding(2.dp)
                            .background(CuratorSurfaceContainer, CircleShape)
                    )
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp)
        ) {
            item {
                Text(
                    text = if (state.isEditMode) "Refine Your\nIntention" else "Create New\nIntention",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    lineHeight = 36.sp,
                    color = CuratorOnSurface
                )
                
                if (state.isEditMode) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "EDITING TASK #${state.taskId?.takeLast(4) ?: "..."}",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp,
                        color = CuratorOnSurface.copy(alpha = 0.5f)
                    )
                }
                
                Spacer(modifier = Modifier.height(32.dp))
            }

            // Title Input
            item {
                Text(
                    text = "TASK TITLE",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    color = CuratorOnSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(start = 8.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                BasicTextField(
                    value = state.title,
                    onValueChange = { onEvent(TaskFormUiEvent.UpdateTitle(it)) },
                    textStyle = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = CuratorPrimary
                    ),
                    cursorBrush = SolidColor(CuratorPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .neuPressed(cornerRadius = 16.dp)
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                    decorationBox = { innerTextField ->
                        if (state.title.isEmpty()) {
                            Text(
                                text = "What is your focus?",
                                color = CuratorOutlineVariant,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        innerTextField()
                    }
                )
                if (state.titleError != null) {
                    Text(
                        text = state.titleError,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Notes Input
            item {
                Text(
                    text = "NOTES & CONTEXT",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    color = CuratorOnSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(start = 8.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                BasicTextField(
                    value = state.description,
                    onValueChange = { onEvent(TaskFormUiEvent.UpdateDescription(it)) },
                    textStyle = TextStyle(
                        fontSize = 14.sp,
                        color = CuratorOnSurface.copy(alpha = 0.8f),
                        lineHeight = 20.sp
                    ),
                    cursorBrush = SolidColor(CuratorPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .neuPressed(cornerRadius = 16.dp)
                        .height(120.dp)
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                    decorationBox = { innerTextField ->
                        if (state.description.isEmpty()) {
                            Text(
                                text = "Add context...",
                                color = CuratorOutlineVariant,
                                fontSize = 14.sp
                            )
                        }
                        innerTextField()
                    }
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Chips: Date & Category
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "DUE DATE",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp,
                            color = CuratorOnSurface.copy(alpha = 0.6f),
                            modifier = Modifier.padding(start = 8.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        MetadataChip(
                            label = "Due Date",
                            value = "Oct 24, 4:00 PM",
                            icon = Icons.Default.CalendarToday,
                            onClick = { /* show date picker */ },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "CATEGORY",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp,
                            color = CuratorOnSurface.copy(alpha = 0.6f),
                            modifier = Modifier.padding(start = 8.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        MetadataChip(
                            label = "Category",
                            value = state.category.ifEmpty { "Editorial Strategy" },
                            icon = Icons.Default.Label,
                            onClick = { /* show category picker */ },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Priority
            item {
                Text(
                    text = "PRIORITY",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    color = CuratorOnSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(start = 8.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                PrioritySelector(
                    selectedPriority = state.priority,
                    onPrioritySelected = { onEvent(TaskFormUiEvent.UpdatePriority(it)) }
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Steps
            item {
                TaskSectionHeader(
                    title = "Execution Steps",
                    actionText = "+ Add Step",
                    onActionClick = { onEvent(TaskFormUiEvent.AddStep("New Step")) }, // Mocked new step entry
                    modifier = Modifier.padding(horizontal = 0.dp) // override padding for alignment
                )
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    state.steps.forEachIndexed { index, step ->
                        StepItem(
                            title = step.title,
                            isChecked = step.isCompleted,
                            onCheckedChange = { onEvent(TaskFormUiEvent.ToggleStep(index)) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                Spacer(modifier = Modifier.height(48.dp))
            }

            // Action Buttons
            item {
                Button(
                    onClick = { onEvent(TaskFormUiEvent.SaveTask) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .neuPrimaryButton(cornerRadius = 16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues()
                ) {
                    if (state.isSaving) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            "SAVING...",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 2.sp
                        )
                    } else {
                        Icon(imageVector = Icons.Default.Save, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            if (state.isEditMode) "SAVE INTENTION" else "CREATE INTENTION",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 2.sp
                        )
                    }
                }

                if (state.isEditMode) {
                    Spacer(modifier = Modifier.height(16.dp))
                    TextButton(
                        onClick = { onEvent(TaskFormUiEvent.DiscardChanges) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "DISCARD CHANGES",
                            color = MaterialTheme.colorScheme.error,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 3.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(64.dp))
            }
        }
    }
}
