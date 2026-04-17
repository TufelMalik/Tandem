package com.techqquantum.tandem.ui.task.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.ui.CuratorAccent
import com.techqquantum.tandem.ui.CuratorOnSurface
import com.techqquantum.tandem.ui.CuratorPrimaryFixed
import com.techqquantum.tandem.ui.CuratorTertiary
import com.techqquantum.tandem.ui.components.neuFlat
import com.techqquantum.tandem.ui.components.neuPressed
import com.techqquantum.tandem.ui.task.model.Priority
import com.techqquantum.tandem.ui.task.model.Task
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import com.techqquantum.tandem.ui.CuratorSecondary

@Composable
fun TaskCard(
    task: Task,
    onClick: () -> Unit,
    onToggleCompletion: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isCompleted = task.isCompleted
    val isActive = !isCompleted && !task.description.isNullOrBlank()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(
                when {
                    isCompleted -> Modifier.neuPressed(cornerRadius = 16.dp)
                    isActive -> Modifier
                        .neuFlat(cornerRadius = 16.dp)
                        .background(CuratorPrimaryFixed, RoundedCornerShape(16.dp))
                    else -> Modifier.neuFlat(cornerRadius = 16.dp)
                }
            )
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(20.dp)
            .alpha(if (isCompleted) 0.6f else 1f),
        verticalAlignment = Alignment.Top
    ) {
        // Checkbox Ring
        TaskCheckbox(
            isChecked = isCompleted,
            modifier = Modifier
                .padding(top = 4.dp)
                .clickable { onToggleCompletion() }
        )

        Spacer(modifier = Modifier.width(20.dp))

        Column(modifier = Modifier.weight(1f)) {
            // Top Row: Priority Badge (if HIGH)
            if (task.priority == Priority.HIGH && !isCompleted) {
                Text(
                    text = "HIGH",
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Black,
                    color = CuratorTertiary,
                    letterSpacing = 2.sp,
                    modifier = Modifier
                        .background(CuratorTertiary.copy(alpha = 0.12f), RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))
            } else if (isCompleted) {
                Text(
                    text = "COMPLETED",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Black,
                    color = CuratorSecondary.copy(alpha = 0.5f),
                    letterSpacing = 2.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }

            // Title
            Text(
                text = task.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = if (isCompleted) CuratorOnSurface.copy(alpha = 0.5f) else CuratorOnSurface,
                textDecoration = if (isCompleted) TextDecoration.LineThrough else TextDecoration.None
            )

            // Description (Active State only)
            if (isActive) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = task.description,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = CuratorOnSurface.copy(alpha = 0.6f),
                    lineHeight = 20.sp
                )
            }

            // Time indicator
            if (!isCompleted && task.dueTime != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = CuratorAccent
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = task.dueTime,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = CuratorAccent,
                        letterSpacing = 1.sp
                    )
                }
            }
        }
    }
}
