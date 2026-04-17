package com.techqquantum.tandem.calendar

import com.techqquantum.tandem.calendar.model.CalendarDay
import com.techqquantum.tandem.calendar.model.CalendarTask
import com.techqquantum.tandem.calendar.model.CalendarViewMode
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn

// Placeholder YearMonth equivalent class since kotlinx-datetime doesn't have YearMonth natively
data class YearMonth(val year: Int, val monthNumber: Int) {
    companion object {
        fun now(): YearMonth {
            val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
            return YearMonth(today.year, today.monthNumber)
        }
    }
}

val YearMonth.month: kotlinx.datetime.Month
    get() = kotlinx.datetime.Month(monthNumber)

data class CalendarUiState(
    val currentMonth: YearMonth = YearMonth.now(),
    val selectedDate: LocalDate = Clock.System.todayIn(TimeZone.currentSystemDefault()),
    val calendarDays: List<CalendarDay> = emptyList(),
    val tasksForSelectedDay: List<CalendarTask> = emptyList(),
    val viewMode: CalendarViewMode = CalendarViewMode.MONTH,
    val isLoading: Boolean = false,
    val error: String? = null
)
