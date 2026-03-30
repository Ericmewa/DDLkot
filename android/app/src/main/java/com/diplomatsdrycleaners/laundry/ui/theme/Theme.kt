package com.diplomatsdrycleaners.laundry.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = InkBlue,
    secondary = BrassGold,
    tertiary = ForestTeal,
    background = Cream,
    surface = Sand,
    onPrimary = Cream,
    onSecondary = InkBlue,
    onBackground = InkBlue,
    onSurface = Slate
)

private val DarkColors = darkColorScheme(
    primary = BrassGold,
    secondary = Mist,
    tertiary = ForestTeal
)

@Composable
fun DiplomatsLaundryTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        content = content
    )
}
