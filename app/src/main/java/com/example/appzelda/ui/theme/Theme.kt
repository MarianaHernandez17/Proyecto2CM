package com.example.appzelda.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val ZeldaColors = lightColorScheme(
    primary = ForestGreen,
    onPrimary = Parchment,
    secondary = TriforceGold,
    onSecondary = DeepBrown,
    tertiary = SheikahBlue,
    background = Parchment,
    onBackground = DeepBrown,
    surface = ParchmentDark,
    onSurface = DeepBrown,
    error = ErrorRed
)

private val ZeldaTypography = androidx.compose.material3.Typography(
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 28.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 24.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 22.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.Serif, fontWeight = FontWeight.SemiBold, fontSize = 17.sp
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 15.sp
    )
)

@Composable
fun AppZeldaTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = ZeldaColors, typography = ZeldaTypography, content = content)
}