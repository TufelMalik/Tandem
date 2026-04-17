package com.techqquantum.tandem.ui.task.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.ui.CuratorBase
import com.techqquantum.tandem.ui.CuratorOnSurface
import com.techqquantum.tandem.ui.CuratorPrimary
import com.techqquantum.tandem.ui.components.neuFlat
import com.techqquantum.tandem.ui.components.neuPressed
import com.techqquantum.tandem.ui.task.model.Priority

@Composable
fun PrioritySelector(
    selectedPriority: Priority,
    onPrioritySelected: (Priority) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .neuPressed(cornerRadius = 16.dp)
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val priorities = Priority.entries
        priorities.forEach { priority ->
            val isSelected = selectedPriority == priority
            
            val itemModifier = if (isSelected) {
                Modifier.neuFlat(cornerRadius = 12.dp)
            } else {
                Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.Transparent)
            }
            
            Row(
                modifier = itemModifier
                    .weight(1f)
                    .clickable { onPrioritySelected(priority) }
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = priority.name,
                    color = if (isSelected) CuratorPrimary else CuratorOnSurface.copy(alpha = 0.6f),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp
                )
            }
        }
    }
}
