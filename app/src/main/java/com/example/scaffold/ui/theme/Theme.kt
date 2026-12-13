package com.example.scaffold.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Blue,
    primaryContainer = BlueContainer,
    onPrimaryContainer = OnBlueContainer,
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB6C5FF),
    primaryContainer = Color(0xFF354B82),
    onPrimaryContainer = Color(0xFFDCE2F5),
)

@Composable
fun ScaffoldTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
