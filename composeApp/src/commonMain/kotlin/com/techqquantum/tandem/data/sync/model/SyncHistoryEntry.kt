package com.techqquantum.tandem.data.sync.model

enum class SyncStatus { 
    SUCCESS, 
    BACKUP, 
    FAILED 
}

data class SyncHistoryEntry(
    val id: String,
    val title: String,
    val description: String,
    val timestamp: String,
    val status: SyncStatus,
    val iconName: String = ""
)
