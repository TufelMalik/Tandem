package com.techqquantum.tandem.ui.task.di

import com.techqquantum.tandem.ui.task.data.TaskRepository
import com.techqquantum.tandem.ui.task.viewmodel.TaskFormViewModel
import com.techqquantum.tandem.ui.task.viewmodel.TaskListViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val taskModule = module {
    singleOf(::TaskRepository)
    viewModelOf(::TaskListViewModel)
    viewModelOf(::TaskFormViewModel)
}
