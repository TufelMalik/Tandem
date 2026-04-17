package com.techqquantum.tandem.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Ethereal Productivity Framework - "The Digital Curator"
// Core Palette Specification
val CuratorPrimary = Color(0xFF24187C)
val CuratorPrimaryContainer = Color(0xFF3B3392)
val CuratorOnPrimary = Color(0xFFFFFFFF)

val CuratorSecondary = Color(0xFF674BB5) // Purple Secondary from HTML spec
val CuratorTertiary = Color(0xFF4A2000)  // Burnt Sienna Accent
val CuratorAccent = Color(0xFF06B6D4)    // Accent from HTML spec
val CuratorLavender = Color(0xFFE3DFFF)
val CuratorNeutral = Color(0xFFFFFFFF)

// Surface Hierarchy (Tonal Depth)
val CuratorSurface = Color(0xFFF7F9FB)
val CuratorSurfaceContainerLow = Color(0xFFF2F4F6)
val CuratorSurfaceContainer = Color(0xFFECEEF0)
val CuratorSurfaceContainerHigh = Color(0xFFE6E8EA)
val CuratorSurfaceContainerLowest = Color(0xFFFFFFFF)

// Mobile spec background
val CuratorBase = Color(0xFFEEF2F7)

val CuratorOnSurface = Color(0xFF191C1E)
val CuratorOutlineVariant = Color(0xFFC8C4D4) // Used for "Ghost Borders" at 15% opacity
val CuratorPrimaryFixed = Color(0xFFE3DFFF) // Lavender accent for hover/select

private val LightColorScheme = lightColorScheme(
    primary = CuratorPrimary,
    onPrimary = CuratorOnPrimary,
    primaryContainer = CuratorPrimaryContainer,
    onPrimaryContainer = CuratorOnPrimary,
    secondary = CuratorSecondary,
    onSecondary = CuratorNeutral,
    tertiary = CuratorTertiary,
    onTertiary = CuratorNeutral,
    background = CuratorBase,
    onBackground = CuratorOnSurface,
    surface = CuratorBase,
    onSurface = CuratorOnSurface,
    surfaceVariant = CuratorSurfaceContainer,
    onSurfaceVariant = CuratorOnSurface,
    outlineVariant = CuratorOutlineVariant.copy(alpha = 0.15f),
    surfaceContainer = CuratorSurfaceContainer,
    surfaceContainerLow = CuratorSurfaceContainerLow,
    surfaceContainerLowest = CuratorSurfaceContainerLowest
)

private val DarkColorScheme = darkColorScheme(
    primary = CuratorPrimaryFixed,
    onPrimary = CuratorPrimary,
    primaryContainer = CuratorPrimaryContainer,
    onPrimaryContainer = CuratorPrimaryFixed,
    background = Color(0xFF0E1113),
    onBackground = Color(0xFFE2E2E6),
    surface = Color(0xFF1A1C1E),
    onSurface = Color(0xFFE2E2E6),
    surfaceVariant = Color(0xFF2B2D31),
    outlineVariant = Color(0xFF44474E).copy(alpha = 0.15f)
)

val PrimaryCtaBrush = Brush.linearGradient(listOf(CuratorPrimary, CuratorPrimaryContainer))

val GhostBorderAlpha = 0.15f

@Composable
fun TandemTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val typography = Typography(
        displayLarge = TextStyle(
            fontWeight = FontWeight.Black,
            fontSize = 52.sp,
            letterSpacing = (-1).sp,
            lineHeight = 60.sp
        ),
        displayMedium = TextStyle(
            fontWeight = FontWeight.Black,
            fontSize = 44.sp, // 2.75rem
            letterSpacing = (-0.88).sp, // -0.02em
            lineHeight = 52.sp
        ),
        headlineLarge = TextStyle(
            fontWeight = FontWeight.Black,
            fontSize = 32.sp,
            letterSpacing = (-0.5).sp,
            lineHeight = 40.sp
        ),
        headlineSmall = TextStyle(
            fontWeight = FontWeight.Black,
            fontSize = 24.sp,
            letterSpacing = (-0.48).sp,
            lineHeight = 32.sp
        ),
        titleLarge = TextStyle(
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp, // 1.375rem
            letterSpacing = 0.sp,
            lineHeight = 28.sp
        ),
        titleMedium = TextStyle(
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            letterSpacing = 0.sp
        ),
        titleSmall = TextStyle(
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            letterSpacing = 0.sp
        ),
        bodyLarge = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            letterSpacing = 0.5.sp
        ),
        bodyMedium = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp, // 0.875rem
            letterSpacing = 0.25.sp,
            lineHeight = 20.sp
        ),
        bodySmall = TextStyle(
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            letterSpacing = 0.15.sp,
            lineHeight = 18.sp
        ),
        labelLarge = TextStyle(
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            letterSpacing = 0.5.sp
        ),
        labelMedium = TextStyle(
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            letterSpacing = 0.4.sp
        ),
        labelSmall = TextStyle(
            fontWeight = FontWeight.Medium,
            fontSize = 11.sp, // 0.6875rem
            letterSpacing = 0.55.sp, // 0.05em tracking
            lineHeight = 16.sp
        )
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        shapes = Shapes(
            small = RoundedCornerShape(10.dp),
            medium = RoundedCornerShape(16.dp),
            large = RoundedCornerShape(20.dp),
            extraLarge = RoundedCornerShape(28.dp)
        ),
        content = content
    )
}
