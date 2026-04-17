package com.techqquantum.tandem.calendar.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.techqquantum.tandem.calendar.model.CalendarTask
import com.techqquantum.tandem.ui.components.NeuButton

@Composable
fun DayAgendaSidebar(
    dateTitle: String,
    tasks: List<CalendarTask>,
    onAddTask: () -> Unit,
    onToggleTask: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxHeight()) {
        
        // Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp).padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Column {
                Text(
                    text = "Today's Intentions",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = dateTitle.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            NeuButton(
                onClick = onAddTask,
                shape = RoundedCornerShape(100.dp)
            ) {
                Text(
                    text = "ADD TASK",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Black,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                )
            }
        }

        // List View / Empty State
        if (tasks.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentAlignment = Alignment.Center
            ) {
                // Placeholder illustration or text for empty state
                Text(
                    text = "No intentions set for this day.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                contentPadding = PaddingValues(bottom = 64.dp)
            ) {
                items(tasks, key = { it.id }) { task ->
                    TaskCard(
                        task = task,
                        onToggleCompletion = { onToggleTask(task.id) }
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun DayAgendaSidebarPreview() {
    Box(modifier = Modifier.width(384.dp).background(com.techqquantum.tandem.ui.CuratorBase).padding(32.dp)) {
        DayAgendaSidebar(
            dateTitle = "Wednesday, Sep 4",
            tasks = listOf(
                com.techqquantum.tandem.calendar.model.CalendarTask(
                    id = "1", title = "Editorial Design Review", description = "Review the new curation framework layouts.", 
                    timeString = "09:30 AM", priority = com.techqquantum.tandem.calendar.model.TaskPriority.HIGH, isCompleted = false
                ),
                 com.techqquantum.tandem.calendar.model.CalendarTask(
                    id = "2", title = "Morning Coffee Ritual", description = "Savor the transition into the workday.", 
                    timeString = "08:00 AM", priority = com.techqquantum.tandem.calendar.model.TaskPriority.NONE, isCompleted = true
                )
            ),
            onAddTask = {},
            onToggleTask = {}
        )
    }
}
