package com.techqquantum.tandem

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.techqquantum.tandem.data.TaskDatabase
import com.techqquantum.tandem.data.TaskRepository
import com.techqquantum.tandem.data.getDatabaseBuilder
import com.techqquantum.tandem.data.getRoomDatabase
import com.techqquantum.tandem.ui.TandemApp
import com.techqquantum.tandem.ui.TandemTheme
import com.techqquantum.tandem.ui.TaskViewModel

@Composable
fun App() {
    val database = remember {
        val builder = getDatabaseBuilder()
        getRoomDatabase(builder)
    }
    val repository = remember { TaskRepository(database.taskDao()) }
    val viewModel: TaskViewModel = viewModel { TaskViewModel(repository) }

    TandemTheme {
        TandemApp(viewModel)
    }
}
