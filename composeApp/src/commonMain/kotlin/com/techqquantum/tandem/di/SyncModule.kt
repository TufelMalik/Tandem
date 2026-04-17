package com.techqquantum.tandem.di

import com.techqquantum.tandem.data.sync.SyncRepository
import com.techqquantum.tandem.ui.sync.SyncViewModel
import org.koin.compose.viewmodel.dsl.viewModelOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val syncModule = module {
    singleOf(::SyncRepository)
    viewModelOf(::SyncViewModel)
}
