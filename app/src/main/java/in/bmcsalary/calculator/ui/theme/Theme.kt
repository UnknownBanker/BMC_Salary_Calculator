package `in`.bmcsalary.calculator.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = BrandPrimary,
    onPrimary = BrandOnPrimary,
    primaryContainer = BrandPrimaryContainer,
    onPrimaryContainer = BrandOnPrimaryContainer,
    background = AppBackground,
    onBackground = AppText,
    surface = AppSurface,
    onSurface = AppText,
    surfaceVariant = Color(0xFFEDF1F8),
    onSurfaceVariant = AppMuted,
    outline = AppOutline,
    outlineVariant = Color(0xFFE5EAF2),
    secondary = Color(0xFF49689F),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE8EEFA),
    onSecondaryContainer = Color(0xFF1B315B)
)

private val DarkColors = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    background = DarkBackground,
    onBackground = DarkText,
    surface = DarkSurface,
    onSurface = DarkText,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkMuted,
    outline = Color(0xFF52617A),
    outlineVariant = Color(0xFF344259),
    secondary = Color(0xFFB6C7ED),
    onSecondary = Color(0xFF1A2D50),
    secondaryContainer = Color(0xFF263A5D),
    onSecondaryContainer = Color(0xFFE0E9FF)
)

@Composable
fun AppTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
