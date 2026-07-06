package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.arte

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.shadow
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.Utils.GameLogic
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PintoresFamososUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val preguntas = remember { GameLogic.generarPreguntasArteFamosos().take(5) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var win by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("PINTORES FAMOSOS", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF673AB7), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFEDE7F6))) {
            if (currentIndex < preguntas.size) {
                val q = preguntas[currentIndex]
                Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = White),
                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {
                        Text(q.pregunta, modifier = Modifier.padding(24.dp), fontSize = 22.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center)
                    }
                    
                    q.opciones.forEachIndexed { index, opt ->
                        Button(
                            onClick = {
                                if (index == q.respuestaCorrecta) score += 20
                                if (currentIndex < preguntas.size - 1) currentIndex++ else win = true
                            },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).height(60.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7))
                        ) {
                            Text(opt, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                    }
                    
                    Spacer(modifier = Modifier.weight(1f))
                    Text("Pregunta ${currentIndex + 1} de ${preguntas.size}", fontWeight = FontWeight.Bold, color = Color.Gray)
                }
            }
        }
    }

    if (win) {
        val finalScore = score
        val stars = if (finalScore >= 80) 3 else if (finalScore >= 60) 2 else 1
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(
                Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Pintores Famosos", puntaje = finalScore, estrellas = stars, curso = "Arte", nivelJugado = viewModel.nivelActual),
                "DOCENTE_ID", viewModel.nombreCompleto, "Conocedor de Arte"
            ) { _, _ -> }
        }
        VentanaVictoria(
            titulo = "¡ARTISTA MAESTRO!",
            puntaje = finalScore,
            estrellas = stars,
            mensaje = "Has demostrado gran conocimiento sobre los pintores famosos.",
            onReintentar = { currentIndex = 0; score = 0; win = false },
            onSalir = onBack
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EscultorSombrasUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val retos = remember { GameLogic.getEscultorSombrasReto(viewModel.nivelActual) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var win by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("ESCULTOR DE SOMBRAS", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF795548), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFEFEBE9))) {
            if (currentIndex < retos.size) {
                val reto = retos[currentIndex]
                Column(modifier = Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(reto.consigna, fontSize = 22.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center, color = Color(0xFF5D4037))
                    Spacer(modifier = Modifier.height(30.dp))
                    Box(
                        modifier = Modifier.size(200.dp).background(Color.Black, RoundedCornerShape(24.dp)).shadow(10.dp, RoundedCornerShape(24.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(reto.imagenBase, fontSize = 100.sp)
                    }
                    Spacer(modifier = Modifier.height(50.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        reto.opciones.forEachIndexed { index, opt ->
                            Button(
                                onClick = { 
                                    if(index == reto.respuestaCorrecta) score += 10
                                    if(currentIndex < retos.size - 1) currentIndex++ else win = true
                                },
                                modifier = Modifier.weight(1f).padding(horizontal = 4.dp).height(60.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF795548))
                            ) {
                                Text(opt, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }

    if (win) {
        VentanaVictoria("¡ESCULTOR LOGRADO!", score, 3, "Has identificado todas las sombras.", onReintentar = { currentIndex = 0; score = 0; win = false }, onSalir = onBack)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EspejoMagicoUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val retos = remember { GameLogic.getEspejoMagicoReto(viewModel.nivelActual) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var win by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("ESPEJO MÁGICO", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF009688), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFE0F2F1))) {
            if (currentIndex < retos.size) {
                val reto = retos[currentIndex]
                Column(modifier = Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(reto.consigna, fontSize = 22.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center, color = Color(0xFF00695C))
                    Spacer(modifier = Modifier.height(30.dp))
                    Text("🌓", fontSize = 120.sp)
                    Spacer(modifier = Modifier.height(40.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        reto.opciones.forEachIndexed { index, opt ->
                            Button(
                                onClick = { 
                                    if(index == reto.respuestaCorrecta) score += 10
                                    if(currentIndex < retos.size - 1) currentIndex++ else win = true
                                },
                                modifier = Modifier.weight(1f).padding(horizontal = 4.dp).height(60.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF009688))
                            ) {
                                Text(opt, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }

    if (win) {
        VentanaVictoria("¡REFLEJO PERFECTO!", score, 3, "Has completado los desafíos de simetría.", onReintentar = { currentIndex = 0; score = 0; win = false }, onSalir = onBack)
    }
}
