package com.techqquantum.tandem.di

import com.techqquantum.tandem.calendar.CalendarViewModel
import com.techqquantum.tandem.calendar.data.CalendarRepository
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val calendarModule = module {
    single { CalendarRepository() }
    viewModelOf(::CalendarViewModel)
}
