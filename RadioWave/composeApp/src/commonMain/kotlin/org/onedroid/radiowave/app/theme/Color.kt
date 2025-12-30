package org.onedroid.radiowave.app.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

val shimmer = Color(0xFFC3C3C3)

val shimmerColors = listOf(
    shimmer.copy(alpha = 0.3f),
    shimmer.copy(alpha = 0.5f),
    shimmer.copy(alpha = 1.0f),
    shimmer.copy(alpha = 0.5f),
    shimmer.copy(alpha = 0.3f),
)

val CustomDarkGray = Color(0xFF1f1f1e)
val CustomLightGreen = Color(0xFF1e3c3b)
val CustomOrange = Color(0xFFe89d63)
val CustomGreen = Color(0xFF77dc87)
val CustomCyan = Color(0xFF6ac9da)

val primaryLight = Color(0xFF3B82F6) // blue-500
val onPrimaryLight = Color(0xFFFFFFFF)
val primaryContainerLight = Color(0xFFDBEAFE) // blue-100
val onPrimaryContainerLight = Color(0xFF1E3A8A) // blue-900
val secondaryLight = Color(0xFF3B82F6) // Same as primary for now
val onSecondaryLight = Color(0xFFFFFFFF)
val secondaryContainerLight = Color(0xFFDBEAFE)
val onSecondaryContainerLight = Color(0xFF1E3A8A)
val tertiaryLight = Color(0xFF4ADE80) // green-400 (Indicator)
val onTertiaryLight = Color(0xFF000000)
val tertiaryContainerLight = Color(0xFFDCFCE7)
val onTertiaryContainerLight = Color(0xFF14532D)
val errorLight = Color(0xFFEF4444)
val onErrorLight = Color(0xFFFFFFFF)
val errorContainerLight = Color(0xFFFEE2E2)
val onErrorContainerLight = Color(0xFF7F1D1D)
val backgroundLight = Color(0xFFF8FAFC) // slate-50
val onBackgroundLight = Color(0xFF1E293B) // slate-800
val surfaceLight = Color(0xFFFFFFFF) // white
val onSurfaceLight = Color(0xFF1E293B) // slate-800
val surfaceVariantLight = Color(0xFFE2E8F0) // slate-200 (Border)
val onSurfaceVariantLight = Color(0xFF94A3B8) // slate-400
val outlineLight = Color(0xFFCBD5E1) // slate-300
val outlineVariantLight = Color(0xFFE2E8F0)
val scrimLight = Color(0xFF000000)
val inverseSurfaceLight = Color(0xFF1E293B)
val inverseOnSurfaceLight = Color(0xFFF1F5F9)
val inversePrimaryLight = Color(0xFF60A5FA)
val surfaceDimLight = Color(0xFFE2E8F0)
val surfaceBrightLight = Color(0xFFF8FAFC)
val surfaceContainerLowestLight = Color(0xFFFFFFFF)
val surfaceContainerLowLight = Color(0xFFF1F5F9)
val surfaceContainerLight = Color(0xFFF8FAFC)
val surfaceContainerHighLight = Color(0xFFE2E8F0)
val surfaceContainerHighestLight = Color(0xFFCBD5E1)

// Dark
val primaryDark = Color(0xFF60A5FA) // blue-400
val onPrimaryDark = Color(0xFF000000)
val primaryContainerDark = Color(0xFF1E40AF) // blue-800
val onPrimaryContainerDark = Color(0xFFDBEAFE) // blue-100
val secondaryDark = Color(0xFF60A5FA)
val onSecondaryDark = Color(0xFF000000)
val secondaryContainerDark = Color(0xFF1E40AF)
val onSecondaryContainerDark = Color(0xFFDBEAFE)
val tertiaryDark = Color(0xFF4ADE80)
val onTertiaryDark = Color(0xFF000000)
val tertiaryContainerDark = Color(0xFF14532D)
val onTertiaryContainerDark = Color(0xFFDCFCE7)
val errorDark = Color(0xFFF87171)
val onErrorDark = Color(0xFF000000)
val errorContainerDark = Color(0xFF7F1D1D)
val onErrorContainerDark = Color(0xFFFEE2E2)
val backgroundDark = Color(0xFF0F172A) // slate-900
val onBackgroundDark = Color(0xFFF1F5F9) // slate-100
val surfaceDark = Color(0xFF1E293B) // slate-800
val onSurfaceDark = Color(0xFFF1F5F9)
val surfaceVariantDark = Color(0xFF334155) // slate-700
val onSurfaceVariantDark = Color(0xFF94A3B8) // slate-400
val outlineDark = Color(0xFF475569) // slate-600
val outlineVariantDark = Color(0xFF334155)
val scrimDark = Color(0xFF000000)
val inverseSurfaceDark = Color(0xFFF1F5F9)
val inverseOnSurfaceDark = Color(0xFF0F172A)
val inversePrimaryDark = Color(0xFF3B82F6)
val surfaceDimDark = Color(0xFF0F172A)
val surfaceBrightDark = Color(0xFF1E293B)
val surfaceContainerLowestDark = Color(0xFF020617) // slate-950
val surfaceContainerLowDark = Color(0xFF0F172A)
val surfaceContainerDark = Color(0xFF1E293B)
val surfaceContainerHighDark = Color(0xFF334155)
val surfaceContainerHighestDark = Color(0xFF475569)

// Contrast Schemes - kept default logic but could be tuned if needed. 
// For now, I will comment them out or leave them as previous if I want to save space, 
// but since I am replacing a range, I should provide something or remove the High/Medium refs from the bottom.
// To keep it simple, I will remove the Medium/High contrast schemes from the structure usage 
// if I don't want to define them all manually, but the code below (LightColorScheme) doesn't use them.
// Wait, the Theme.kt MIGHT use them? No, Theme.kt only used LightColorScheme and DarkColorScheme.
// The params `mediumContrastLightColorScheme` etc are private vals in this file. 
// I will just stub them out to valid equivalent of Standard for now to avoid compilation errors if they are referenced inside this file (which they are just below).

val primaryLightMediumContrast = primaryLight
val onPrimaryLightMediumContrast = onPrimaryLight
val primaryContainerLightMediumContrast = primaryContainerLight
val onPrimaryContainerLightMediumContrast = onPrimaryContainerLight
val secondaryLightMediumContrast = secondaryLight
val onSecondaryLightMediumContrast = onSecondaryLight
val secondaryContainerLightMediumContrast = secondaryContainerLight
val onSecondaryContainerLightMediumContrast = onSecondaryContainerLight
val tertiaryLightMediumContrast = tertiaryLight
val onTertiaryLightMediumContrast = onTertiaryLight
val tertiaryContainerLightMediumContrast = tertiaryContainerLight
val onTertiaryContainerLightMediumContrast = onTertiaryContainerLight
val errorLightMediumContrast = errorLight
val onErrorLightMediumContrast = onErrorLight
val errorContainerLightMediumContrast = errorContainerLight
val onErrorContainerLightMediumContrast = onErrorContainerLight
val backgroundLightMediumContrast = backgroundLight
val onBackgroundLightMediumContrast = onBackgroundLight
val surfaceLightMediumContrast = surfaceLight
val onSurfaceLightMediumContrast = onSurfaceLight
val surfaceVariantLightMediumContrast = surfaceVariantLight
val onSurfaceVariantLightMediumContrast = onSurfaceVariantLight
val outlineLightMediumContrast = outlineLight
val outlineVariantLightMediumContrast = outlineVariantLight
val scrimLightMediumContrast = scrimLight
val inverseSurfaceLightMediumContrast = inverseSurfaceLight
val inverseOnSurfaceLightMediumContrast = inverseOnSurfaceLight
val inversePrimaryLightMediumContrast = inversePrimaryLight
val surfaceDimLightMediumContrast = surfaceDimLight
val surfaceBrightLightMediumContrast = surfaceBrightLight
val surfaceContainerLowestLightMediumContrast = surfaceContainerLowestLight
val surfaceContainerLowLightMediumContrast = surfaceContainerLowLight
val surfaceContainerLightMediumContrast = surfaceContainerLight
val surfaceContainerHighLightMediumContrast = surfaceContainerHighLight
val surfaceContainerHighestLightMediumContrast = surfaceContainerHighestLight

val primaryLightHighContrast = primaryLight
val onPrimaryLightHighContrast = onPrimaryLight
val primaryContainerLightHighContrast = primaryContainerLight
val onPrimaryContainerLightHighContrast = onPrimaryContainerLight
val secondaryLightHighContrast = secondaryLight
val onSecondaryLightHighContrast = onSecondaryLight
val secondaryContainerLightHighContrast = secondaryContainerLight
val onSecondaryContainerLightHighContrast = onSecondaryContainerLight
val tertiaryLightHighContrast = tertiaryLight
val onTertiaryLightHighContrast = onTertiaryLight
val tertiaryContainerLightHighContrast = tertiaryContainerLight
val onTertiaryContainerLightHighContrast = onTertiaryContainerLight
val errorLightHighContrast = errorLight
val onErrorLightHighContrast = onErrorLight
val errorContainerLightHighContrast = errorContainerLight
val onErrorContainerLightHighContrast = onErrorContainerLight
val backgroundLightHighContrast = backgroundLight
val onBackgroundLightHighContrast = onBackgroundLight
val surfaceLightHighContrast = surfaceLight
val onSurfaceLightHighContrast = onSurfaceLight
val surfaceVariantLightHighContrast = surfaceVariantLight
val onSurfaceVariantLightHighContrast = onSurfaceVariantLight
val outlineLightHighContrast = outlineLight
val outlineVariantLightHighContrast = outlineVariantLight
val scrimLightHighContrast = scrimLight
val inverseSurfaceLightHighContrast = inverseSurfaceLight
val inverseOnSurfaceLightHighContrast = inverseOnSurfaceLight
val inversePrimaryLightHighContrast = inversePrimaryLight
val surfaceDimLightHighContrast = surfaceDimLight
val surfaceBrightLightHighContrast = surfaceBrightLight
val surfaceContainerLowestLightHighContrast = surfaceContainerLowestLight
val surfaceContainerLowLightHighContrast = surfaceContainerLowLight
val surfaceContainerLightHighContrast = surfaceContainerLight
val surfaceContainerHighLightHighContrast = surfaceContainerHighLight
val surfaceContainerHighestLightHighContrast = surfaceContainerHighestLight

val primaryDarkMediumContrast = primaryDark
val onPrimaryDarkMediumContrast = onPrimaryDark
val primaryContainerDarkMediumContrast = primaryContainerDark
val onPrimaryContainerDarkMediumContrast = onPrimaryContainerDark
val secondaryDarkMediumContrast = secondaryDark
val onSecondaryDarkMediumContrast = onSecondaryDark
val secondaryContainerDarkMediumContrast = secondaryContainerDark
val onSecondaryContainerDarkMediumContrast = onSecondaryContainerDark
val tertiaryDarkMediumContrast = tertiaryDark
val onTertiaryDarkMediumContrast = onTertiaryDark
val tertiaryContainerDarkMediumContrast = tertiaryContainerDark
val onTertiaryContainerDarkMediumContrast = onTertiaryContainerDark
val errorDarkMediumContrast = errorDark
val onErrorDarkMediumContrast = onErrorDark
val errorContainerDarkMediumContrast = errorContainerDark
val onErrorContainerDarkMediumContrast = onErrorContainerDark
val backgroundDarkMediumContrast = backgroundDark
val onBackgroundDarkMediumContrast = onBackgroundDark
val surfaceDarkMediumContrast = surfaceDark
val onSurfaceDarkMediumContrast = onSurfaceDark
val surfaceVariantDarkMediumContrast = surfaceVariantDark
val onSurfaceVariantDarkMediumContrast = onSurfaceVariantDark
val outlineDarkMediumContrast = outlineDark
val outlineVariantDarkMediumContrast = outlineVariantDark
val scrimDarkMediumContrast = scrimDark
val inverseSurfaceDarkMediumContrast = inverseSurfaceDark
val inverseOnSurfaceDarkMediumContrast = inverseOnSurfaceDark
val inversePrimaryDarkMediumContrast = inversePrimaryDark
val surfaceDimDarkMediumContrast = surfaceDimDark
val surfaceBrightDarkMediumContrast = surfaceBrightDark
val surfaceContainerLowestDarkMediumContrast = surfaceContainerLowestDark
val surfaceContainerLowDarkMediumContrast = surfaceContainerLowDark
val surfaceContainerDarkMediumContrast = surfaceContainerDark
val surfaceContainerHighDarkMediumContrast = surfaceContainerHighDark
val surfaceContainerHighestDarkMediumContrast = surfaceContainerHighestDark

val primaryDarkHighContrast = primaryDark
val onPrimaryDarkHighContrast = onPrimaryDark
val primaryContainerDarkHighContrast = primaryContainerDark
val onPrimaryContainerDarkHighContrast = onPrimaryContainerDark
val secondaryDarkHighContrast = secondaryDark
val onSecondaryDarkHighContrast = onSecondaryDark
val secondaryContainerDarkHighContrast = secondaryContainerDark
val onSecondaryContainerDarkHighContrast = onSecondaryContainerDark
val tertiaryDarkHighContrast = tertiaryDark
val onTertiaryDarkHighContrast = onTertiaryDark
val tertiaryContainerDarkHighContrast = tertiaryContainerDark
val onTertiaryContainerDarkHighContrast = onTertiaryContainerDark
val errorDarkHighContrast = errorDark
val onErrorDarkHighContrast = onErrorDark
val errorContainerDarkHighContrast = errorContainerDark
val onErrorContainerDarkHighContrast = onErrorContainerDark
val backgroundDarkHighContrast = backgroundDark
val onBackgroundDarkHighContrast = onBackgroundDark
val surfaceDarkHighContrast = surfaceDark
val onSurfaceDarkHighContrast = onSurfaceDark
val surfaceVariantDarkHighContrast = surfaceVariantDark
val onSurfaceVariantDarkHighContrast = onSurfaceVariantDark
val outlineDarkHighContrast = outlineDark
val outlineVariantDarkHighContrast = outlineVariantDark
val scrimDarkHighContrast = scrimDark
val inverseSurfaceDarkHighContrast = inverseSurfaceDark
val inverseOnSurfaceDarkHighContrast = inverseOnSurfaceDark
val inversePrimaryDarkHighContrast = inversePrimaryDark
val surfaceDimDarkHighContrast = surfaceDimDark
val surfaceBrightDarkHighContrast = surfaceBrightDark
val surfaceContainerLowestDarkHighContrast = surfaceContainerLowestDark
val surfaceContainerLowDarkHighContrast = surfaceContainerLowDark
val surfaceContainerDarkHighContrast = surfaceContainerDark
val surfaceContainerHighDarkHighContrast = surfaceContainerHighDark
val surfaceContainerHighestDarkHighContrast = surfaceContainerHighestDark

val LightColorScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

val DarkColorScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)

private val mediumContrastLightColorScheme = lightColorScheme(
    primary = primaryLightMediumContrast,
    onPrimary = onPrimaryLightMediumContrast,
    primaryContainer = primaryContainerLightMediumContrast,
    onPrimaryContainer = onPrimaryContainerLightMediumContrast,
    secondary = secondaryLightMediumContrast,
    onSecondary = onSecondaryLightMediumContrast,
    secondaryContainer = secondaryContainerLightMediumContrast,
    onSecondaryContainer = onSecondaryContainerLightMediumContrast,
    tertiary = tertiaryLightMediumContrast,
    onTertiary = onTertiaryLightMediumContrast,
    tertiaryContainer = tertiaryContainerLightMediumContrast,
    onTertiaryContainer = onTertiaryContainerLightMediumContrast,
    error = errorLightMediumContrast,
    onError = onErrorLightMediumContrast,
    errorContainer = errorContainerLightMediumContrast,
    onErrorContainer = onErrorContainerLightMediumContrast,
    background = backgroundLightMediumContrast,
    onBackground = onBackgroundLightMediumContrast,
    surface = surfaceLightMediumContrast,
    onSurface = onSurfaceLightMediumContrast,
    surfaceVariant = surfaceVariantLightMediumContrast,
    onSurfaceVariant = onSurfaceVariantLightMediumContrast,
    outline = outlineLightMediumContrast,
    outlineVariant = outlineVariantLightMediumContrast,
    scrim = scrimLightMediumContrast,
    inverseSurface = inverseSurfaceLightMediumContrast,
    inverseOnSurface = inverseOnSurfaceLightMediumContrast,
    inversePrimary = inversePrimaryLightMediumContrast,
    surfaceDim = surfaceDimLightMediumContrast,
    surfaceBright = surfaceBrightLightMediumContrast,
    surfaceContainerLowest = surfaceContainerLowestLightMediumContrast,
    surfaceContainerLow = surfaceContainerLowLightMediumContrast,
    surfaceContainer = surfaceContainerLightMediumContrast,
    surfaceContainerHigh = surfaceContainerHighLightMediumContrast,
    surfaceContainerHighest = surfaceContainerHighestLightMediumContrast,
)

private val highContrastLightColorScheme = lightColorScheme(
    primary = primaryLightHighContrast,
    onPrimary = onPrimaryLightHighContrast,
    primaryContainer = primaryContainerLightHighContrast,
    onPrimaryContainer = onPrimaryContainerLightHighContrast,
    secondary = secondaryLightHighContrast,
    onSecondary = onSecondaryLightHighContrast,
    secondaryContainer = secondaryContainerLightHighContrast,
    onSecondaryContainer = onSecondaryContainerLightHighContrast,
    tertiary = tertiaryLightHighContrast,
    onTertiary = onTertiaryLightHighContrast,
    tertiaryContainer = tertiaryContainerLightHighContrast,
    onTertiaryContainer = onTertiaryContainerLightHighContrast,
    error = errorLightHighContrast,
    onError = onErrorLightHighContrast,
    errorContainer = errorContainerLightHighContrast,
    onErrorContainer = onErrorContainerLightHighContrast,
    background = backgroundLightHighContrast,
    onBackground = onBackgroundLightHighContrast,
    surface = surfaceLightHighContrast,
    onSurface = onSurfaceLightHighContrast,
    surfaceVariant = surfaceVariantLightHighContrast,
    onSurfaceVariant = onSurfaceVariantLightHighContrast,
    outline = outlineLightHighContrast,
    outlineVariant = outlineVariantLightHighContrast,
    scrim = scrimLightHighContrast,
    inverseSurface = inverseSurfaceLightHighContrast,
    inverseOnSurface = inverseOnSurfaceLightHighContrast,
    inversePrimary = inversePrimaryLightHighContrast,
    surfaceDim = surfaceDimLightHighContrast,
    surfaceBright = surfaceBrightLightHighContrast,
    surfaceContainerLowest = surfaceContainerLowestLightHighContrast,
    surfaceContainerLow = surfaceContainerLowLightHighContrast,
    surfaceContainer = surfaceContainerLightHighContrast,
    surfaceContainerHigh = surfaceContainerHighLightHighContrast,
    surfaceContainerHighest = surfaceContainerHighestLightHighContrast,
)

private val mediumContrastDarkColorScheme = darkColorScheme(
    primary = primaryDarkMediumContrast,
    onPrimary = onPrimaryDarkMediumContrast,
    primaryContainer = primaryContainerDarkMediumContrast,
    onPrimaryContainer = onPrimaryContainerDarkMediumContrast,
    secondary = secondaryDarkMediumContrast,
    onSecondary = onSecondaryDarkMediumContrast,
    secondaryContainer = secondaryContainerDarkMediumContrast,
    onSecondaryContainer = onSecondaryContainerDarkMediumContrast,
    tertiary = tertiaryDarkMediumContrast,
    onTertiary = onTertiaryDarkMediumContrast,
    tertiaryContainer = tertiaryContainerDarkMediumContrast,
    onTertiaryContainer = onTertiaryContainerDarkMediumContrast,
    error = errorDarkMediumContrast,
    onError = onErrorDarkMediumContrast,
    errorContainer = errorContainerDarkMediumContrast,
    onErrorContainer = onErrorContainerDarkMediumContrast,
    background = backgroundDarkMediumContrast,
    onBackground = onBackgroundDarkMediumContrast,
    surface = surfaceDarkMediumContrast,
    onSurface = onSurfaceDarkMediumContrast,
    surfaceVariant = surfaceVariantDarkMediumContrast,
    onSurfaceVariant = onSurfaceVariantDarkMediumContrast,
    outline = outlineDarkMediumContrast,
    outlineVariant = outlineVariantDarkMediumContrast,
    scrim = scrimDarkMediumContrast,
    inverseSurface = inverseSurfaceDarkMediumContrast,
    inverseOnSurface = inverseOnSurfaceDarkMediumContrast,
    inversePrimary = inversePrimaryDarkMediumContrast,
    surfaceDim = surfaceDimDarkMediumContrast,
    surfaceBright = surfaceBrightDarkMediumContrast,
    surfaceContainerLowest = surfaceContainerLowestDarkMediumContrast,
    surfaceContainerLow = surfaceContainerLowDarkMediumContrast,
    surfaceContainer = surfaceContainerDarkMediumContrast,
    surfaceContainerHigh = surfaceContainerHighDarkMediumContrast,
    surfaceContainerHighest = surfaceContainerHighestDarkMediumContrast,
)

private val highContrastDarkColorScheme = darkColorScheme(
    primary = primaryDarkHighContrast,
    onPrimary = onPrimaryDarkHighContrast,
    primaryContainer = primaryContainerDarkHighContrast,
    onPrimaryContainer = onPrimaryContainerDarkHighContrast,
    secondary = secondaryDarkHighContrast,
    onSecondary = onSecondaryDarkHighContrast,
    secondaryContainer = secondaryContainerDarkHighContrast,
    onSecondaryContainer = onSecondaryContainerDarkHighContrast,
    tertiary = tertiaryDarkHighContrast,
    onTertiary = onTertiaryDarkHighContrast,
    tertiaryContainer = tertiaryContainerDarkHighContrast,
    onTertiaryContainer = onTertiaryContainerDarkHighContrast,
    error = errorDarkHighContrast,
    onError = onErrorDarkHighContrast,
    errorContainer = errorContainerDarkHighContrast,
    onErrorContainer = onErrorContainerDarkHighContrast,
    background = backgroundDarkHighContrast,
    onBackground = onBackgroundDarkHighContrast,
    surface = surfaceDarkHighContrast,
    onSurface = onSurfaceDarkHighContrast,
    surfaceVariant = surfaceVariantDarkHighContrast,
    onSurfaceVariant = onSurfaceVariantDarkHighContrast,
    outline = outlineDarkHighContrast,
    outlineVariant = outlineVariantDarkHighContrast,
    scrim = scrimDarkHighContrast,
    inverseSurface = inverseSurfaceDarkHighContrast,
    inverseOnSurface = inverseOnSurfaceDarkHighContrast,
    inversePrimary = inversePrimaryDarkHighContrast,
    surfaceDim = surfaceDimDarkHighContrast,
    surfaceBright = surfaceBrightDarkHighContrast,
    surfaceContainerLowest = surfaceContainerLowestDarkHighContrast,
    surfaceContainerLow = surfaceContainerLowDarkHighContrast,
    surfaceContainer = surfaceContainerDarkHighContrast,
    surfaceContainerHigh = surfaceContainerHighDarkHighContrast,
    surfaceContainerHighest = surfaceContainerHighestDarkHighContrast,
)

@Immutable
data class ColorFamily(
    val color: Color,
    val onColor: Color,
    val colorContainer: Color,
    val onColorContainer: Color
)

val unspecified_scheme = ColorFamily(
    Color.Unspecified, Color.Unspecified, Color.Unspecified, Color.Unspecified
)