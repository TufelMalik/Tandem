package com.techqquantum.tandem.ui.task.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techqquantum.tandem.ui.CuratorOutlineVariant
import com.techqquantum.tandem.ui.CuratorNeutral
import com.techqquantum.tandem.ui.PrimaryCtaBrush

@Composable
fun TaskCheckbox(
    isChecked: Boolean,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(
        targetValue = if (isChecked) 1.08f else 1f,
        animationSpec = spring(dampingRatio = 0.42f, stiffness = 520f),
        label = "checkbox_scale"
    )

    Box(
        modifier = modifier
            .size(28.dp)
            .scale(scale)
            .then(
                if (isChecked) {
                    Modifier.background(PrimaryCtaBrush, CircleShape)
                } else {
                    Modifier
                        .background(Color.Transparent, CircleShape)
                        .border(2.dp, CuratorOutlineVariant.copy(alpha = 0.45f), CircleShape)
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        if (isChecked) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Completed",
                tint = CuratorNeutral,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}
