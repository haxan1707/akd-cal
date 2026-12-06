package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calculator.PropertyCalculatorViewModel
import com.example.ui.AldPropertyScreen
import com.example.ui.theme.AldPropertyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AldPropertyTheme {
                val calculatorViewModel: PropertyCalculatorViewModel = viewModel()
                AldPropertyScreen(viewModel = calculatorViewModel)
            }
        }
    }
}
