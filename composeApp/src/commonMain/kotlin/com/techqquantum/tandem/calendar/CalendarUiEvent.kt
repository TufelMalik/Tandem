package com.techqquantum.tandem.calendar

import com.techqquantum.tandem.calendar.model.CalendarViewMode
import kotlinx.datetime.LocalDate

sealed interface CalendarUiEvent {
    data class DaySelected(val date: LocalDate) : CalendarUiEvent
    data object NextMonth : CalendarUiEvent
    data object PreviousMonth : CalendarUiEvent
    data class ViewModeChanged(val mode: CalendarViewMode) : CalendarUiEvent
    data class TaskToggled(val taskId: String) : CalendarUiEvent
    data object AddTaskClicked : CalendarUiEvent
    data class TaskClicked(val taskId: String) : CalendarUiEvent
    data object RetryClicked : CalendarUiEvent
}
