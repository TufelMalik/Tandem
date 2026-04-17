package com.techqquantum.tandem.calendar.model

import androidx.compose.ui.graphics.Color
import kotlinx.datetime.LocalDate

data class CalendarDay(
    val date: LocalDate,
    val isCurrentMonth: Boolean,
    val isToday: Boolean,
    val isSelected: Boolean,
    val eventIndicators: List<EventIndicator>,
    val label: String? = null // e.g. "Focus Day"
)

data class EventIndicator(
    val color: Color
)

enum class TaskPriority {
    HIGH, MEDIUM, LOW, NONE
}

data class Assignee(
    val id: String,
    val name: String,
    val avatarUrl: String?
)

data class CalendarTask(
    val id: String,
    val title: String,
    val description: String,
    val timeString: String, // Keep as String for UI display initially
    val priority: TaskPriority,
    val isCompleted: Boolean,
    val assignees: List<Assignee> = emptyList()
)

enum class CalendarViewMode {
    MONTH, WEEK
}
