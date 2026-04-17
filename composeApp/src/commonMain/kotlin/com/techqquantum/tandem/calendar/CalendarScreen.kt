package com.techqquantum.tandem.calendar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.techqquantum.tandem.calendar.components.CalendarGrid
import com.techqquantum.tandem.calendar.components.CalendarHeaderDesktop
import com.techqquantum.tandem.calendar.components.CalendarNavigationRowMobile
import com.techqquantum.tandem.calendar.components.DayAgendaSidebar
import com.techqquantum.tandem.calendar.model.CalendarViewMode
import com.techqquantum.tandem.ui.CuratorBase

@Composable
fun CalendarScreen(
    state: CalendarUiState,
    onEvent: (CalendarUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        if (maxWidth > 840.dp) {
            CalendarScreenDesktop(state, onEvent)
        } else {
            CalendarScreenMobile(state, onEvent)
        }
    }
}

@Composable
private fun CalendarScreenDesktop(state: CalendarUiState, onEvent: (CalendarUiEvent) -> Unit) {
    Scaffold(
        containerColor = CuratorBase,
    ) { paddingValues ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 64.dp, vertical = 40.dp),
            horizontalArrangement = Arrangement.spacedBy(48.dp)
        ) {
            // Left Pane: Header and Grid
            Column(modifier = Modifier.weight(1f)) {
                CalendarHeaderDesktop(
                    monthName = "${state.currentMonth.month.name.lowercase().replaceFirstChar { it.uppercase() }}",
                    subtitle = "THE DIGITAL CURATOR / ${state.currentMonth.year}",
                    isMonthView = state.viewMode == CalendarViewMode.MONTH,
                    onViewModeToggle = { isMonth ->
                        onEvent(CalendarUiEvent.ViewModeChanged(if(isMonth) CalendarViewMode.MONTH else CalendarViewMode.WEEK))
                    },
                    modifier = Modifier.padding(bottom = 40.dp)
                )

                CalendarGrid(
                    days = state.calendarDays,
                    onDaySelected = { onEvent(CalendarUiEvent.DaySelected(it.date)) },
                    isDesktop = true
                )
            }

            // Right Pane: Agenda Sidebar
            Box(modifier = Modifier.width(384.dp)) {
                DayAgendaSidebar(
                    dateTitle = "${state.selectedDate.dayOfWeek.name.lowercase().replaceFirstChar { it.uppercase() }}, ${state.selectedDate.month.name.take(3)} ${state.selectedDate.dayOfMonth}",
                    tasks = state.tasksForSelectedDay,
                    onAddTask = { onEvent(CalendarUiEvent.AddTaskClicked) },
                    onToggleTask = { onEvent(CalendarUiEvent.TaskToggled(it)) }
                )
            }
        }
    }
}

@Composable
private fun CalendarScreenMobile(state: CalendarUiState, onEvent: (CalendarUiEvent) -> Unit) {
    Scaffold(
        containerColor = CuratorBase,
        floatingActionButton = {
            com.techqquantum.tandem.ui.components.NeuButton(
                onClick = { onEvent(CalendarUiEvent.AddTaskClicked) },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.size(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Task",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                com.techqquantum.tandem.ui.components.NeuButton(
                    onClick = {},
                    modifier = Modifier.size(48.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Menu",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                Text(
                    text = "Intentions",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.primary
                )
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .padding(4.dp)
                ) {
                    com.techqquantum.tandem.ui.components.NeuCard(
                        modifier = Modifier.fillMaxSize(),
                        shape = RoundedCornerShape(16.dp)
                    ) {}
                }
            }

            // Calendar Card Content
            com.techqquantum.tandem.ui.components.NeuCard(
                modifier = Modifier.fillMaxWidth().padding(bottom = 40.dp),
                shape = RoundedCornerShape(40.dp)
            ) {
                Column(modifier = Modifier.padding(32.dp)) {
                    CalendarNavigationRowMobile(
                        monthTitle = "${state.currentMonth.month.name.lowercase().replaceFirstChar { it.uppercase() }} ${state.currentMonth.year}",
                        subtitle = "AUTUMN SEASON",
                        onPreviousMonth = { onEvent(CalendarUiEvent.PreviousMonth) },
                        onNextMonth = { onEvent(CalendarUiEvent.NextMonth) },
                        modifier = Modifier.padding(bottom = 32.dp)
                    )

                    CalendarGrid(
                        days = state.calendarDays,
                        onDaySelected = { onEvent(CalendarUiEvent.DaySelected(it.date)) },
                        isDesktop = false
                    )
                }
            }

            // Agenda Section
            DayAgendaSidebar(
                dateTitle = "${state.selectedDate.dayOfWeek.name.lowercase().replaceFirstChar { it.uppercase() }}, ${state.selectedDate.month.name.take(3)} ${state.selectedDate.dayOfMonth}",
                tasks = state.tasksForSelectedDay,
                onAddTask = { onEvent(CalendarUiEvent.AddTaskClicked) },
                onToggleTask = { onEvent(CalendarUiEvent.TaskToggled(it)) },
                modifier = Modifier.heightIn(min = 400.dp) // Minimum height so it's visible, though it scrolls with parent
            )
            
            // Bottom spacing for FAB and Nav
            Spacer(modifier = Modifier.height(120.dp))
        }
    }
}
