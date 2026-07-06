package com.example.jpbeduca2026.Estilos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.jpbeduca2026.ui.theme.DarkGreen
import com.example.jpbeduca2026.ui.theme.MainGreen
import com.example.jpbeduca2026.ui.theme.AccentYellow

@Composable
fun FondoGradiente(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        DarkGreen,         // Arriba: Verde Oscuro
                        MainGreen,         // Medio: Verde Principal
                        AccentYellow.copy(alpha = 0.35f) // Abajo: Semi-Amarillo suave
                    )
                )
            )
    ) {
        content()
    }
}
