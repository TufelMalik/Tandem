package com.techqquantum.tandem.calendar.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import com.techqquantum.tandem.ui.components.NeuButton
import com.techqquantum.tandem.ui.components.NeuPressed
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun CalendarHeaderDesktop(
    monthName: String,
    subtitle: String,
    isMonthView: Boolean,
    onViewModeToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Column {
            Text(
                text = monthName,
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        NeuPressed(
            shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
        ) {
            Row(modifier = Modifier.padding(4.dp)) {
                if (isMonthView) {
                    NeuButton(
                        onClick = { onViewModeToggle(true) },
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Month",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp)
                        )
                    }
                    Text(
                        text = "Week",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier
                            .padding(horizontal = 24.dp, vertical = 10.dp)
                            .clickable { onViewModeToggle(false) }
                    )
                } else {
                    Text(
                        text = "Month",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier
                            .padding(horizontal = 24.dp, vertical = 10.dp)
                            .clickable { onViewModeToggle(true) }
                    )
                    NeuButton(
                        onClick = { onViewModeToggle(false) },
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Week",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CalendarNavigationRowMobile(
    monthTitle: String,
    subtitle: String,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = monthTitle,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.SemiBold
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            NeuButton(
                onClick = onPreviousMonth,
                modifier = Modifier.size(40.dp),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowLeft,
                    contentDescription = "Previous Month",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            NeuButton(
                onClick = onNextMonth,
                modifier = Modifier.size(40.dp),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowRight,
                    contentDescription = "Next Month",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview
@Composable
fun CalendarHeaderDesktopPreview() {
    Box(modifier = Modifier.padding(32.dp)) {
        CalendarHeaderDesktop(
            monthName = "October",
            subtitle = "THE DIGITAL CURATOR / 2024",
            isMonthView = true,
            onViewModeToggle = {}
        )
    }
}

@Preview
@Composable
fun CalendarNavigationRowMobilePreview() {
    Box(modifier = Modifier.padding(32.dp)) {
        CalendarNavigationRowMobile(
            monthTitle = "September 2024",
            subtitle = "AUTUMN SEASON",
            onPreviousMonth = {},
            onNextMonth = {}
        )
    }
}
