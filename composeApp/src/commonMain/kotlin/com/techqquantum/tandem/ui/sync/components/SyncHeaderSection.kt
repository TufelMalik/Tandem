package com.techqquantum.tandem.ui.sync.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.ui.sync.SyncColors
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun SyncHeaderSection(
    categoryLabel: String = "DATA MANAGEMENT",
    title: String = "Import/Export",
    subtitle: String = "Synchronize your editorial intentions across platforms with tactile precision.",
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 40.dp) // mb-10
    ) {
        // Category Label
        Text(
            text = categoryLabel.uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 3.2.sp // tracking-[0.2em] or similar
            ),
            color = SyncColors.Indigo600,
            modifier = Modifier.padding(bottom = 8.dp) // mb-2
        )

        // Title
        Text(
            text = title,
            style = MaterialTheme.typography.displayMedium.copy(
                fontSize = 36.sp, // 4xl
                fontWeight = FontWeight.Black,
                letterSpacing = (-1).sp
            ),
            color = MaterialTheme.colorScheme.onSurface,
            lineHeight = 40.sp // leading-none approximately
        )

        Spacer(modifier = Modifier.height(12.dp)) // mt-3

        // Subtitle
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 14.sp
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
            lineHeight = 22.sp // leading-relaxed
        )
    }
}

@Preview
@Composable
private fun SyncHeaderSectionPreview() {
    MaterialTheme {
        SyncHeaderSection(
            modifier = Modifier.padding(16.dp)
        )
    }
}
