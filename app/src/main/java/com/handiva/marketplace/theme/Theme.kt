package com.handiva.marketplace.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val HandivaLightColorScheme = lightColorScheme(
    primary = TerracottaOrange,
    onPrimary = WarmCardSurface,
    primaryContainer = SoftTerracotta,
    onPrimaryContainer = DeepTerracotta,
    secondary = MutedGold,
    onSecondary = EspressoInk,
    secondaryContainer = SoftGold,
    onSecondaryContainer = DeepGold,
    tertiary = HeritageSage,
    onTertiary = WarmCardSurface,
    tertiaryContainer = SoftSage,
    onTertiaryContainer = DarkBrown,
    background = CreamBackground,
    onBackground = EspressoInk,
    surface = WarmCardSurface,
    onSurface = DarkBrown,
    surfaceVariant = SoftParchment,
    onSurfaceVariant = MutedUmber,
    outline = SandstoneBorder,
    outlineVariant = SandstoneBorder,
)

private val HandivaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun HandivaTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = HandivaLightColorScheme,
        typography = HandivaTypography,
        shapes = HandivaShapes,
        content = content,
    )
}
