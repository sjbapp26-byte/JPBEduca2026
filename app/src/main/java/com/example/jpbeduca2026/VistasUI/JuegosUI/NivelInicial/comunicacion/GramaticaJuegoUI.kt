package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.comunicacion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Modelo.PreguntaQuiz
import com.example.jpbeduca2026.Utils.GameLogic
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GramaticaJuegoUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    var questions by remember { mutableStateOf<List<PreguntaQuiz>>(emptyList()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableIntStateOf(-1) }
    var isAnswered by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        questions = GameLogic.getGrammarQuestions(viewModel.nivelActual)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("GRAMÁTICA PRO", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF6A1B9A), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Brush.verticalGradient(listOf(Color(0xFF6A1B9A), Color(0xFF8E24AA))))) {
            if (isFinished) {
                PantallaResultadosQuiz(score, questions.size, viewModel, "Comunicación", viewModel.nivelActual, onBack)
            } else if (questions.isNotEmpty()) {
                val current = questions[currentIndex]
                Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Reto ${currentIndex + 1} de ${questions.size}", color = AccentYellow, fontWeight = FontWeight.Black, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(20.dp))
                    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                        Text(text = current.pregunta, modifier = Modifier.padding(24.dp), fontSize = 22.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color.Black)
                    }
                    Spacer(modifier = Modifier.height(30.dp))
                    current.opciones.forEachIndexed { index, opt ->
                        val isCorrect = index == current.respuestaCorrecta
                        val color = when {
                            !isAnswered -> White
                            isCorrect -> Color(0xFFC8E6C9)
                            selectedOption == index -> Color(0xFFFFCDD2)
                            else -> White.copy(alpha = 0.8f)
                        }
                        Card(
                            onClick = { if (!isAnswered) selectedOption = index },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).height(70.dp),
                            shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = color)
                        ) {
                            Row(modifier = Modifier.padding(horizontal = 20.dp).fillMaxHeight(), verticalAlignment = Alignment.CenterVertically) {
                                Text(opt, fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color.DarkGray)
                                Spacer(modifier = Modifier.weight(1f))
                                if (isAnswered && isCorrect) Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50))
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(40.dp))
                    Button(
                        onClick = {
                            if (!isAnswered) {
                                if (selectedOption != -1) {
                                    isAnswered = true
                                    if (selectedOption == current.respuestaCorrecta) score += 10
                                }
                            } else {
                                if (currentIndex < questions.size - 1) {
                                    currentIndex++; selectedOption = -1; isAnswered = false
                                } else isFinished = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(20.dp), colors = ButtonDefaults.buttonColors(containerColor = AccentYellow), enabled = selectedOption != -1 || isAnswered
                    ) {
                        Text(if (!isAnswered) "VERIFICAR" else "CONTINUAR", fontWeight = FontWeight.Black, color = Color.Black)
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    TextButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.Logout, null, tint = White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("SALIR", color = White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
