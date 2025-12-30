package org.onedroid.radiowave.app.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import radiowave.composeapp.generated.resources.Res
import radiowave.composeapp.generated.resources.product_sans_regular
import org.jetbrains.compose.resources.Font

@Composable
fun ProductSansFontFamily() = FontFamily(
    Font(Res.font.product_sans_regular, weight = FontWeight.Thin),
    Font(Res.font.product_sans_regular, weight = FontWeight.ExtraLight),
    Font(Res.font.product_sans_regular, weight = FontWeight.Light),
    Font(Res.font.product_sans_regular, weight = FontWeight.Normal),
    Font(Res.font.product_sans_regular, weight = FontWeight.Medium),
    Font(Res.font.product_sans_regular, weight = FontWeight.SemiBold),
    Font(Res.font.product_sans_regular, weight = FontWeight.Bold),
    Font(Res.font.product_sans_regular, weight = FontWeight.ExtraBold),
    Font(Res.font.product_sans_regular, weight = FontWeight.Black),
)

@Composable
fun AppTypography() = Typography().run {
    val fontFamily = ProductSansFontFamily()
    copy(
        displayLarge = displayLarge.copy(fontFamily = fontFamily),
        displayMedium = displayMedium.copy(fontFamily = fontFamily),
        displaySmall = displaySmall.copy(fontFamily = fontFamily),
        headlineLarge = headlineLarge.copy(fontFamily = fontFamily),
        headlineMedium = headlineMedium.copy(fontFamily = fontFamily),
        headlineSmall = headlineSmall.copy(fontFamily = fontFamily),
        titleLarge = titleLarge.copy(fontFamily = fontFamily),
        titleMedium = titleMedium.copy(fontFamily = fontFamily),
        titleSmall = titleSmall.copy(fontFamily = fontFamily),
        bodyLarge = bodyLarge.copy(fontFamily = fontFamily),
        bodyMedium = bodyMedium.copy(fontFamily = fontFamily),
        bodySmall = bodySmall.copy(fontFamily = fontFamily),
        labelLarge = labelLarge.copy(fontFamily = fontFamily),
        labelMedium = labelMedium.copy(fontFamily = fontFamily),
        labelSmall = labelSmall.copy(fontFamily = fontFamily)
    )
}