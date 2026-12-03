package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DlxDarkColorScheme = darkColorScheme(
    primary = DlxGold,
    onPrimary = DlxOnGold,
    primaryContainer = DlxGoldContainer,
    onPrimaryContainer = DlxGoldBright,
    secondary = DlxCyanInfo,
    onSecondary = DlxObsidian,
    secondaryContainer = DlxCyanContainer,
    onSecondaryContainer = DlxTextPrimary,
    tertiary = DlxEmerald,
    onTertiary = DlxObsidian,
    tertiaryContainer = DlxEmeraldContainer,
    onTertiaryContainer = DlxTextPrimary,
    error = DlxCrimsonLive,
    onError = DlxTextPrimary,
    errorContainer = DlxCrimsonContainer,
    onErrorContainer = DlxTextPrimary,
    background = DlxObsidian,
    onBackground = DlxTextPrimary,
    surface = DlxMidnight,
    onSurface = DlxTextPrimary,
    surfaceVariant = DlxSurface,
    onSurfaceVariant = DlxTextSecondary,
    surfaceContainerLowest = DlxObsidian,
    surfaceContainerLow = DlxMidnight,
    surfaceContainer = DlxSurface,
    surfaceContainerHigh = DlxSurfaceElevated,
    surfaceContainerHighest = DlxSurfaceBright,
    outline = DlxOutline,
    outlineVariant = DlxOutlineGold,
)

private val DlxShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun DlxTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = DlxDarkColorScheme,
        typography = DlxTypography,
        shapes = DlxShapes,
        content = content,
    )
}
