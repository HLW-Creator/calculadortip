package net_hchg.calculadortip.UI.Theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val TipColorScheme = lightColorScheme(
    primary = DarkText,
    surface = PinkBackground,
    onSurface = DarkText
)

@Composable
fun TipCalculatorTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = TipColorScheme, content = content)
}