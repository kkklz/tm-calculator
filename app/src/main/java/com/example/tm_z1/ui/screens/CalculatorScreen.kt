package com.example.tm_z1.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.platform.LocalConfiguration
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
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE

    val screenModifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 8.dp, vertical = 8.dp)

    LaunchedEffect(state.errorMessage) {
        val msg = state.errorMessage ?: return@LaunchedEffect
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
        viewModel.consumeError()
    }

    Column(
        modifier = screenModifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(Modifier.fillMaxWidth().padding(top = 18.dp)) {
            OutlinedButton(onClick = onBack) { Text("Wstecz") }
            Text(
                modifier = Modifier.weight(1f),
                text = if (mode == CalcMode.SIMPLE) "Tryb: Prosty" else "Tryb: Zaawansowany",
                style = if (isLandscape) MaterialTheme.typography.labelSmall else MaterialTheme.typography.titleSmall,
                textAlign = TextAlign.End
            )
        }

        Spacer(modifier = Modifier.weight(1f).height(8.dp))

        Text(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            text = state.display,
            style = if (isLandscape) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.displaySmall,
            textAlign = TextAlign.End
        )

        Column(
            modifier = Modifier.fillMaxWidth().padding(bottom = if (isLandscape) 16.dp else 24.dp),
            verticalArrangement = Arrangement.spacedBy(if (isLandscape) 2.dp else 4.dp)
        ) {
            if (isLandscape && isAdvanced) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    AdvancedPadLandscape(viewModel, modifier = Modifier.weight(1f))
                    BasicPadLandscape(viewModel, modifier = Modifier.weight(1.2f))
                }
            } else {
                if (isAdvanced) {
                    AdvancedPad(viewModel, modifier = Modifier.fillMaxWidth())
                }
                if (isLandscape) {
                    BasicPadLandscape(viewModel, modifier = Modifier.fillMaxWidth())
                } else {
                    BasicPad(viewModel, modifier = Modifier.fillMaxWidth())
                }
            }
        }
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
private fun BasicPadLandscape(vm: CalculatorViewModel, modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(1.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(1.dp)) {
            KeySmall("AC", Modifier.weight(1f)) { vm.onAllClear() }
            KeySmall("C/CE", Modifier.weight(1f)) { vm.onClearEntry() }
            KeySmall("+/-", Modifier.weight(1f)) { vm.onToggleSign() }
            KeySmall("/", Modifier.weight(1f)) { vm.onBinaryOp(Ops.DIV) }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(1.dp)) {
            KeySmall("7", Modifier.weight(1f)) { vm.onDigit('7') }
            KeySmall("8", Modifier.weight(1f)) { vm.onDigit('8') }
            KeySmall("9", Modifier.weight(1f)) { vm.onDigit('9') }
            KeySmall("*", Modifier.weight(1f)) { vm.onBinaryOp(Ops.MUL) }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(1.dp)) {
            KeySmall("4", Modifier.weight(1f)) { vm.onDigit('4') }
            KeySmall("5", Modifier.weight(1f)) { vm.onDigit('5') }
            KeySmall("6", Modifier.weight(1f)) { vm.onDigit('6') }
            KeySmall("-", Modifier.weight(1f)) { vm.onBinaryOp(Ops.SUB) }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(1.dp)) {
            KeySmall("1", Modifier.weight(1f)) { vm.onDigit('1') }
            KeySmall("2", Modifier.weight(1f)) { vm.onDigit('2') }
            KeySmall("3", Modifier.weight(1f)) { vm.onDigit('3') }
            KeySmall("+", Modifier.weight(1f)) { vm.onBinaryOp(Ops.ADD) }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(1.dp)) {
            KeySmall("0", Modifier.weight(2f)) { vm.onDigit('0') }
            KeySmall(".", Modifier.weight(1f)) { vm.onDot() }
            KeySmall("=", Modifier.weight(1f)) { vm.onEquals() }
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
private fun AdvancedPadLandscape(vm: CalculatorViewModel, modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(1.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(1.dp)) {
            KeySmall("sin", Modifier.weight(1f)) { vm.onSin() }
            KeySmall("cos", Modifier.weight(1f)) { vm.onCos() }
            KeySmall("tan", Modifier.weight(1f)) { vm.onTan() }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(1.dp)) {
            KeySmall("ln", Modifier.weight(1f)) { vm.onLn() }
            KeySmall("log", Modifier.weight(1f)) { vm.onLog10() }
            KeySmall("sqrt", Modifier.weight(1f)) { vm.onSqrt() }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(1.dp)) {
            KeySmall("%", Modifier.weight(1f)) { vm.onPercent() }
            KeySmall("x^2", Modifier.weight(1f)) { vm.onSquare() }
            KeySmall("x^y", Modifier.weight(1f)) { vm.onBinaryOp(Ops.POW_Y) }
        }
    }
}

@Composable
private fun Key(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        modifier = modifier.height(56.dp).padding(4.dp),
        onClick = onClick,
    ) {
        Text(text = text, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun KeySmall(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        modifier = modifier.height(40.dp).padding(1.dp),
        onClick = onClick,
    ) {
        Text(text = text, style = MaterialTheme.typography.labelSmall)
    }
}

