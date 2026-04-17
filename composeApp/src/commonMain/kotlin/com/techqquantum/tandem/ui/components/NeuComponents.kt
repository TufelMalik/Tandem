package com.techqquantum.tandem.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techqquantum.tandem.ui.CuratorBase
import androidx.compose.ui.tooling.preview.Preview

val NeuShadowDark = Color(0xFFD1D9E6)
val NeuShadowLight = Color(0xFFFFFFFF)

@Composable
fun NeuCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(16.dp),
    backgroundColor: Color = CuratorBase,
    darkShadow: Color = NeuShadowDark,
    lightShadow: Color = NeuShadowLight,
    shadowOffset: Dp = 6.dp,
    shadowBlur: Dp = 12.dp,
    content: @Composable () -> Unit
) {
    Box(modifier = modifier) {
        // Light Shadow (Top-Left)
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(x = -shadowOffset, y = -shadowOffset)
                .blur(shadowBlur)
                .background(lightShadow, shape)
        )
        // Dark Shadow (Bottom-Right)
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(x = shadowOffset, y = shadowOffset)
                .blur(shadowBlur)
                .background(darkShadow, shape)
        )
        // Foreground Card
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(backgroundColor, shape)
                .clip(shape)
        )
        // The actual content wrapper ensures the content goes inside the Box correctly
        Box(modifier = Modifier.clip(shape)) {
            content()
        }
    }
}

@Composable
fun NeuButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(12.dp),
    backgroundColor: Color = CuratorBase,
    darkShadow: Color = NeuShadowDark,
    lightShadow: Color = NeuShadowLight,
    shadowOffset: Dp = 4.dp,
    shadowBlur: Dp = 8.dp,
    content: @Composable () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    // Scale down slightly when pressed
    val scale by animateFloatAsState(targetValue = if (isPressed) 0.98f else 1f)

    Box(
        modifier = modifier
            .scale(scale)
            .clickable(
                interactionSource = interactionSource,
                indication = null, // Disable default ripple
                onClick = onClick
            )
    ) {
        if (!isPressed) {
            // Outset Shadow (Unpressed)
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .offset(x = -shadowOffset, y = -shadowOffset)
                    .blur(shadowBlur)
                    .background(lightShadow, shape)
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .offset(x = shadowOffset, y = shadowOffset)
                    .blur(shadowBlur)
                    .background(darkShadow, shape)
            )
            Box(modifier = Modifier.matchParentSize().background(backgroundColor, shape))
        } else {
            // Inset Shadow (Pressed)
            // Simplified inset for multiplatform: we use inner border/gradient trick or just flat background with inner dark border
            Box(modifier = Modifier.matchParentSize().background(backgroundColor, shape))
            Box(modifier = Modifier.matchParentSize().border(1.dp, darkShadow.copy(alpha = 0.5f), shape))
        }
        
        Box(modifier = Modifier.clip(shape), contentAlignment = Alignment.Center) {
            content()
        }
    }
}

@Composable
fun NeuPressed(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(12.dp),
    backgroundColor: Color = CuratorBase,
    darkShadow: Color = NeuShadowDark,
    lightShadow: Color = NeuShadowLight,
    content: @Composable () -> Unit
) {
    // A primitive inset look
    Box(
        modifier = modifier
            .background(backgroundColor, shape)
            .border(1.dp, darkShadow.copy(alpha = 0.3f), shape)
            .clip(shape)
    ) {
         Box(
            modifier = Modifier
                .matchParentSize()
                // A fake inner shadow effect by layering a faint inverted gradient/border
                .border(2.dp, lightShadow.copy(alpha = 0.5f), shape)
        )
        content()
    }
}

@Preview
@Composable
fun NeuComponentsPreview() {
    androidx.compose.foundation.layout.Column(
        modifier = Modifier
            .background(CuratorBase)
            .padding(32.dp),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(24.dp)
    ) {
        NeuCard(
            modifier = Modifier.size(100.dp),
            content = {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Card")
                }
            }
        )

        NeuButton(
            onClick = {},
            modifier = Modifier.size(100.dp, 50.dp),
            content = {
                Text("Button")
            }
        )

        NeuPressed(
            modifier = Modifier.size(100.dp, 50.dp),
            content = {
                 Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Pressed")
                }
            }
        )
    }
}
