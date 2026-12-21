package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = SkyBlue,
    onPrimary = Color.White,
    primaryContainer = SkyBlueContainer,
    onPrimaryContainer = OnSkyBlueContainer,
    secondary = CoralFox,
    onSecondary = Color.White,
    secondaryContainer = CoralContainer,
    onSecondaryContainer = OnCoralContainer,
    tertiary = MintTurtle,
    onTertiary = Color.White,
    tertiaryContainer = MintContainer,
    onTertiaryContainer = OnMintContainer,
    background = CreamBackground,
    onBackground = InkPrimary,
    surface = CreamSurface,
    onSurface = InkPrimary,
    surfaceVariant = CreamSurfaceVariant,
    onSurfaceVariant = InkSecondary,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = CreamBackground,
    surfaceContainer = CreamSurfaceVariant,
    surfaceContainerHigh = CreamSurfaceHigh,
    outline = SoftOutline,
    outlineVariant = Color(0xFFEAE3D8),
    error = ErrorCoral,
    onError = Color.White,
    errorContainer = ErrorCoralContainer,
    onErrorContainer = OnErrorCoralContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = SkyBlueLight,
    onPrimary = Color(0xFF072D4B),
    primaryContainer = Color(0xFF174970),
    onPrimaryContainer = SkyBlueContainer,
    secondary = CoralFoxLight,
    onSecondary = Color(0xFF4F180A),
    secondaryContainer = Color(0xFF66291A),
    onSecondaryContainer = CoralContainer,
    tertiary = MintTurtleLight,
    onTertiary = Color(0xFF073827),
    tertiaryContainer = Color(0xFF15533E),
    onTertiaryContainer = MintContainer,
    background = TwilightBackground,
    onBackground = TwilightInkPrimary,
    surface = TwilightSurface,
    onSurface = TwilightInkPrimary,
    surfaceVariant = TwilightSurfaceVariant,
    onSurfaceVariant = TwilightInkSecondary,
    surfaceContainerLowest = Color(0xFF0F1520),
    surfaceContainerLow = TwilightBackground,
    surfaceContainer = TwilightSurface,
    surfaceContainerHigh = TwilightSurfaceHigh,
    outline = TwilightOutline,
    outlineVariant = Color(0xFF2E3B50),
    error = Color(0xFFFF8F8F),
    onError = Color(0xFF4D0D0D),
    errorContainer = Color(0xFF662222),
    onErrorContainer = ErrorCoralContainer
)

val StudioShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun MundoDosPequeninosTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = StudioShapes,
        content = content
    )
}
