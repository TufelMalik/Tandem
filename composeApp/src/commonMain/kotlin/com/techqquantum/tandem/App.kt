package com.techqquantum.tandem

import androidx.compose.runtime.Composable
import com.techqquantum.tandem.di.syncModule
import com.techqquantum.tandem.di.calendarModule
import com.techqquantum.tandem.ui.task.di.taskModule
import com.techqquantum.tandem.ui.TandemTheme
import com.techqquantum.tandem.ui.home.HomeScreen
import org.koin.compose.KoinApplication

@Composable
fun App() {
    TandemTheme {
        KoinApplication(application = {
            modules(syncModule, calendarModule, taskModule)
        }) {
            HomeScreen()
        }
    }
}
