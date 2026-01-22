package com.example.calculater

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.calculater.presentation.CalculatorScreen
import com.example.calculater.ui.theme.CalculaterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculaterTheme {
                CalculatorScreen()
            }
        }
    }
}
