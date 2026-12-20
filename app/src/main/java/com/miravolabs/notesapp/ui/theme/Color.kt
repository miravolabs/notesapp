package com.miravolabs.notesapp.ui.theme

import androidx.compose.ui.graphics.Color

// ==================== Pure / Base Colors ====================
val PureWhite = Color(0xFFFFFFFF)
val PureBlack = Color(0xFF000000)
val PureRed = Color(0xFFFF0000)

// ==================== Brand Colors (Same in Light & Dark) ====================
val Primary = Color(0xFF2563EB)
val OnPrimary = PureWhite

val WineAsh = Color(0xFF32292F)
val OnSecondary = PureWhite

val Error = PureRed
val OnError = PureWhite

// ==================== Light Theme Palette (Pure White + Crisp Neutral Surfaces) ====================
val LightPrimaryContainer = Color(0xFFDBEAFE)
val LightOnPrimaryContainer = Color(0xFF1E3A8A)


val LightErrorContainer = Color(0xFFFFE5E5)
val LightOnErrorContainer = Color(0xFFB30000)

// Neutral White-to-Soft-Gray Hierarchy (Zero Blue Tint)
val LightBackground = PureWhite
val LightSurface = PureWhite
val LightSurfaceContainerLowest = PureWhite
val LightSurfaceContainerLow = Color(0xFFFAFAFA)
val LightSurfaceContainer = Color(0xFFF4F4F4)
val LightSurfaceContainerHigh = Color(0xFFECECEC)
val LightSurfaceContainerHighest = Color(0xFFE4E4E4)

val LightOnSurface = Color(0xFF111111)
val LightOnSurfaceVariant = Color(0xFF525252)

// ==================== Dark Theme Palette (Pure Black + Matte Neutral Charcoal) ====================
val DarkPrimaryContainer = Color(0xFF1E3A8A)
val DarkOnPrimaryContainer = Color(0xFFDBEAFE)


val DarkErrorContainer = Color(0xFF4D0A0A)
val DarkOnErrorContainer = Color(0xFFFFD6D6)

// Neutral Pure-Black-to-Charcoal Hierarchy (Zero Blue Tint)
val DarkBackground = PureBlack
val DarkSurface = PureBlack
val DarkSurfaceContainerLowest = PureBlack
val DarkSurfaceContainerLow = Color(0xFF0E0E0E)
val DarkSurfaceContainer = Color(0xFF161616)
val DarkSurfaceContainerHigh = Color(0xFF1E1E1E)
val DarkSurfaceContainerHighest = Color(0xFF262626)

val DarkOnSurface = Color(0xFFF5F5F5)
val DarkOnSurfaceVariant = Color(0xFFA3A3A3)

