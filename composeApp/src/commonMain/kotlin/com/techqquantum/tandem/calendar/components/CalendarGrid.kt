package com.techqquantum.tandem.calendar.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.calendar.model.CalendarDay
import com.techqquantum.tandem.calendar.model.EventIndicator
import com.techqquantum.tandem.ui.CuratorBase
import com.techqquantum.tandem.ui.components.NeuButton
import com.techqquantum.tandem.ui.components.NeuCard
import com.techqquantum.tandem.ui.components.NeuPressed
import kotlinx.datetime.LocalDate

@Composable
fun CalendarGrid(
    days: List<CalendarDay>,
    onDaySelected: (CalendarDay) -> Unit,
    isDesktop: Boolean = true,
    modifier: Modifier = Modifier
) {
    val daysOfWeek = if (isDesktop) {
        listOf("SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT")
    } else {
        listOf("MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN")
    }

    if (isDesktop) {
        NeuCard(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(40.dp)
        ) {
            Column(modifier = Modifier.padding(32.dp)) {
                // Header Row
                Row(modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)) {
                    daysOfWeek.forEach { day ->
                        Text(
                            text = day,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.outline,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                
                // Grid
                LazyVerticalGrid(
                    columns = GridCells.Fixed(7),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    userScrollEnabled = false,
                    modifier = Modifier.heightIn(max = 600.dp) // Bound height as LazyGrid needs it inside Column
                ) {
                    items(days) { day ->
                        DayCellDesktop(day = day, onClick = { if (day.isCurrentMonth) onDaySelected(day) })
                    }
                }
            }
        }
    } else {
        NeuCard(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(40.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                // We assume Mobile navigation is passed separately or included here, but per design it's embedded or above.
                // For simplicity we will just render the grid here and let CalendarScreen dictate inclusion.
                Row(modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp)) {
                    daysOfWeek.forEach { day ->
                         Text(
                            text = day,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.outline,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                LazyVerticalGrid(
                    columns = GridCells.Fixed(7),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    userScrollEnabled = false,
                    modifier = Modifier.heightIn(max = 400.dp)
                ) {
                    items(days) { day ->
                        DayCellMobile(day = day, onClick = { if (day.isCurrentMonth) onDaySelected(day) })
                    }
                }
            }
        }
    }
}

@Composable
private fun DayCellDesktop(day: CalendarDay, onClick: () -> Unit) {
    if (!day.isCurrentMonth) {
        Box(modifier = Modifier.aspectRatio(1f).alpha(0.2f))
        return
    }

    if (day.isSelected) {
        // Active/Focus Day
        Box(
            modifier = Modifier
                .aspectRatio(1f)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF312E81)) // indigo-900 from reference
                .clickable { onClick() }
                .padding(12.dp)
        ) {
            Text(
                text = day.date.dayOfMonth.toString().padStart(2, '0'),
                style = MaterialTheme.typography.labelLarge,
                color = Color.White,
                modifier = Modifier.align(Alignment.TopStart)
            )
            if (day.label != null) {
                Text(
                    text = day.label.uppercase(),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFC7D2FE), // indigo-200
                    lineHeight = 10.sp,
                    modifier = Modifier.align(Alignment.BottomStart)
                )
            }
        }
    } else {
        // Normal Day
        NeuButton(
            onClick = onClick,
            modifier = Modifier.aspectRatio(1f),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(12.dp),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = day.date.dayOfMonth.toString().padStart(2, '0'),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                if (day.eventIndicators.isNotEmpty()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        day.eventIndicators.take(3).forEach { indicator ->
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(indicator.color)
                            )
                        }
                    }
                } else {
                    Spacer(modifier = Modifier.size(6.dp))
                }
            }
        }
    }
}

@Composable
private fun DayCellMobile(day: CalendarDay, onClick: () -> Unit) {
    if (!day.isCurrentMonth) {
        Box(
            modifier = Modifier.height(40.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = day.date.dayOfMonth.toString(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
            )
        }
        return
    }

    if (day.isSelected) {
        NeuPressed(
            modifier = Modifier.height(40.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = day.date.dayOfMonth.toString(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 2.dp, y = (-2).dp)
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                )
            }
        }
    } else {
        NeuButton(
            onClick = onClick,
            modifier = Modifier.height(40.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = day.date.dayOfMonth.toString(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (day.eventIndicators.isNotEmpty()) {
                    Row(
                        modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        day.eventIndicators.take(2).forEach { indicator ->
                            Box(
                                modifier = Modifier
                                    .size(4.dp)
                                    .clip(CircleShape)
                                    .background(indicator.color)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun CalendarGridDesktopPreview() {
    val dummyDays = (1..31).map {
        CalendarDay(
            date = LocalDate(2024, 10, it),
            isCurrentMonth = true,
            isToday = it == 4,
            isSelected = it == 8,
            eventIndicators = if (it % 5 == 0) listOf(EventIndicator(Color(0xFF24187C))) else emptyList(),
            label = if (it == 8) "Focus Day" else null
        )
    }
    
    Box(modifier = Modifier.padding(32.dp).background(CuratorBase)) {
        CalendarGrid(days = dummyDays, onDaySelected = {}, isDesktop = true)
    }
}

@Preview
@Composable
fun CalendarGridMobilePreview() {
    val dummyDays = (1..31).map {
        CalendarDay(
            date = LocalDate(2024, 10, it),
            isCurrentMonth = true,
            isToday = it == 4,
            isSelected = it == 8,
            eventIndicators = if (it % 5 == 0) listOf(EventIndicator(Color(0xFF24187C))) else emptyList()
        )
    }
    
    Box(modifier = Modifier.padding(16.dp).background(CuratorBase)) {
         CalendarGrid(days = dummyDays, onDaySelected = {}, isDesktop = false)
    }
}
