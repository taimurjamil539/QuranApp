package com.pasvex.quranapp.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

private val LightColors = lightColorScheme()
private val DarkColors = darkColorScheme()

@Composable
fun QuranAppTheme(
    darkTheme: Boolean = false,
    fontScalePercent: Int = 100,
    content: @Composable () -> Unit
) {
    val factor = (fontScalePercent.coerceIn(80, 140)) / 100f
    val scaledTypography = scaleTypography(MaterialTheme.typography, factor)

    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = scaledTypography,
        content = content
    )
}

private fun scaleTypography(base: Typography, factor: Float): Typography {
    fun TextStyle.scale(): TextStyle = copy(fontSize = fontSize.scaleBy(factor))
    return Typography(
        displayLarge = base.displayLarge.scale(),
        displayMedium = base.displayMedium.scale(),
        displaySmall = base.displaySmall.scale(),
        headlineLarge = base.headlineLarge.scale(),
        headlineMedium = base.headlineMedium.scale(),
        headlineSmall = base.headlineSmall.scale(),
        titleLarge = base.titleLarge.scale(),
        titleMedium = base.titleMedium.scale(),
        titleSmall = base.titleSmall.scale(),
        bodyLarge = base.bodyLarge.scale(),
        bodyMedium = base.bodyMedium.scale(),
        bodySmall = base.bodySmall.scale(),
        labelLarge = base.labelLarge.scale(),
        labelMedium = base.labelMedium.scale(),
        labelSmall = base.labelSmall.scale()
    )
}

private fun TextUnit.scaleBy(factor: Float): TextUnit {
    return if (this == TextUnit.Unspecified) this else (this.value * factor).sp
}
