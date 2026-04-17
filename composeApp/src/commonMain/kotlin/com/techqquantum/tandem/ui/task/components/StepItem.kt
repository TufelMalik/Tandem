package com.techqquantum.tandem.ui.task.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.ui.CuratorOnSurface
import com.techqquantum.tandem.ui.CuratorPrimary
import com.techqquantum.tandem.ui.components.neuFlat
import com.techqquantum.tandem.ui.components.neuPressed
import androidx.compose.foundation.layout.Box

@Composable
fun StepItem(
    title: String,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .neuFlat(cornerRadius = 16.dp)
            .clickable { onCheckedChange(!isChecked) }
            .padding(horizontal = 20.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Step Checkbox (square)
        Box(
            modifier = Modifier
                .size(24.dp)
                .then(
                    if (isChecked) Modifier.neuPressed(cornerRadius = 8.dp)
                    else Modifier.neuFlat(cornerRadius = 8.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isChecked) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = CuratorPrimary,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Text(
            text = title,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isChecked) CuratorOnSurface.copy(alpha = 0.6f) else CuratorOnSurface,
            textDecoration = if (isChecked) TextDecoration.LineThrough else TextDecoration.None
        )
    }
}
