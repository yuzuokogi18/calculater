package com.example.calculater.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = hiltViewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = viewModel.display,
            fontSize = 40.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.End
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row { CalcButton("C") { viewModel.onClear() } }

        Row {
            CalcButton("7") { viewModel.onNumber("7") }
            CalcButton("8") { viewModel.onNumber("8") }
            CalcButton("9") { viewModel.onNumber("9") }
            CalcButton("÷") { viewModel.onOperation("÷") }
        }

        Row {
            CalcButton("4") { viewModel.onNumber("4") }
            CalcButton("5") { viewModel.onNumber("5") }
            CalcButton("6") { viewModel.onNumber("6") }
            CalcButton("×") { viewModel.onOperation("×") }
        }

        Row {
            CalcButton("1") { viewModel.onNumber("1") }
            CalcButton("2") { viewModel.onNumber("2") }
            CalcButton("3") { viewModel.onNumber("3") }
            CalcButton("-") { viewModel.onOperation("-") }
        }

        Row {
            CalcButton("0") { viewModel.onNumber("0") }
            CalcButton(".") { viewModel.onDecimal() }
            CalcButton("=") { viewModel.onEqual() }
            CalcButton("+") { viewModel.onOperation("+") }
        }
    }
}
@Composable
fun CalcButton(text: String, onClick: () -> Unit) {
    Button(
        modifier = Modifier
            .padding(4.dp)
            .size(80.dp),
        onClick = onClick
    ) {
        Text(text, fontSize = 20.sp)
    }
}
