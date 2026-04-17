package com.techqquantum.tandem.ui.task.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.ui.CuratorOnSurface
import com.techqquantum.tandem.ui.CuratorPrimary
import com.techqquantum.tandem.ui.components.neuFlat
import com.techqquantum.tandem.ui.components.neuPressed

@Composable
fun MetadataChip(
    label: String,
    value: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .neuFlat(cornerRadius = 16.dp) // rounded-2xl
            .clickable { onClick() }
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon container (neuInset circle)
        Box(
            modifier = Modifier
                .size(40.dp)
                .neuPressed(cornerRadius = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = CuratorPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column {
            Text(
                text = label.uppercase(),
                fontSize = 10.sp, // using 10.sp instead of 6sp for readability, tracking widest
                fontWeight = FontWeight.Black,
                letterSpacing = 1.5.sp,
                color = CuratorOnSurface.copy(alpha = 0.6f)
            )
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = CuratorOnSurface
            )
        }
    }
}
