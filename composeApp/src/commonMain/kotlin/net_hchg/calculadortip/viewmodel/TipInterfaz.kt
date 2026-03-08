package net_hchg.calculadortip.viewmodel

import androidx.lifecycle.ViewModel
import net_hchg.calculadortip.Data.TipRepositorio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.round

data class TipUiState(
    val costo: String = "",
    val porcentaje: String = "",
    val redond: Boolean = false,
    val resultado: String = "0.00"
)

class TipCalculatorViewModel(
    private val repositorio: TipRepositorio = TipRepositorio()
) : ViewModel() {

    private val _uiState = MutableStateFlow(TipUiState())
    val uiState: StateFlow<TipUiState> = _uiState.asStateFlow()

    init {
        println("LOG: ViewModel Creado")
    }

    fun onBillAmountChange(value: String) {
        _uiState.update { it.copy(costo = value) }
        calculate()
    }

    fun onTipPercentageChange(value: String) {
        _uiState.update { it.copy(porcentaje = value) }
        calculate()
    }

    fun onRoundUpChange(value: Boolean) {
        _uiState.update { it.copy(redond = value) }
        calculate()
    }

    private fun calculate() {
        val amount = _uiState.value.costo.toDoubleOrNull() ?: 0.0
        val percent = _uiState.value.porcentaje.toDoubleOrNull() ?: 0.0
        val result = repositorio.calculateTip(amount, percent, _uiState.value.redond)
        val formattedResult = (round(result * 100) / 100).toString()
        _uiState.update { it.copy(resultado = formattedResult) }
    }

    override fun onCleared() {
        super.onCleared()
        println("LOG: ViewModel destruido (onCleared)")
    }
}