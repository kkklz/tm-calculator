package com.example.tm_z1.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tm_z1.domain.CalcMode
import com.example.tm_z1.domain.Ops
import com.example.tm_z1.ui.viewmodel.CalculatorViewModel

@Composable
fun CalculatorScreen(
    mode: CalcMode,
    onBack: () -> Unit,
    viewModel: CalculatorViewModel = viewModel()
) {
    val state by viewModel.ui.collectAsState()
    val context = LocalContext.current
    val isAdvanced = mode == CalcMode.ADVANCED

    val screenModifier = Modifier
        .fillMaxSize()
        .padding(8.dp)

    LaunchedEffect(state.errorMessage) {
        val msg = state.errorMessage ?: return@LaunchedEffect
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
        viewModel.consumeError()
    }

    Column(
        modifier = screenModifier.padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = onBack) { Text("Wstecz") }
            Text(
                modifier = Modifier.weight(1f),
                text = if (mode == CalcMode.SIMPLE) "Tryb: Prosty" else "Tryb: Zaawansowany",
                style = MaterialTheme.typography.titleSmall,
                textAlign = TextAlign.End
            )
        }

        Text(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            text = state.display,
            style = MaterialTheme.typography.displaySmall,
            textAlign = TextAlign.End
        )

        if (isAdvanced) {
            AdvancedPad(viewModel, modifier = Modifier.fillMaxWidth())
        }
        BasicPad(viewModel, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
private fun BasicPad(vm: CalculatorViewModel, modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            Key("AC", Modifier.weight(1f)) { vm.onAllClear() }
            Key("C/CE", Modifier.weight(1f)) { vm.onClearEntry() }
            Key("+/-", Modifier.weight(1f)) { vm.onToggleSign() }
            Key("/", Modifier.weight(1f)) { vm.onBinaryOp(Ops.DIV) }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            Key("7", Modifier.weight(1f)) { vm.onDigit('7') }
            Key("8", Modifier.weight(1f)) { vm.onDigit('8') }
            Key("9", Modifier.weight(1f)) { vm.onDigit('9') }
            Key("*", Modifier.weight(1f)) { vm.onBinaryOp(Ops.MUL) }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            Key("4", Modifier.weight(1f)) { vm.onDigit('4') }
            Key("5", Modifier.weight(1f)) { vm.onDigit('5') }
            Key("6", Modifier.weight(1f)) { vm.onDigit('6') }
            Key("-", Modifier.weight(1f)) { vm.onBinaryOp(Ops.SUB) }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            Key("1", Modifier.weight(1f)) { vm.onDigit('1') }
            Key("2", Modifier.weight(1f)) { vm.onDigit('2') }
            Key("3", Modifier.weight(1f)) { vm.onDigit('3') }
            Key("+", Modifier.weight(1f)) { vm.onBinaryOp(Ops.ADD) }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            Key("0", Modifier.weight(2f)) { vm.onDigit('0') }
            Key(".", Modifier.weight(1f)) { vm.onDot() }
            Key("=", Modifier.weight(1f)) { vm.onEquals() }
        }
    }
}

@Composable
private fun AdvancedPad(vm: CalculatorViewModel, modifier: Modifier = Modifier) {

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            Key("sin", Modifier.weight(1f)) { vm.onSin() }
            Key("cos", Modifier.weight(1f)) { vm.onCos() }
            Key("tan", Modifier.weight(1f)) { vm.onTan() }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            Key("ln", Modifier.weight(1f)) { vm.onLn() }
            Key("log", Modifier.weight(1f)) { vm.onLog10() }
            Key("sqrt", Modifier.weight(1f)) { vm.onSqrt() }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            Key("%", Modifier.weight(1f)) { vm.onPercent() }
            Key("x^2", Modifier.weight(1f)) { vm.onSquare() }
            Key("x^y", Modifier.weight(1f)) { vm.onBinaryOp(Ops.POW_Y) }
        }
    }
}

@Composable
private fun Key(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        modifier = modifier,
        onClick = onClick,
    ) {
        Text(text = text, style = MaterialTheme.typography.bodyMedium)
    }
}