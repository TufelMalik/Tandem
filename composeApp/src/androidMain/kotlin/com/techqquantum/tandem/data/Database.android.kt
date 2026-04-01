package com.techqquantum.tandem.data

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

private lateinit var applicationContext: Context

fun setContext(context: Context) {
    applicationContext = context
}

actual fun getDatabaseBuilder(): RoomDatabase.Builder<TaskDatabase> {
    val dbFile = applicationContext.getDatabasePath("tandem.db")
    return Room.databaseBuilder<TaskDatabase>(
        context = applicationContext,
        name = dbFile.absolutePath
    )
}
