package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Modelo.*
import com.example.jpbeduca2026.Utils.GameLogic
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizJuegoUI(viewModel: AuthViewModel, curso: String, nivel: String = "Básico", onBack: () -> Unit) {
    var questions by remember { mutableStateOf<List<PreguntaQuiz>>(emptyList()) }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var showResults by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableIntStateOf(-1) }
    var isAnswered by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableIntStateOf(if (nivel == "Básico") 20 else if (nivel == "Intermedio") 15 else 10) }

    val gradientBg = if(curso == "Matemática") {
        Brush.verticalGradient(listOf(Color(0xFF1A237E), Color(0xFF311B92)))
    } else if(curso == "Ciencia y Ambiente") {
        Brush.verticalGradient(listOf(Color(0xFF1B5E20), Color(0xFF388E3C)))
    } else if(curso == "Religión") {
        Brush.verticalGradient(listOf(Color(0xFF795548), Color(0xFF5D4037)))
    } else if(curso == "Inglés") {
        Brush.verticalGradient(listOf(Color(0xFFB71C1C), Color(0xFFD32F2F)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFF0D47A1), Color(0xFF1976D2)))
    }

    LaunchedEffect(Unit) {
        questions = when(curso) {
            "Matemática" -> GameLogic.generarPreguntasMatematicas(viewModel.grado, nivel)
            "Ciencia y Ambiente" -> GameLogic.generarPreguntasCiencia(viewModel.grado, nivel)
            "Religión" -> GameLogic.generarPreguntasReligion(viewModel.grado, nivel)
            "Inglés" -> GameLogic.generarPreguntasIngles(nivel)
            "Arte" -> GameLogic.generarPreguntasArte(nivel)
            else -> GameLogic.generarPreguntasComunicacion(viewModel.grado, nivel)
        }
    }

    LaunchedEffect(currentQuestionIndex, isAnswered) {
        if (!isAnswered && !showResults && questions.isNotEmpty()) {
            timeLeft = 20
            while (timeLeft > 0 && !isAnswered) {
                delay(1000)
                timeLeft--
            }
            if (timeLeft == 0 && !isAnswered) isAnswered = true 
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("QUIZ: $curso".uppercase(), fontWeight = FontWeight.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = if(curso == "Matemática") Color(0xFF1A237E) else if(curso == "Religión") Color(0xFF795548) else Color(0xFF0D47A1), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(gradientBg)) {
            if (showResults) {
                PantallaResultadosQuiz(score, questions.size, viewModel, curso, onBack)
            } else if (questions.isNotEmpty()) {
                val currentQuestion = questions[currentQuestionIndex]
                Column(modifier = Modifier.fillMaxSize().padding(20.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("PREGUNTA ${currentQuestionIndex + 1}/${questions.size}", fontWeight = FontWeight.Black, color = AccentYellow, fontSize = 18.sp)
                        Card(colors = CardDefaults.cardColors(containerColor = White.copy(alpha = 0.2f)), shape = RoundedCornerShape(12.dp)) {
                            Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Timer, null, tint = if(timeLeft < 5) Color.Red else AccentYellow)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("$timeLeft s", color = if(timeLeft < 5) Color.Red else White, fontWeight = FontWeight.Black, fontSize = 20.sp)
                            }
                        }
                    }
                    LinearProgressIndicator(progress = { (currentQuestionIndex + 1).toFloat() / questions.size }, modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp).height(12.dp).clip(RoundedCornerShape(6.dp)), color = AccentYellow, trackColor = White.copy(alpha = 0.2f))
                    Spacer(modifier = Modifier.height(20.dp))
                    Card(modifier = Modifier.fillMaxWidth().shadow(15.dp, RoundedCornerShape(24.dp)), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                        Column(modifier = Modifier.padding(30.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = currentQuestion.pregunta, fontSize = 24.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center, color = Color(0xFF1A237E), lineHeight = 30.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(30.dp))
                    currentQuestion.opciones.forEachIndexed { index, opcion ->
                        val isCorrect = index == currentQuestion.respuestaCorrecta
                        val bgColor = when {
                            !isAnswered -> White
                            isCorrect -> Color(0xFFC8E6C9)
                            selectedOption == index -> Color(0xFFFFCDD2)
                            else -> White.copy(alpha = 0.8f)
                        }
                        Card(
                            onClick = { if (!isAnswered) selectedOption = index },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).height(75.dp),
                            shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = bgColor), elevation = CardDefaults.cardElevation(4.dp),
                            border = if (selectedOption == index) BorderStroke(3.dp, Color(0xFF311B92)) else null
                        ) {
                            Row(modifier = Modifier.padding(horizontal = 20.dp).fillMaxHeight(), verticalAlignment = Alignment.CenterVertically) {
                                Surface(color = if (selectedOption == index) Color(0xFF311B92) else Color(0xFFE0E0E0), shape = CircleShape, modifier = Modifier.size(40.dp)) {
                                    Box(contentAlignment = Alignment.Center) { Text("${'A' + index}", color = if (selectedOption == index) White else Color.Black, fontWeight = FontWeight.Black, fontSize = 20.sp) }
                                }
                                Spacer(modifier = Modifier.width(20.dp))
                                Text(opcion, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
                                Spacer(modifier = Modifier.weight(1f))
                                if (isAnswered && isCorrect) Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50), modifier = Modifier.size(32.dp))
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(40.dp))
                    Button(
                        onClick = {
                            if (!isAnswered) {
                                if (selectedOption != -1) {
                                    isAnswered = true
                                    if (selectedOption == currentQuestion.respuestaCorrecta) score += 10
                                }
                            } else {
                                if (currentQuestionIndex < questions.size - 1) {
                                    currentQuestionIndex++; selectedOption = -1; isAnswered = false
                                } else showResults = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(65.dp).shadow(10.dp, RoundedCornerShape(20.dp)),
                        shape = RoundedCornerShape(20.dp), colors = ButtonDefaults.buttonColors(containerColor = AccentYellow), enabled = selectedOption != -1 || isAnswered
                    ) {
                        Text(text = if (!isAnswered) "COMPROBAR" else if (currentQuestionIndex < questions.size - 1) "SIGUIENTE PREGUNTA" else "VER RESULTADOS", fontWeight = FontWeight.Black, fontSize = 18.sp, color = Color(0xFF1A237E))
                    }
                    Spacer(modifier = Modifier.height(30.dp))
                    Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.8f)), shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth(0.5f).height(55.dp)) {
                        Icon(Icons.AutoMirrored.Filled.Logout, null, tint = White); Spacer(modifier = Modifier.width(8.dp)); Text("SALIR", fontWeight = FontWeight.Bold)
                    }
                }
            } else CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = AccentYellow)
        }
    }
}

@Composable
fun PantallaResultadosQuiz(score: Int, total: Int, viewModel: AuthViewModel, curso: String, onBack: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    val porcentaje = (score.toFloat() / (total * 10) * 100).toInt()
    val stars = when {
        porcentaje == 100 -> 3
        porcentaje >= 70 -> 2
        porcentaje >= 40 -> 1
        else -> 0
    }

    LaunchedEffect(Unit) {
        if (stars == 3) {
            val nivelActualCurso = viewModel.nivelesPorCurso[curso] ?: "Básico"
            when (nivelActualCurso) {
                "Básico" -> viewModel.subirNivel(curso, "Intermedio")
                "Intermedio" -> viewModel.subirNivel(curso, "Avanzado")
            }
        }
        manejador.registrarPuntaje(
            Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Quiz $curso", puntaje = score, estrellas = stars, nivelJugado = viewModel.nivelesPorCurso[curso] ?: "Básico", curso = curso),
            docenteId = "DOCENTE_ID", estudianteNombre = viewModel.nombreCompleto, actividadTitulo = "Quiz de $curso (${viewModel.grado})"
        ) { _, _ -> }
    }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("¡RETO COMPLETADO!", fontSize = 32.sp, fontWeight = FontWeight.Black, color = White)
        Spacer(modifier = Modifier.height(30.dp))
        Icon(Icons.Default.EmojiEvents, null, modifier = Modifier.size(120.dp), tint = AccentYellow)
        Spacer(modifier = Modifier.height(30.dp))
        Row { repeat(3) { i -> Icon(Icons.Default.Star, null, modifier = Modifier.size(70.dp), tint = if (i < stars) AccentYellow else Color.White.copy(alpha = 0.3f)) } }
        Spacer(modifier = Modifier.height(40.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(30.dp), colors = CardDefaults.cardColors(containerColor = White), elevation = CardDefaults.cardElevation(15.dp)) {
            Column(modifier = Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("TU PUNTAJE", fontSize = 18.sp, color = GrayText, fontWeight = FontWeight.Bold)
                Text("$score / ${total * 10}", fontSize = 55.sp, fontWeight = FontWeight.Black, color = Color(0xFF1A237E))
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = when(stars) { 3 -> "¡ERES UN GENIO!"; 2 -> "¡MUY BIEN!"; 1 -> "¡BUEN INTENTO!"; else -> "¡SIGUE PRACTICANDO!" }, textAlign = TextAlign.Center, fontWeight = FontWeight.Black, color = MainGreen, fontSize = 20.sp)
            }
        }
        Spacer(modifier = Modifier.height(50.dp))
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth().height(65.dp), shape = RoundedCornerShape(20.dp), colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) {
            Text("CONTINUAR", fontWeight = FontWeight.Black, fontSize = 22.sp)
        }
    }
}
