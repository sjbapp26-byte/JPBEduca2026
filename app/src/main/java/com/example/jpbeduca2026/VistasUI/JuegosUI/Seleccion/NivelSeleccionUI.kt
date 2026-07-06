package com.example.jpbeduca2026.VistasUI.JuegosUI.Seleccion

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*

@Composable
fun NivelSeleccionUI(
    curso: String,
    viewModel: AuthViewModel,
    onBack: () -> Unit,
    onNivelSelected: (String) -> Unit
) {
    val nivelActual = viewModel.nivelesPorCurso[curso] ?: "Básico"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF1F5F3))
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(listOf(DarkGreen, MainGreen)),
                    shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                )
                .padding(top = 45.dp, start = 20.dp, end = 20.dp, bottom = 25.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.background(White.copy(alpha = 0.2f), CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver", tint = White)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Configurar".uppercase(), color = White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text("Dificultad", color = White, fontSize = 24.sp, fontWeight = FontWeight.Black)
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Surface(
                color = MainGreen.copy(alpha = 0.1f),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("🎯", fontSize = 28.sp)
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Área: $curso", fontWeight = FontWeight.Black, color = DarkGreen)
                        Text("Selecciona el nivel de reto que deseas hoy", fontSize = 12.sp, color = GrayText)
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(30.dp))
            
            Text(
                "¿Qué tan lejos quieres llegar?", 
                fontSize = 18.sp, 
                fontWeight = FontWeight.ExtraBold, 
                color = DarkGreen,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))

            // Lógica de desbloqueo basada en puntajes reales del mismo curso
            val juegosBasicoTresEstrellas = viewModel.puntajesEstudiante
                .filter { it.curso == curso && it.nivelJugado.contains("Básico") && it.estrellas == 3 }
                .map { it.juegoTipo }
                .distinct()
                .size

            val juegosIntermedioTresEstrellas = viewModel.puntajesEstudiante
                .filter { it.curso == curso && it.nivelJugado.contains("Intermedio") && it.estrellas == 3 }
                .map { it.juegoTipo }
                .distinct()
                .size

            BotonNivelPro("Básico", "Aprende los fundamentos", MainGreen, true) { onNivelSelected("Básico") }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            val intermedioHabilitado = juegosBasicoTresEstrellas >= 1 || nivelActual == "Intermedio" || nivelActual == "Avanzado"
            BotonNivelPro(
                "Intermedio", 
                if (!intermedioHabilitado) "Gana 3 estrellas en 1 juego de Básico" else "Aumenta la velocidad y dificultad",
                Color(0xFF1565C0), 
                intermedioHabilitado
            ) { onNivelSelected("Intermedio") }

            Spacer(modifier = Modifier.height(16.dp))

            val avanzadoHabilitado = (juegosIntermedioTresEstrellas >= 3 && intermedioHabilitado) || nivelActual == "Avanzado"
            BotonNivelPro(
                "Avanzado", 
                if (!avanzadoHabilitado) "Gana 3 estrellas en 3 juegos de Intermedio" else "Desafío total para expertos",
                Color(0xFFC62828), 
                avanzadoHabilitado
            ) { onNivelSelected("Avanzado") }
            
            Spacer(modifier = Modifier.height(40.dp))
            
            Surface(
                color = AccentYellow.copy(alpha = 0.1f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.padding(horizontal = 20.dp)
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, null, tint = AccentYellow, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        "Al obtener 100 puntos en un juego, recibes las 3 estrellas del nivel.", 
                        fontSize = 11.sp, 
                        color = DarkGreen, 
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun BotonNivelPro(titulo: String, subtitulo: String, color: Color, habilitado: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .clickable(enabled = habilitado) { onClick() },
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = if (habilitado) White else Color(0xFFE0E0E0)),
        elevation = CardDefaults.cardElevation(if (habilitado) 4.dp else 0.dp),
        border = if (habilitado) null else BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = if (habilitado) color.copy(alpha = 0.1f) else Color.Gray.copy(alpha = 0.1f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.size(60.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        if (habilitado) Icons.Default.WorkspacePremium else Icons.Default.Lock, 
                        null, 
                        tint = if (habilitado) color else Color.Gray, 
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(20.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(titulo, color = if (habilitado) DarkGreen else Color.Gray, fontSize = 20.sp, fontWeight = FontWeight.Black)
                Text(subtitulo, color = GrayText, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
            
            if (habilitado) {
                Row {
                    repeat(3) { Icon(Icons.Default.Star, null, tint = AccentYellow.copy(alpha = 0.3f), modifier = Modifier.size(18.dp)) }
                }
            }
        }
    }
}
