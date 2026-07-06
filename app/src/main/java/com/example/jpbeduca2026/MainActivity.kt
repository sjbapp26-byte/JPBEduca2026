package com.example.jpbeduca2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.jpbeduca2026.Navegacion.NavegacionApp
import com.example.jpbeduca2026.ui.theme.JPBEDUCATheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JPBEDUCATheme {
                NavegacionApp()
            }
        }
    }
}
