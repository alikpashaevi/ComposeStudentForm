package com.ap.vi.studentform.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CustomColorScheme = darkColorScheme(
    primary = ElectricMint,
    onPrimary = DarkCharcoal,
    secondary = NeonCyan,
    onSecondary = DarkCharcoal,
    tertiary = PaleLavender,
    onTertiary = DarkCharcoal,
    background = DeepSlate,
    onBackground = PaleLavender,
    surface = DeepSlate,
    onSurface = PaleLavender
)

@Composable
fun ComposeStudentFormTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CustomColorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
