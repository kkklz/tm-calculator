package com.example.tm_z1.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.tm_z1.domain.Ops
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.cos
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

data class CalcUiState(
    val display: String = "0",
    val pendingOp: Ops? = null,
    val acc: Double? = null,
    val waitingForNewNumber: Boolean = true,
    val ceClicked: Boolean = false,
    val errorMessage: String? = null
)

class CalculatorViewModel : ViewModel() {

    private val _ui = MutableStateFlow(CalcUiState())
    val ui: StateFlow<CalcUiState> = _ui.asStateFlow()

    fun consumeError() {
        val s = _ui.value
        _ui.value = s.copy(errorMessage = null)
    }

    fun onDigit(d: Char) {
        val s = _ui.value
        val newText = if (s.waitingForNewNumber || s.display == "0") d.toString() else s.display + d
        _ui.value = s.copy(display = newText, waitingForNewNumber = false, ceClicked = false, errorMessage = null)
    }

    fun onDot() {
        val s = _ui.value

        if (s.display.contains('.')) {
            return
        }

        if (s.waitingForNewNumber && s.pendingOp != null) {
            _ui.value = s.copy(display = "0.", waitingForNewNumber = false, ceClicked = false, errorMessage = null)
        } else if (s.waitingForNewNumber) {
            _ui.value = s.copy(display = s.display + ".", waitingForNewNumber = false, ceClicked = false, errorMessage = null)
        } else {
            _ui.value = s.copy(display = s.display + ".", ceClicked = false, errorMessage = null)
        }
    }

    fun onToggleSign() {
        val s = _ui.value
        if (s.waitingForNewNumber && s.pendingOp != null) {
            return
        }

        val text = s.display
        if (text == "0" || text == "0.") {
            return
        }

        val newText = if (text.startsWith("-")) text.drop(1) else "-$text"
        _ui.value = s.copy(display = newText, waitingForNewNumber = false, ceClicked = false, errorMessage = null)
    }

    fun onAllClear() {
        _ui.value = CalcUiState()
    }

    fun onClearEntry() {
        val s = _ui.value
        _ui.value = if (s.ceClicked) {
            CalcUiState()
        } else {
            s.copy(display = "0", waitingForNewNumber = true, ceClicked = true, errorMessage = null)
        }
    }

    fun onBinaryOp(op: Ops) {
        val s = _ui.value
        val current = s.display.toDoubleOrNull()
        if (current == null) {
            _ui.value = s.copy(errorMessage = "Błędna liczba")
            return
        }

        var newAcc = s.acc ?: current
        if (s.acc != null && s.pendingOp != null && !s.waitingForNewNumber) {
            val result = computeBinary(s.acc, current, s.pendingOp)
            if (result == null) {
                _ui.value = s.copy(errorMessage = "Błąd obliczeń")
                return
            }
            newAcc = result
        }

        _ui.value = s.copy(
            acc = newAcc,
            pendingOp = op,
            waitingForNewNumber = true,
            ceClicked = false,
            display = formatNumber(newAcc),
            errorMessage = null
        )
    }

    fun onEquals() {
        val s = _ui.value
        val op = s.pendingOp ?: return
        val acc = s.acc ?: return
        val current = s.display.toDoubleOrNull()
        if (current == null) {
            _ui.value = s.copy(errorMessage = "Błędna liczba")
            return
        }

        val result = computeBinary(acc, current, op)
        if (result == null) {
            _ui.value = s.copy(errorMessage = "Błąd obliczeń")
            return
        }

        _ui.value = s.copy(
            display = formatNumber(result),
            acc = null,
            pendingOp = null,
            waitingForNewNumber = true,
            ceClicked = false,
            errorMessage = null
        )
    }

    fun onPercent() {
        val s = _ui.value
        val number = s.display.toDoubleOrNull()
        if (number == null) {
            _ui.value = s.copy(errorMessage = "Błędna liczba")
            return
        }

        val percent = if (s.acc != null && s.pendingOp != null) {
            s.acc * number / 100.0
        } else {
            number / 100.0
        }

        _ui.value = s.copy(
            display = formatNumber(percent),
            waitingForNewNumber = true,
            ceClicked = false,
            errorMessage = null
        )
    }

    fun onSqrt() {
        runUnary("sqrt") { x -> if (x < 0.0) null else sqrt(x) }
    }

    fun onSquare() {
        runUnary("x^2") { x -> x * x }
    }

    fun onLn() {
        runUnary("ln") { x -> if (x <= 0.0) null else ln(x) }
    }

    fun onLog10() {
        runUnary("log") { x -> if (x <= 0.0) null else log10(x) }
    }

    fun onSin() {
        runUnary("sin") { x -> sin(degToRad(x)) }
    }

    fun onCos() {
        runUnary("cos") { x -> cos(degToRad(x)) }
    }

    fun onTan() {
        runUnary("tan") { x ->
            val value = tan(degToRad(x))
            if (value.isFinite()) value else null
        }
    }

    private fun runUnary(name: String, operation: (Double) -> Double?) {
        val s = _ui.value
        val number = s.display.toDoubleOrNull()
        if (number == null) {
            _ui.value = s.copy(errorMessage = "Błędna liczba")
            return
        }

        val result = operation(number)
        if (result == null) {
            _ui.value = s.copy(errorMessage = "Błędne dane dla $name")
            return
        }

        if (!result.isFinite()) {
            _ui.value = s.copy(errorMessage = "Błąd obliczeń")
            return
        }

        _ui.value = s.copy(display = formatNumber(result), waitingForNewNumber = true, ceClicked = false, errorMessage = null)
    }

    private fun computeBinary(a: Double, b: Double, op: Ops): Double? {
        val res = when (op) {
            Ops.ADD -> a + b
            Ops.SUB -> a - b
            Ops.MUL -> a * b
            Ops.DIV -> if (b == 0.0) return null else a / b
            Ops.POW_Y -> a.pow(b)
        }
        return if (res.isFinite()) res else null
    }

    private fun degToRad(deg: Double): Double = deg * Math.PI / 180.0

    private fun formatNumber(x: Double): String {
        val asLong = x.toLong()
        return if (x == asLong.toDouble()) asLong.toString() else x.toString()
    }
}