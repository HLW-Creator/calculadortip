package net_hchg.calculadortip

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import net_hchg.calculadortip.UI.TipCalculatorScreen

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Calculate Tip") {
        TipCalculatorScreen()
    }
}