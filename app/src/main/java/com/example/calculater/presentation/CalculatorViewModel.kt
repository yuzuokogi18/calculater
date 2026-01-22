package com.example.calculater.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CalculatorViewModel : ViewModel() {

    var display by mutableStateOf("0")
        private set

    private var firstNumber = 0.0
    private var operation = ""
    private var isNewNumber = true

    fun onNumber(number: String) {
        display =
            if (display == "0" || isNewNumber) {
                isNewNumber = false
                number
            } else {
                display + number
            }
    }

    fun onDecimal() {
        if (!display.contains(".")) {
            display += "."
            isNewNumber = false
        }
    }

    fun onOperation(op: String) {
        firstNumber = display.toDouble()
        operation = op
        isNewNumber = true
    }

    fun onEqual() {
        val secondNumber = display.toDouble()

        val result = when (operation) {
            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "×" -> firstNumber * secondNumber
            "÷" -> if (secondNumber != 0.0) firstNumber / secondNumber else 0.0
            else -> secondNumber
        }

        display = if (result % 1 == 0.0) {
            result.toInt().toString()
        } else {
            result.toString()
        }

        isNewNumber = true
    }

    fun onClear() {
        display = "0"
        firstNumber = 0.0
        operation = ""
        isNewNumber = true
    }
}
