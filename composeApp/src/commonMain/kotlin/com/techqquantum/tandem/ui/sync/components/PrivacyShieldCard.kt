package com.techqquantum.tandem.ui.sync.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.ui.components.neumorphicInset
import com.techqquantum.tandem.ui.sync.SyncColors

@Composable
fun PrivacyShieldCard(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .neumorphicInset(cornerRadius = 40.dp, surfaceColor = MaterialTheme.colorScheme.surface)
            .padding(32.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = "Privacy Shield",
                tint = SyncColors.Tertiary,
                modifier = Modifier.size(18.dp)
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Text(
                text = "PRIVACY SHIELD",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.65.sp
                ),
                color = SyncColors.Tertiary
            )
        }
        
        Text(
            text = "Your data is curated locally. Exporting creates an encrypted package only readable by compatible Curator frameworks.",
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 14.sp
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
            lineHeight = 22.sp
        )
    }
}

@Preview
@Composable
private fun PrivacyShieldCardPreview() {
    MaterialTheme {
        PrivacyShieldCard(modifier = Modifier.padding(16.dp))
    }
}
