package net_hchg.calculadortip.UI

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import net_hchg.calculadortip.UI.components.EditNumberField
import net_hchg.calculadortip.UI.Theme.TipCalculatorTheme
import net_hchg.calculadortip.viewmodel.TipCalculatorViewModel

@Composable
fun TipCalculatorScreen(
    vm: TipCalculatorViewModel = viewModel { TipCalculatorViewModel() }
) {
    val state by vm.uiState.collectAsState()

    TipCalculatorTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(horizontal = 32.dp),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Calculate Tip",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                EditNumberField(
                    label = "Bill Amount",
                    leadingIcon = Icons.Default.Money,
                    value = state.costo,
                    onValueChange = { vm.onBillAmountChange(it) }
                )

                Spacer(modifier = Modifier.height(24.dp))

                EditNumberField(
                    label = "Tip Percentage",
                    leadingIcon = Icons.Default.Percent,
                    value = state.porcentaje,
                    onValueChange = { vm.onTipPercentageChange(it) }
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Round up tip?")
                    Spacer(modifier = Modifier.weight(1f))
                    Switch(
                        checked = state.redond,
                        onCheckedChange = { vm.onRoundUpChange(it) }
                    )
                }

                Spacer(modifier = Modifier.height(48.dp))

                Text(
                    text = "Tip Amount: $${state.resultado}",
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}