package com.techqquantum.tandem.ui.sync

import com.techqquantum.tandem.data.sync.model.SyncHistoryEntry

data class SyncUiState(
    val isLoading: Boolean = true,
    val error: String? = null,
    val syncHistory: List<SyncHistoryEntry> = emptyList()
)

sealed interface SyncUiEvent {
    data object OnImportClicked : SyncUiEvent
    data object OnExportClicked : SyncUiEvent
    data object OnViewLogClicked : SyncUiEvent
    data object OnRetry : SyncUiEvent
    data class OnSyncItemClicked(val entryId: String) : SyncUiEvent
}
