package com.techqquantum.tandem.ui.sync.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techqquantum.tandem.ui.sync.SyncColors
import com.techqquantum.tandem.ui.components.neumorphicButton
import com.techqquantum.tandem.ui.components.neumorphicInset
import androidx.compose.ui.tooling.preview.Preview

enum class SyncActionType {
    IMPORT, EXPORT
}

@Composable
fun SyncActionButton(
    type: SyncActionType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = tween(durationMillis = 150)
    )

    val title = if (type == SyncActionType.IMPORT) "Import Tasks" else "Export Tasks"
    val subtitle = if (type == SyncActionType.IMPORT) "ACCEPT EXTERNAL DATA" else "PACKAGE FOR DELIVERY"
    val iconVector = if (type == SyncActionType.IMPORT) Icons.Default.KeyboardArrowDown else Icons.Default.KeyboardArrowUp
    val iconTint = if (type == SyncActionType.IMPORT) SyncColors.Indigo700 else SyncColors.Secondary
    val iconBgColor = if (type == SyncActionType.IMPORT) {
        SyncColors.Indigo50.copy(alpha = SyncColors.IconContainerAlpha)
    } else {
        SyncColors.SecondaryFixed.copy(alpha = SyncColors.SecondaryContainerAlpha)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(androidx.compose.foundation.shape.RoundedCornerShape(48.dp))
            .neumorphicButton(
                cornerRadius = 48.dp,
                surfaceColor = MaterialTheme.colorScheme.surface,
                isPressed = isPressed
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(48.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .neumorphicInset(cornerRadius = 32.dp, surfaceColor = iconBgColor)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = iconVector,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = (-0.5).sp
                ),
                color = SyncColors.Indigo950
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                ),
                color = SyncColors.Slate400
            )
        }
    }
}

@Preview
@Composable
private fun ImportActionButtonPreview() {
    MaterialTheme {
        Box(modifier = Modifier.padding(24.dp)) {
            SyncActionButton(type = SyncActionType.IMPORT, onClick = {})
        }
    }
}

@Preview
@Composable
private fun ExportActionButtonPreview() {
    MaterialTheme {
        Box(modifier = Modifier.padding(24.dp)) {
            SyncActionButton(type = SyncActionType.EXPORT, onClick = {})
        }
    }
}
