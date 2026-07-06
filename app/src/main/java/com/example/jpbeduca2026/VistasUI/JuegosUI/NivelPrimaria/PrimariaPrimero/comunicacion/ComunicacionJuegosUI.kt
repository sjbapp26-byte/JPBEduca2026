package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.ui.draw.shadow
import androidx.compose.material.icons.filled.Timer
import com.example.jpbeduca2026.Utils.GameLogic
import com.example.jpbeduca2026.Modelo.PreguntaQuiz
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComprensionLectoraUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val lecturas = remember { GameLogic.generarPreguntasComunicacion(viewModel.grado, viewModel.nivelActual) }
    
    var index by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var win by remember { mutableStateOf(false) }
    var isDefeat by remember { mutableStateOf(false) }

    val totalSeconds = when {
        viewModel.grado.contains("1") || viewModel.grado.contains("2") -> 3 * 60
        else -> 4 * 60
    }
    var timeLeft by remember { mutableIntStateOf(totalSeconds) }

    LaunchedEffect(win, isDefeat) {
        if (!win && !isDefeat) {
            while (timeLeft > 0) {
                kotlinx.coroutines.delay(1000)
                timeLeft--
            }
            if (timeLeft == 0) isDefeat = true
        }
    }

    val mainBgColor = Color(0xFF1A237E)

    Scaffold(
        topBar = { 
            CenterAlignedTopAppBar(
                title = { Text("COMPRENSIÓN LECTORA", fontWeight = FontWeight.Black, color = White) }, 
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = mainBgColor)
            ) 
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(mainBgColor)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Timer Card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                    Icon(Icons.Default.Timer, null, tint = if(timeLeft < 30) Color.Red else mainBgColor)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "TIEMPO: ${timeLeft / 60}:${(timeLeft % 60).toString().padStart(2, '0')}", 
                        color = if(timeLeft < 30) Color.Red else mainBgColor, 
                        fontWeight = FontWeight.Black,
                        fontSize = 18.sp
                    )
                }
            }

            if (lecturas.isNotEmpty() && index < lecturas.size) {
                val current = lecturas[index]
                Card(
                    modifier = Modifier.fillMaxWidth().shadow(8.dp, RoundedCornerShape(24.dp)), 
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = White)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("LEE CON ATENCIÓN:", color = Color.Gray, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(current.pregunta, fontSize = 20.sp, fontWeight = FontWeight.Black, color = Color.Black)
                    }
                }
                
                Spacer(modifier = Modifier.height(30.dp))
                
                current.opciones.forEachIndexed { i, opt ->
                    Button(
                        onClick = {
                            if (i == current.respuestaCorrecta) score += 10
                            if (index < lecturas.size - 1) index++ else win = true
                        }, 
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).height(60.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = White.copy(alpha = 0.2f))
                    ) {
                        Text(opt, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = White)
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                Text("Pregunta ${index + 1} de ${lecturas.size}", color = White.copy(alpha = 0.7f), fontWeight = FontWeight.Bold)
            }
        }
    }
    
    if (win) {
        val estrellas = if(score >= 80) 3 else if(score >= 50) 2 else 1
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Comprensión Lectora", puntaje = score, estrellas = estrellas, curso = "Comunicación"), "DOCENTE_ID", viewModel.nombreCompleto, "Buena Comprensión") {_,_->}
        }
        VentanaVictoria("¡GRAN LECTOR!", score, estrellas, "Entiendes muy bien los textos narrativos.", onReintentar = { index = 0; score = 0; win = false; timeLeft = totalSeconds }, onSalir = onBack)
    }

    if (isDefeat) {
        VentanaVictoria("¡OH NO!", 0, 0, "Se acabó el tiempo. ¡Sigue practicando!", onReintentar = { index = 0; score = 0; isDefeat = false; timeLeft = totalSeconds }, onSalir = onBack, esVictoria = false)
    }
}
