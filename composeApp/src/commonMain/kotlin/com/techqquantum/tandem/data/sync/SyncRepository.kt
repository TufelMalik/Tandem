package com.techqquantum.tandem.data.sync

import com.techqquantum.tandem.data.sync.model.SyncHistoryEntry
import com.techqquantum.tandem.data.sync.model.SyncStatus
import kotlinx.coroutines.delay

class SyncRepository {

    // Sample data to simulate DB/API
    private val sampleHistory = listOf(
        SyncHistoryEntry(
            id = "1", 
            title = "iCal Integration", 
            description = "12 items updated successfully", 
            timestamp = "14:02 PM", 
            status = SyncStatus.SUCCESS, 
            iconName = "cloud_done"
        ),
        SyncHistoryEntry(
            id = "2", 
            title = "CSV Manifest", 
            description = "Full library export archive", 
            timestamp = "YESTERDAY", 
            status = SyncStatus.BACKUP, 
            iconName = "backup"
        ),
        SyncHistoryEntry(
            id = "3", 
            title = "JSON Sync", 
            description = "Connection timed out", 
            timestamp = "OCT 12", 
            status = SyncStatus.FAILED, 
            iconName = "sync_disabled"
        )
    )

    suspend fun getSyncHistory(): Result<List<SyncHistoryEntry>> {
        // Simulating network/DB delay
        delay(1500)
        return Result.success(sampleHistory)
    }

    suspend fun triggerImport(): Result<Unit> {
        delay(1000)
        return Result.success(Unit)
    }

    suspend fun triggerExport(): Result<Unit> {
        delay(2000)
        return Result.success(Unit)
    }
}
