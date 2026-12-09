package com.deathhit.core.twse_ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf

@Composable
fun TWSETheme(
    content: @Composable () -> Unit
) {
    val isDarkMode = isSystemInDarkTheme()

    val colors = if (isDarkMode) TWSEColors.dark else TWSEColors.light
    val icons = TWSEIcons.default
    val typography = TWSETypography.typography

    MaterialTheme(
        colorScheme = getMaterialColorScheme(colors = colors, isDarkMode = isDarkMode),
        typography = getMaterialTypography(typography = typography)
    ) {
        CompositionLocalProvider(
            TWSETheme.LocalColors provides colors,
            TWSETheme.LocalIcons provides icons,
            TWSETheme.LocalTypography provides typography,
            content = content
        )
    }
}

@Composable
@ReadOnlyComposable
private fun getMaterialColorScheme(colors: TWSEColors, isDarkMode: Boolean) =
    if (isDarkMode)
        darkColorScheme(
            primary = colors.primary,
            onPrimary = colors.onPrimary,
            primaryContainer = colors.primaryContainer,
            onPrimaryContainer = colors.onPrimaryContainer,
            inversePrimary = colors.inversePrimary,
            secondary = colors.secondary,
            onSecondary = colors.onSecondary,
            secondaryContainer = colors.secondaryContainer,
            onSecondaryContainer = colors.onSecondaryContainer,
            tertiary = colors.tertiary,
            onTertiary = colors.onTertiary,
            tertiaryContainer = colors.tertiaryContainer,
            onTertiaryContainer = colors.onTertiaryContainer,
            background = colors.background,
            onBackground = colors.onBackground,
            surface = colors.surface,
            onSurface = colors.onSurface,
            surfaceVariant = colors.surfaceVariant,
            onSurfaceVariant = colors.onSurfaceVariant,
            inverseSurface = colors.inverseSurface,
            inverseOnSurface = colors.inverseOnSurface,
            error = colors.error,
            onError = colors.onError,
            errorContainer = colors.errorContainer,
            onErrorContainer = colors.onErrorContainer,
            outline = colors.outline,
            outlineVariant = colors.outlineVariant
        )
    else
        lightColorScheme(
            primary = colors.primary,
            onPrimary = colors.onPrimary,
            primaryContainer = colors.primaryContainer,
            onPrimaryContainer = colors.onPrimaryContainer,
            inversePrimary = colors.inversePrimary,
            secondary = colors.secondary,
            onSecondary = colors.onSecondary,
            secondaryContainer = colors.secondaryContainer,
            onSecondaryContainer = colors.onSecondaryContainer,
            tertiary = colors.tertiary,
            onTertiary = colors.onTertiary,
            tertiaryContainer = colors.tertiaryContainer,
            onTertiaryContainer = colors.onTertiaryContainer,
            background = colors.background,
            onBackground = colors.onBackground,
            surface = colors.surface,
            onSurface = colors.onSurface,
            surfaceVariant = colors.surfaceVariant,
            onSurfaceVariant = colors.onSurfaceVariant,
            inverseSurface = colors.inverseSurface,
            inverseOnSurface = colors.inverseOnSurface,
            error = colors.error,
            onError = colors.onError,
            errorContainer = colors.errorContainer,
            onErrorContainer = colors.onErrorContainer,
            outline = colors.outline,
            outlineVariant = colors.outlineVariant,
            scrim = colors.scrim
        )

@Composable
@ReadOnlyComposable
private fun getMaterialTypography(typography: TWSETypography) = Typography(
    bodyMedium = typography.bodyMedium,
    labelSmall = typography.labelSmall,
    titleMedium = typography.titleMedium
)

object TWSETheme {
    val LocalColors = compositionLocalOf { TWSEColors.light }
    val LocalIcons = compositionLocalOf { TWSEIcons.default }
    val LocalTypography = compositionLocalOf { TWSETypography.typography }
}