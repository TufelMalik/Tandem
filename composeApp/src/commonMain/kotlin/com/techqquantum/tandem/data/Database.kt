package com.techqquantum.tandem.data

import androidx.room.RoomDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO

fun getRoomDatabase(
    builder: RoomDatabase.Builder<TaskDatabase>
): TaskDatabase {
    return builder
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
}
