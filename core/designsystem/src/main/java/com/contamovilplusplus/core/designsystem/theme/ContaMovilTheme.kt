package com.contamovilplusplus.core.designsystem.theme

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

private val Cyan = Color(0xFF24C6D9)
private val Violet = Color(0xFF7867F5)
private val Graphite = Color(0xFF202833)
private val Cloud = Color(0xFFF4F7FA)

private val LightFallback = lightColorScheme(
    primary = Color(0xFF087F8C),
    onPrimary = Color.White,
    secondary = Violet,
    onSecondary = Color.White,
    background = Cloud,
    surface = Color.White,
    onSurface = Graphite
)

private val DarkFallback = darkColorScheme(
    primary = Cyan,
    onPrimary = Color(0xFF00363C),
    secondary = Color(0xFFB9A9FF),
    onSecondary = Color(0xFF21164D),
    background = Color(0xFF151A20),
    surface = Graphite,
    onSurface = Color(0xFFE4EAF1)
)

/**
 * Material You is the primary visual system.
 * Android 12+ uses system dynamic colors; earlier versions use the Quantum palette.
 */
@Composable
fun ContaMovilTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkFallback
        else -> LightFallback
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
