package pl.merito.storchylo.autocare.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AutoCareColorScheme = darkColorScheme(
    background = Graphite,
    surface = GraphiteSurface,
    surfaceVariant = GraphiteSurfaceHigh,
    primary = Teal,
    onPrimary = Graphite,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary
)

@Composable
fun AutoCareTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AutoCareColorScheme,
        typography = Typography,
        content = content
    )
}