package com.techqquantum.tandem.calendar.data

import androidx.compose.ui.graphics.Color
import com.techqquantum.tandem.calendar.YearMonth
import com.techqquantum.tandem.calendar.model.CalendarDay
import com.techqquantum.tandem.calendar.model.CalendarTask
import com.techqquantum.tandem.calendar.model.EventIndicator
import com.techqquantum.tandem.calendar.model.TaskPriority
import kotlinx.datetime.*

class CalendarRepository {

    private val tasks = mutableListOf<CalendarTask>(
        CalendarTask(
            id = "1",
            title = "Editorial Design Review",
            description = "Review the new curation framework layouts.",
            timeString = "09:30 AM",
            priority = TaskPriority.HIGH,
            isCompleted = false
        ),
        CalendarTask(
            id = "2",
            title = "Morning Coffee Ritual",
            description = "Savor the transition into the workday.",
            timeString = "08:00 AM",
            priority = TaskPriority.NONE,
            isCompleted = true
        ),
        CalendarTask(
            id = "3",
            title = "Sync with Curator Team",
            description = "Weekly alignment on digital art acquisitions.",
            timeString = "02:00 PM",
            priority = TaskPriority.NONE,
            isCompleted = false
        )
    )

    fun getCalendarDays(yearMonth: YearMonth, selectedDate: LocalDate): Result<List<CalendarDay>> {
        return runCatching {
            val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
            val firstDayOfMonth = LocalDate(yearMonth.year, yearMonth.monthNumber, 1)
            
            // Standard multiplatform date math to get days in month
            // We use standard logic to find end of month
            val nextMonth = if (firstDayOfMonth.monthNumber == 12) {
                LocalDate(firstDayOfMonth.year + 1, 1, 1)
            } else {
                LocalDate(firstDayOfMonth.year, firstDayOfMonth.monthNumber + 1, 1)
            }
            val daysInMonth = firstDayOfMonth.until(nextMonth, DateTimeUnit.DAY)

            val days = mutableListOf<CalendarDay>()
            
            // Prepend previous month days (Sunday to start of month padding)
            val firstDayOfWeek = firstDayOfMonth.dayOfWeek.isoDayNumber // 1 = Monday, 7 = Sunday
            // Adjust to Sunday = 0
            val offset = if (firstDayOfWeek == 7) 0 else firstDayOfWeek
            
            for (i in 0 until offset) {
                days.add(
                    CalendarDay(
                        date = firstDayOfMonth.minus(offset - i, DateTimeUnit.DAY),
                        isCurrentMonth = false,
                        isToday = false,
                        isSelected = false,
                        eventIndicators = emptyList()
                    )
                )
            }

            // Current month days
            for (i in 1..daysInMonth) {
                val date = LocalDate(firstDayOfMonth.year, firstDayOfMonth.monthNumber, i)
                days.add(
                    CalendarDay(
                        date = date,
                        isCurrentMonth = true,
                        isToday = date == today,
                        isSelected = date == selectedDate,
                        eventIndicators = if (i % 5 == 0) listOf(EventIndicator(Color(0xFF24187C))) else emptyList(),
                        label = if (i == 8) "Focus Day" else null
                    )
                )
            }

            // Append next month days to complete grid (usually 42 cells = 6 weeks)
            val trailingDays = 42 - days.size
            val lastDayOfMonth = firstDayOfMonth.plus(daysInMonth - 1, DateTimeUnit.DAY)
            for (i in 1..trailingDays) {
                days.add(
                    CalendarDay(
                        date = lastDayOfMonth.plus(i, DateTimeUnit.DAY),
                        isCurrentMonth = false,
                        isToday = false,
                        isSelected = false,
                        eventIndicators = emptyList()
                    )
                )
            }

            days
        }
    }

    fun getTasksForDate(date: LocalDate): Result<List<CalendarTask>> {
        // Return dummy data for any selected date
        return Result.success(tasks.toList())
    }

    fun toggleTaskCompletion(taskId: String): Result<CalendarTask> {
        return runCatching {
            val index = tasks.indexOfFirst { it.id == taskId }
            if (index == -1) throw Exception("Task not found")
            val task = tasks[index]
            val updatedTask = task.copy(isCompleted = !task.isCompleted)
            tasks[index] = updatedTask
            updatedTask
        }
    }
}
