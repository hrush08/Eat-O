package com.eato.foodcomparator.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Brand Colors
val EatoOrange = Color(0xFFFF6B35)
val EatoOrangeDark = Color(0xFFE5501A)
val EatoOrangeLight = Color(0xFFFF8C5A)
val EatoGreen = Color(0xFF2ECC71)
val EatoGreenDark = Color(0xFF27AE60)
val EatoRed = Color(0xFFE74C3C)
val EatoBlue = Color(0xFF3498DB)
val EatoPurple = Color(0xFF9B59B6)
val EatoYellow = Color(0xFFF1C40F)
val EatoBackground = Color(0xFFFFF8F5)
val EatoSurface = Color(0xFFFFFFFF)
val EatoOnSurface = Color(0xFF1A1A2E)
val EatoGray = Color(0xFF95A5A6)
val EatoLightGray = Color(0xFFF0F0F0)
val EatoDivider = Color(0xFFECECEC)

// Platform Colors
val ZomatoColor = Color(0xFFE23744)
val SwiggyColor = Color(0xFFFC8019)
val ZeptoColor = Color(0xFF8B5CF6)

val EatoColorScheme = lightColorScheme(
    primary = EatoOrange,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE4D6),
    onPrimaryContainer = Color(0xFF4A1800),
    secondary = EatoGreen,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD4EDDA),
    onSecondaryContainer = Color(0xFF0A3E1D),
    background = EatoBackground,
    onBackground = EatoOnSurface,
    surface = EatoSurface,
    onSurface = EatoOnSurface,
    error = EatoRed,
    onError = Color.White
)

@Composable
fun EatoTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EatoColorScheme,
        content = content
    )
}
