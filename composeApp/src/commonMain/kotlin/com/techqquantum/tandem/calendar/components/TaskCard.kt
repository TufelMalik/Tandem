package com.techqquantum.tandem.calendar.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.techqquantum.tandem.calendar.model.CalendarTask
import com.techqquantum.tandem.calendar.model.TaskPriority
import com.techqquantum.tandem.ui.components.NeuButton
import com.techqquantum.tandem.ui.components.NeuCard
import com.techqquantum.tandem.ui.components.NeuPressed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.size
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun TaskCard(
    task: CalendarTask,
    onToggleCompletion: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (task.isCompleted) {
        NeuPressed(
            modifier = modifier.fillMaxWidth().alpha(0.6f),
            shape = RoundedCornerShape(32.dp)
        ) {
            TaskCardContent(task, onToggleCompletion)
        }
    } else {
        NeuCard(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(32.dp)
        ) {
            TaskCardContent(task, onToggleCompletion)
        }
    }
}

@Composable
private fun TaskCardContent(
    task: CalendarTask,
    onToggleCompletion: () -> Unit
) {
    Row(
        modifier = Modifier.padding(24.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.Top
    ) {
        // Checkbox area
        if (task.isCompleted) {
            NeuPressed(
                shape = CircleShape,
                modifier = Modifier.size(48.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize().padding(12.dp), contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Completed",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        } else {
            NeuButton(
                onClick = onToggleCompletion,
                shape = CircleShape,
                modifier = Modifier.size(48.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .border(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f), CircleShape)
                    )
                }
            }
        }

        // Details area
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (task.isCompleted) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                )
                
                if (task.priority == TaskPriority.HIGH) {
                    NeuPressed(
                        shape = RoundedCornerShape(16.dp),
                    ) {
                        Text(
                            text = "High",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFF7D54), // Accent color
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Text(
                text = task.description,
                style = MaterialTheme.typography.bodySmall,
                color = if (task.isCompleted) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f) else MaterialTheme.colorScheme.onSurfaceVariant,
                fontStyle = if (task.isCompleted) FontStyle.Italic else FontStyle.Normal,
                modifier = Modifier.padding(top = 8.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Time",
                        tint = if (task.isCompleted) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = task.timeString,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (task.isCompleted) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.primary
                    )
                }

                if (task.assignees.isNotEmpty()) {
                    Row(horizontalArrangement = Arrangement.spacedBy((-12).dp)) {
                        task.assignees.forEach { assignee ->
                            NeuButton(
                                onClick = {},
                                shape = CircleShape,
                                modifier = Modifier.size(32.dp)
                            ) {
                                Box(modifier = Modifier.fillMaxSize().padding(2.dp).clip(CircleShape).background(Color.Gray)) {
                                    // Normally we would use AsyncImage here, placeholder for now
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview
@Composable
fun TaskCardPreview() {
    Column(
        modifier = Modifier.background(com.techqquantum.tandem.ui.CuratorBase).padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TaskCard(
            task = com.techqquantum.tandem.calendar.model.CalendarTask(
                id = "1", title = "Editorial Design Review", description = "Review the new curation framework layouts.", 
                timeString = "09:30 AM", priority = com.techqquantum.tandem.calendar.model.TaskPriority.HIGH, isCompleted = false
            ),
            onToggleCompletion = {}
        )
        TaskCard(
            task = com.techqquantum.tandem.calendar.model.CalendarTask(
                id = "2", title = "Morning Coffee Ritual", description = "Savor the transition into the workday.", 
                timeString = "08:00 AM", priority = com.techqquantum.tandem.calendar.model.TaskPriority.NONE, isCompleted = true
            ),
            onToggleCompletion = {}
        )
    }
}
