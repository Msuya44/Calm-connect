package com.example.calmconnect.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Brand colors
val TealPrimary = Color(0xFF4BC0C8)   // Main brand color

// Supporting colors
val TealSecondary = Color(0xFF3BA6AD)
val TealTertiary = Color(0xFF2E8A91)

// Light theme colors
val BackgroundLight = Color(0xFFFFFFFF)
val SurfaceLight = Color(0xFFF2FDFD)
val TextPrimaryLight = Color(0xFF000000)

// Dark theme colors
val BackgroundDark = Color(0xFF121212)
val SurfaceDark = Color(0xFF1E1E1E)
val TextPrimaryDark = Color(0xFFFFFFFF)

// Gradient colors
val GradientStart = TealSecondary
val GradientMiddle = Color(0xFFC779D0) // Purple-pink
val GradientEnd = Color(0xFFFEAC5E)   // Orange

// Reusable gradient brushes
val AppGradientVertical = Brush.verticalGradient(
    colors = listOf(GradientStart, GradientMiddle, GradientEnd)
)

val AppGradientHorizontal = Brush.horizontalGradient(
    colors = listOf(GradientStart, GradientMiddle, GradientEnd)
)

