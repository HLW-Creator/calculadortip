package net_hchg.calculadortip.Data

import kotlin.math.ceil

class TipRepositorio {
    fun calculateTip(amount: Double, tipPercent: Double, roundUp: Boolean): Double {
        var tip = tipPercent / 100 * amount
        if (roundUp) {
            tip = ceil(tip)
        }
        return tip
    }
}