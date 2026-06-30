package com.example.correctly.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    secondary = VercelTextSecondaryDark,
    onSecondary = Color.White,
    background = VercelBackgroundDark,
    onBackground = VercelTextPrimaryDark,
    surface = VercelSurfaceDark,
    onSurface = VercelTextPrimaryDark,
    outline = VercelBorderDark,
    surfaceVariant = Color(0xFF16161E),
    onSurfaceVariant = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Color.Black,
    onPrimary = Color.White,
    secondary = VercelTextSecondaryLight,
    onSecondary = Color.Black,
    background = VercelBackgroundLight,
    onBackground = VercelTextPrimaryLight,
    surface = VercelSurfaceLight,
    onSurface = VercelTextPrimaryLight,
    outline = VercelBorderLight,
    surfaceVariant = Color(0xFFF4F4F5),
    onSurfaceVariant = Color.Black

    /* Other default colors to override
    onTertiary = Color.White,
    */
)

@Composable
fun CorrectlyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Set to false to enforce Vercel's monochrome aesthetic
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                // Set the status bar color matching background
                window.statusBarColor = colorScheme.background.toArgb()
                window.navigationBarColor = colorScheme.background.toArgb()
                
                val windowInsetsController = WindowCompat.getInsetsController(window, view)
                // Light status bar icons for dark theme, dark icons for light theme
                windowInsetsController.isAppearanceLightStatusBars = !darkTheme
                windowInsetsController.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}