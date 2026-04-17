package com.techqquantum.tandem.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techqquantum.tandem.calendar.data.CalendarRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.plus
import kotlinx.datetime.minus

class CalendarViewModel(
    private val repository: CalendarRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CalendarUiState())
    val state: StateFlow<CalendarUiState> = _state.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        val currentState = _state.value
        loadMonthData(currentState.currentMonth, currentState.selectedDate)
        loadTasksForDate(currentState.selectedDate)
    }

    private fun loadMonthData(yearMonth: YearMonth, selectedDate: LocalDate) {
        _state.update { it.copy(isLoading = true, error = null) }
        
        repository.getCalendarDays(yearMonth, selectedDate)
            .onSuccess { days ->
                _state.update { 
                    it.copy(
                        calendarDays = days,
                        currentMonth = yearMonth,
                        isLoading = false
                    ) 
                }
            }
            .onFailure { error ->
                _state.update { 
                    it.copy(
                        isLoading = false,
                        error = error.message ?: "Failed to load calendar days"
                    ) 
                }
            }
    }

    private fun loadTasksForDate(date: LocalDate) {
        repository.getTasksForDate(date)
            .onSuccess { tasks ->
                _state.update {
                    it.copy(tasksForSelectedDay = tasks)
                }
            }
            .onFailure { error ->
                _state.update {
                    it.copy(error = error.message ?: "Failed to load tasks")
                }
            }
    }

    fun onEvent(event: CalendarUiEvent) {
        when (event) {
            is CalendarUiEvent.DaySelected -> {
                _state.update { it.copy(selectedDate = event.date) }
                // Re-load grid to update selection highlights
                loadMonthData(_state.value.currentMonth, event.date)
                loadTasksForDate(event.date)
            }
            is CalendarUiEvent.NextMonth -> {
                val current = _state.value.currentMonth
                val nextMonth = if (current.monthNumber == 12) {
                    YearMonth(current.year + 1, 1)
                } else {
                    YearMonth(current.year, current.monthNumber + 1)
                }
                loadMonthData(nextMonth, _state.value.selectedDate)
            }
            is CalendarUiEvent.PreviousMonth -> {
                val current = _state.value.currentMonth
                val prevMonth = if (current.monthNumber == 1) {
                    YearMonth(current.year - 1, 12)
                } else {
                    YearMonth(current.year, current.monthNumber - 1)
                }
                loadMonthData(prevMonth, _state.value.selectedDate)
            }
            is CalendarUiEvent.ViewModeChanged -> {
                _state.update { it.copy(viewMode = event.mode) }
            }
            is CalendarUiEvent.TaskToggled -> {
                viewModelScope.launch {
                    repository.toggleTaskCompletion(event.taskId)
                        .onSuccess {
                            loadTasksForDate(_state.value.selectedDate)
                        }
                        .onFailure { err ->
                            _state.update { it.copy(error = err.message ?: "Failed to toggle task") }
                        }
                }
            }
            is CalendarUiEvent.AddTaskClicked -> {
                // Normally emit a one-time navigation event here using Channels
                // For now, it's handled by compose route navigation
            }
            is CalendarUiEvent.TaskClicked -> {
                // Handle task click
            }
            is CalendarUiEvent.RetryClicked -> {
                loadData()
            }
        }
    }
}
