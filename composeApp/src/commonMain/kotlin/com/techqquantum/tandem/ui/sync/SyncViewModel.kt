package com.techqquantum.tandem.ui.sync

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techqquantum.tandem.data.sync.SyncRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SyncViewModel(
    private val repository: SyncRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SyncUiState())
    val uiState: StateFlow<SyncUiState> = _uiState.asStateFlow()

    init {
        loadSyncHistory()
    }

    fun onEvent(event: SyncUiEvent) {
        when (event) {
            is SyncUiEvent.OnImportClicked -> {
                println("SyncViewModel: Import clicked")
                triggerImport()
            }
            is SyncUiEvent.OnExportClicked -> {
                println("SyncViewModel: Export clicked")
                triggerExport()
            }
            is SyncUiEvent.OnRetry -> {
                println("SyncViewModel: Retry clicked")
                loadSyncHistory()
            }
            is SyncUiEvent.OnViewLogClicked -> {
                println("SyncViewModel: View Log clicked")
                // Handle view log navigation
            }
            is SyncUiEvent.OnSyncItemClicked -> {
                println("SyncViewModel: Sync Item clicked - \${event.entryId}")
                // Handle item click
            }
        }
    }

    private fun loadSyncHistory() {
        _uiState.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            repository.getSyncHistory().fold(
                onSuccess = { history ->
                    _uiState.update { 
                        it.copy(
                            isLoading = false,
                            syncHistory = history
                        ) 
                    }
                },
                onFailure = { error ->
                    _uiState.update { 
                        it.copy(
                            isLoading = false,
                            error = error.message ?: "An unknown error occurred"
                        )
                    }
                }
            )
        }
    }

    private fun triggerImport() {
        viewModelScope.launch {
            repository.triggerImport()
            // reload history to reflect changes if necessary
            loadSyncHistory()
        }
    }

    private fun triggerExport() {
        viewModelScope.launch {
            repository.triggerExport()
            // reload history to reflect changes if necessary
            loadSyncHistory()
        }
    }
}
