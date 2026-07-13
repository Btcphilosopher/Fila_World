package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = FilaWhite,
    secondary = FilaRed,
    tertiary = GoldAccent,
    background = LuxuryDarkBg,
    surface = Color(0xFF0F1724),
    onPrimary = FilaNavy,
    onSecondary = FilaWhite,
    onBackground = FilaWhite,
    onSurface = FilaWhite
  )

private val LightColorScheme =
  lightColorScheme(
    primary = FilaNavy,
    secondary = FilaRed,
    tertiary = GoldAccent,
    background = LuxuryWhiteBg,
    surface = FilaWhite,
    onPrimary = FilaWhite,
    onSecondary = FilaWhite,
    onBackground = FilaNavy,
    onSurface = FilaNavy
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Disabling dynamic colors by default to strictly enforce brand colors
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
