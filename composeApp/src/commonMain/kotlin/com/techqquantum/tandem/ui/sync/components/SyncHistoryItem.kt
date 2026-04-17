package com.techqquantum.tandem.ui.sync.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.data.sync.model.SyncStatus
import com.techqquantum.tandem.ui.sync.SyncColors
import com.techqquantum.tandem.ui.components.neumorphicFlat
import com.techqquantum.tandem.ui.components.neumorphicInset


@Composable
fun SyncHistoryItem(
    title: String,
    timestamp: String,
    description: String,
    status: SyncStatus,
    modifier: Modifier = Modifier
) {
    val alphaValue = if (status == SyncStatus.FAILED) 0.6f else 1.0f
    
    val iconVector = when (status) {
        SyncStatus.SUCCESS -> Icons.Default.Done
        SyncStatus.BACKUP -> Icons.Default.Refresh
        SyncStatus.FAILED -> Icons.Default.Clear
    }
    
    val iconColor = when (status) {
        SyncStatus.SUCCESS -> SyncColors.Indigo600
        SyncStatus.BACKUP -> SyncColors.Secondary
        SyncStatus.FAILED -> SyncColors.Slate400
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .alpha(alphaValue)
            .neumorphicFlat(cornerRadius = 32.dp, surfaceColor = MaterialTheme.colorScheme.surface)
            .padding(24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .neumorphicInset(cornerRadius = 16.dp, surfaceColor = MaterialTheme.colorScheme.surface),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = iconVector,
                contentDescription = status.name,
                tint = iconColor,
                modifier = Modifier.size(24.dp)
            )
        }
        
        Spacer(modifier = Modifier.width(20.dp))
        
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    color = SyncColors.Indigo950,
                    modifier = Modifier.weight(1f)
                )
                
                Text(
                    text = timestamp.uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black
                    ),
                    color = SyncColors.Slate400
                )
            }
            
            Spacer(modifier = Modifier.height(2.dp))
            
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 12.sp
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
            )
        }
    }
}

@Preview
@Composable
private fun PreviewSyncHistorySuccess() {
    MaterialTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            SyncHistoryItem(
                title = "iCal Integration",
                timestamp = "14:02 PM",
                description = "12 items updated successfully",
                status = SyncStatus.SUCCESS
            )
        }
    }
}

@Preview
@Composable
private fun PreviewSyncHistoryBackup() {
    MaterialTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            SyncHistoryItem(
                title = "CSV Manifest",
                timestamp = "YESTERDAY",
                description = "Full library export archive",
                status = SyncStatus.BACKUP
            )
        }
    }
}

@Preview
@Composable
private fun PreviewSyncHistoryFailed() {
    MaterialTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            SyncHistoryItem(
                title = "JSON Sync",
                timestamp = "OCT 12",
                description = "Connection timed out",
                status = SyncStatus.FAILED
            )
        }
    }
}
