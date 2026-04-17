package com.techqquantum.tandem.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techqquantum.tandem.ui.CuratorBase

fun Modifier.neuFlat(
    cornerRadius: Dp = 16.dp,
    lightShadowColor: Color = Color(0xFFFFFFFF),
    darkShadowColor: Color = Color(0xFFC8D0D9),
    backgroundColor: Color = CuratorBase,
    elevation: Dp = 8.dp
): Modifier = this
    .drawBehind {
        val radiusPx = cornerRadius.toPx()
        drawIntoCanvas { canvas ->
            val paint = Paint()
            val frameworkPaint = paint.asFrameworkPaint()

            // Dark Shadow (Bottom Right)
            frameworkPaint.color = backgroundColor.toArgb()
            val dxDark = elevation.toPx()
            val dyDark = elevation.toPx()
            val blurDark = (elevation * 2).toPx()
            frameworkPaint.setShadowLayer(blurDark, dxDark, dyDark, darkShadowColor.toArgb())
            canvas.drawRoundRect(
                left = 0f, top = 0f, right = size.width, bottom = size.height,
                radiusX = radiusPx, radiusY = radiusPx, paint = paint
            )

            // Light Shadow (Top Left)
            val dxLight = -elevation.toPx()
            val dyLight = -elevation.toPx()
            val blurLight = (elevation * 2).toPx()
            frameworkPaint.setShadowLayer(blurLight, dxLight, dyLight, lightShadowColor.toArgb())
            canvas.drawRoundRect(
                left = 0f, top = 0f, right = size.width, bottom = size.height,
                radiusX = radiusPx, radiusY = radiusPx, paint = paint
            )
        }
    }
    .background(color = backgroundColor, shape = RoundedCornerShape(cornerRadius))
    .clip(RoundedCornerShape(cornerRadius))

fun Modifier.neuPressed(
    cornerRadius: Dp = 16.dp,
    lightShadowColor: Color = Color(0xFFFFFFFF),
    darkShadowColor: Color = Color(0xFFC8D0D9),
    backgroundColor: Color = CuratorBase,
    elevation: Dp = 6.dp
): Modifier = this
    .background(color = backgroundColor, shape = RoundedCornerShape(cornerRadius))
    .clip(RoundedCornerShape(cornerRadius))
    .drawBehind {
        val strokeWidth = elevation.toPx()
        drawIntoCanvas { canvas ->
            val paint = Paint().apply {
                color = darkShadowColor
                isAntiAlias = true
            }
            // Top Left dark inset
            val pathDark = Path().apply {
                moveTo(0f, size.height)
                lineTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width - strokeWidth, strokeWidth)
                lineTo(strokeWidth, strokeWidth)
                lineTo(strokeWidth, size.height - strokeWidth)
                close()
            }
            canvas.drawPath(pathDark, paint)

            paint.color = lightShadowColor
            // Bottom Right light inset
            val pathLight = Path().apply {
                moveTo(size.width, 0f)
                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                lineTo(strokeWidth, size.height - strokeWidth)
                lineTo(size.width - strokeWidth, size.height - strokeWidth)
                lineTo(size.width - strokeWidth, strokeWidth)
                close()
            }
            canvas.drawPath(pathLight, paint)
        }
    }

fun Modifier.neuConvex(
    cornerRadius: Dp = 16.dp,
    lightShadowColor: Color = Color(0xFFFFFFFF),
    darkShadowColor: Color = Color(0xFFC8D0D9),
    gradientStart: Color = Color(0xFFFFFFFF),
    gradientEnd: Color = Color(0xFFD6DEE8),
    elevation: Dp = 8.dp
): Modifier = this
    .drawBehind {
        val radiusPx = cornerRadius.toPx()
        drawIntoCanvas { canvas ->
            val paint = Paint()
            val frameworkPaint = paint.asFrameworkPaint()

            frameworkPaint.color = gradientStart.toArgb()
            val dxDark = elevation.toPx()
            val dyDark = elevation.toPx()
            val blurDark = (elevation * 2).toPx()
            frameworkPaint.setShadowLayer(blurDark, dxDark, dyDark, darkShadowColor.toArgb())
            canvas.drawRoundRect(left = 0f, top = 0f, right = size.width, bottom = size.height, radiusX = radiusPx, radiusY = radiusPx, paint = paint)

            val dxLight = -elevation.toPx()
            val dyLight = -elevation.toPx()
            val blurLight = (elevation * 2).toPx()
            frameworkPaint.setShadowLayer(blurLight, dxLight, dyLight, lightShadowColor.toArgb())
            canvas.drawRoundRect(left = 0f, top = 0f, right = size.width, bottom = size.height, radiusX = radiusPx, radiusY = radiusPx, paint = paint)
        }
    }
    .background(
        brush = Brush.linearGradient(colors = listOf(gradientStart, gradientEnd)),
        shape = RoundedCornerShape(cornerRadius)
    )
    .clip(RoundedCornerShape(cornerRadius))

fun Modifier.neuPrimaryButton(
    cornerRadius: Dp = 12.dp,
    lightShadowColor: Color = Color(0xFFBEC3C9),
    darkShadowColor: Color = Color(0xFFFFFFFF),
    gradientStart: Color = Color(0xFF4F4FFF),
    gradientEnd: Color = Color(0xFF4242CB),
    elevation: Dp = 6.dp
): Modifier = this.neuConvex(
    cornerRadius = cornerRadius,
    lightShadowColor = lightShadowColor,
    darkShadowColor = darkShadowColor,
    gradientStart = gradientStart,
    gradientEnd = gradientEnd,
    elevation = elevation
)

fun Modifier.neuSelected(
    cornerRadius: Dp = 16.dp,
    isSelected: Boolean = false,
    borderColor: Color = Color(0xFF7E67B5)
): Modifier = this.then(
    if (isSelected) {
        Modifier.border(2.dp, borderColor, RoundedCornerShape(cornerRadius)).neuPressed(cornerRadius = cornerRadius)
    } else {
        Modifier.neuFlat(cornerRadius = cornerRadius)
    }
)

fun Modifier.neumorphicFlat(
    cornerRadius: Dp = 16.dp,
    lightShadowColor: Color = Color(0xFFFFFFFF),
    darkShadowColor: Color = Color(0xFFC8D0D9),
    surfaceColor: Color = CuratorBase,
    elevation: Dp = 8.dp
): Modifier = this.neuFlat(
    cornerRadius = cornerRadius,
    lightShadowColor = lightShadowColor,
    darkShadowColor = darkShadowColor,
    backgroundColor = surfaceColor,
    elevation = elevation
)

fun Modifier.neumorphicInset(
    cornerRadius: Dp = 16.dp,
    lightShadowColor: Color = Color(0xFFFFFFFF),
    darkShadowColor: Color = Color(0xFFC8D0D9),
    surfaceColor: Color = CuratorBase,
    elevation: Dp = 6.dp
): Modifier = this.neuPressed(
    cornerRadius = cornerRadius,
    lightShadowColor = lightShadowColor,
    darkShadowColor = darkShadowColor,
    backgroundColor = surfaceColor,
    elevation = elevation
)

fun Modifier.neumorphicButton(
    cornerRadius: Dp = 12.dp,
    lightShadowColor: Color = Color(0xFFFFFFFF),
    darkShadowColor: Color = Color(0xFFC8D0D9),
    surfaceColor: Color = CuratorBase,
    isPressed: Boolean = false,
    elevation: Dp = 8.dp
): Modifier = if (isPressed) {
    this.neumorphicInset(
        cornerRadius = cornerRadius,
        lightShadowColor = lightShadowColor,
        darkShadowColor = darkShadowColor,
        surfaceColor = surfaceColor,
        elevation = elevation / 2
    )
} else {
    this.neumorphicFlat(
        cornerRadius = cornerRadius,
        lightShadowColor = lightShadowColor,
        darkShadowColor = darkShadowColor,
        surfaceColor = surfaceColor,
        elevation = elevation
    )
}
