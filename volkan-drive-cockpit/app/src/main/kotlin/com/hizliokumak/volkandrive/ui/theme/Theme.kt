package com.hizliokumak.volkandrive.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.hizliokumak.volkandrive.core.style.AppThemeId

private fun dark(bg: Long, surface: Long, variant: Long, accent: Long, text: Long, muted: Long): ColorScheme =
    darkColorScheme(
        primary = Color(accent),
        onPrimary = Color(0xFF000000),
        background = Color(bg),
        onBackground = Color(text),
        surface = Color(surface),
        onSurface = Color(text),
        surfaceVariant = Color(variant),
        onSurfaceVariant = Color(muted),
        error = Color(0xFFFF6B6B),
    )

private val Sport = dark(0xFF0B1320, 0xFF121C2E, 0xFF1A2740, 0xFF3D7BFF, 0xFFE8EEF8, 0xFFB4C0D6)
private val NightGreen = dark(0xFF050B07, 0xFF0C1710, 0xFF14261A, 0xFF3DFF8A, 0xFFE6F5EB, 0xFF9DBBA8)
private val Amber = dark(0xFF120C03, 0xFF1D1407, 0xFF2B1E0C, 0xFFFFB02E, 0xFFFFF1DC, 0xFFD2B98F)
private val Ice = dark(0xFF07151C, 0xFF0D212B, 0xFF14313F, 0xFF5ED6FF, 0xFFE4F6FD, 0xFF9CC3D3)

private val Day = lightColorScheme(
    primary = Color(0xFF1F5FD6),
    onPrimary = Color.White,
    background = Color(0xFFF4F6FA),
    onBackground = Color(0xFF111827),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF111827),
    surfaceVariant = Color(0xFFDDE3EE),
    onSurfaceVariant = Color(0xFF445066),
    error = Color(0xFFB3261E),
)

fun AppThemeId.isLight(): Boolean = this == AppThemeId.DAY

private fun schemeFor(id: AppThemeId): ColorScheme = when (id) {
    AppThemeId.SPORT -> Sport
    AppThemeId.DAY -> Day
    AppThemeId.NIGHT_GREEN -> NightGreen
    AppThemeId.AMBER -> Amber
    AppThemeId.ICE -> Ice
}

@Composable
fun VolkanTheme(themeId: AppThemeId, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = schemeFor(themeId), content = content)
}
