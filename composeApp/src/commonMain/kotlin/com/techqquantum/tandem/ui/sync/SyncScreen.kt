package com.techqquantum.tandem.ui.sync

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.data.sync.model.SyncHistoryEntry
import com.techqquantum.tandem.data.sync.model.SyncStatus
import com.techqquantum.tandem.ui.sync.components.PrivacyShieldCard
import com.techqquantum.tandem.ui.sync.components.SyncActionButton
import com.techqquantum.tandem.ui.sync.components.SyncActionType
import com.techqquantum.tandem.ui.sync.components.SyncHeaderSection
import com.techqquantum.tandem.ui.sync.components.SyncHistoryItem
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun SyncScreen(
    state: SyncUiState,
    onEvent: (SyncUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    if (state.isLoading) {
        LoadingState(modifier)
        return
    }

    if (state.error != null) {
        ErrorState(
            errorMessage = state.error,
            onRetry = { onEvent(SyncUiEvent.OnRetry) },
            modifier = modifier
        )
        return
    }

    ContentState(state = state, onEvent = onEvent, modifier = modifier)
}

@Composable
private fun LoadingState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = SyncColors.Indigo600)
    }
}

@Composable
private fun ErrorState(
    errorMessage: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
    ) {
        Text(text = "Failed to load sync history", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = errorMessage, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Retry",
            style = MaterialTheme.typography.labelLarge,
            color = SyncColors.Indigo600,
            modifier = Modifier
                .clickable { onRetry() }
                .padding(16.dp)
        )
    }
}

@Composable
private fun ContentState(
    state: SyncUiState,
    onEvent: (SyncUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface)) {
        SyncTopBar()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
        Spacer(modifier = Modifier.height(20.dp))

        SyncHeaderSection()

        // Action Buttons
        Column(
            modifier = Modifier.padding(bottom = 56.dp) // mb-14
        ) {
            SyncActionButton(
                type = SyncActionType.IMPORT,
                onClick = { onEvent(SyncUiEvent.OnImportClicked) }
            )
            
            Spacer(modifier = Modifier.height(40.dp)) // gap-10
            
            SyncActionButton(
                type = SyncActionType.EXPORT,
                onClick = { onEvent(SyncUiEvent.OnExportClicked) }
            )
        }

        // Recent Syncs Section
        Column(
            modifier = Modifier.padding(bottom = 56.dp) // mt-12 equivalent spacing before and inside
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp), // mb-8
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
            ) {
                Text(
                    text = "RECENT SYNCS",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.2.sp // tracking-[0.2em]
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )

                Text(
                    text = "View Log",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    color = SyncColors.Indigo600,
                    modifier = Modifier.clickable { onEvent(SyncUiEvent.OnViewLogClicked) }
                )
            }

            if (state.syncHistory.isEmpty()) {
                Text(
                    text = "No sync history yet",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                    modifier = Modifier.padding(vertical = 24.dp)
                )
            } else {
                Column {
                    state.syncHistory.forEachIndexed { index, entry ->
                        SyncHistoryItem(
                            title = entry.title,
                            timestamp = entry.timestamp,
                            description = entry.description,
                            status = entry.status,
                            modifier = Modifier.clickable { onEvent(SyncUiEvent.OnSyncItemClicked(entry.id)) }
                        )
                        if (index < state.syncHistory.lastIndex) {
                            Spacer(modifier = Modifier.height(24.dp)) // space-y-6 equivalent
                        }
                    }
                }
            }
        }

        PrivacyShieldCard()
        
        Spacer(modifier = Modifier.height(120.dp)) // Bottom clearance for nav bar mb-32 etc
        }
    }
}

@Composable
private fun SyncTopBar() {
    Surface(color = MaterialTheme.colorScheme.surface.copy(alpha = 0.82f), tonalElevation = 0.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh, androidx.compose.foundation.shape.RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Menu",
                        tint = SyncColors.Indigo950
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Digital Curator",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = SyncColors.Indigo950
                )
            }

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(MaterialTheme.colorScheme.surfaceContainerLow, CircleShape)
            )
        }
    }
}

@Preview
@Composable
private fun SyncScreenPreview() {
    val sampleHistory = listOf(
        SyncHistoryEntry("1", "iCal Integration", "12 items updated successfully", "14:02 PM", SyncStatus.SUCCESS, "cloud_done"),
        SyncHistoryEntry("2", "CSV Manifest", "Full library export archive", "YESTERDAY", SyncStatus.BACKUP, "backup"),
        SyncHistoryEntry("3", "JSON Sync", "Connection timed out", "OCT 12", SyncStatus.FAILED, "sync_disabled")
    )
    MaterialTheme {
        SyncScreen(
            state = SyncUiState(isLoading = false, error = null, syncHistory = sampleHistory),
            onEvent = {}
        )
    }
}

@Preview
@Composable
private fun SyncScreenLoadingPreview() {
    MaterialTheme {
        SyncScreen(
            state = SyncUiState(isLoading = true),
            onEvent = {}
        )
    }
}

@Preview
@Composable
private fun SyncScreenErrorPreview() {
    MaterialTheme {
        SyncScreen(
            state = SyncUiState(isLoading = false, error = "Network unavailable"),
            onEvent = {}
        )
    }
}

@Preview
@Composable
private fun SyncScreenEmptyPreview() {
    MaterialTheme {
        SyncScreen(
            state = SyncUiState(isLoading = false, error = null, syncHistory = emptyList()),
            onEvent = {}
        )
    }
}
