package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.comunicacion

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Utils.GameLogic
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RetoVisualUI(viewModel: AuthViewModel, tipoReto: String, onBack: () -> Unit) {
    val retos = remember { GameLogic.generarReto3Anios(tipoReto, viewModel.grado) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var showSuccess by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }

    val courseColor = Color(0xFF1565C0)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(tipoReto.uppercase(), fontWeight = FontWeight.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = courseColor, titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Brush.verticalGradient(listOf(courseColor, Color(0xFF0D47A1))))) {
            if (currentIndex < retos.size) {
                val reto = retos[currentIndex]
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(reto.consigna, fontSize = 22.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color.Black)
                            Spacer(modifier = Modifier.height(20.dp))
                            Text(reto.imagenBase, fontSize = 80.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(40.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        reto.opciones.forEachIndexed { index, opt ->
                            Card(
                                onClick = {
                                    if (index == reto.respuestaCorrecta) {
                                        score += 10
                                        showSuccess = true
                                    }
                                },
                                modifier = Modifier.size(100.dp),
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = White)
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                    Text(opt, fontSize = 50.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showSuccess) {
        AlertDialog(
            onDismissRequest = { },
            title = { Text("¡MUY BIEN!", fontWeight = FontWeight.Black) },
            text = { Text(retos[currentIndex].feedback) },
            confirmButton = {
                Button(onClick = {
                    showSuccess = false
                    if (currentIndex < retos.size - 1) {
                        currentIndex++
                    } else {
                        finished = true
                    }
                }) { Text("SIGUIENTE") }
            }
        )
    }
}
