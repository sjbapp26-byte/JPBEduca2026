package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.matematica

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Replay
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
import androidx.compose.ui.window.Dialog
import com.example.jpbeduca2026.Modelo.*
import com.example.jpbeduca2026.Utils.GameLogic
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizMatematicoUI(viewModel: AuthViewModel, curso: String, nivel: String = "Básico", onBack: () -> Unit) {
    var questions by remember { mutableStateOf<List<PreguntaQuiz>>(emptyList()) }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var showResults by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableIntStateOf(-1) }
    var isAnswered by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableIntStateOf(if (nivel == "Básico") 20 else if (nivel == "Intermedio") 15 else 10) }

    val courseColor = when {
        curso.contains("Matemática", true) || curso.contains("Matematica", true) -> Color(0xFF1A237E)
        curso.contains("Comunicación", true) || curso.contains("Comunicacion", true) -> Color(0xFF1565C0)
        curso.contains("Ciencia", true) -> Color(0xFF00796B)
        curso.contains("Arte", true) -> Color(0xFF9C27B0)
        else -> Color(0xFF311B92)
    }

    val gradientBg = Brush.verticalGradient(listOf(courseColor, courseColor.copy(alpha = 0.8f)))

    fun fetchQuestions() {
        questions = when {
            curso.contains("Comunicación", true) || curso.contains("Comunicacion", true) -> GameLogic.generarPreguntasComunicacion(viewModel.grado, nivel)
            curso.contains("Ciencia", true) -> GameLogic.generarPreguntasCiencia(viewModel.grado, nivel)
            curso.contains("Arte", true) -> GameLogic.generarPreguntasArte(nivel)
            else -> GameLogic.generarPreguntasMatematicas(viewModel.grado, nivel)
        }
    }

    fun resetGame() {
        currentQuestionIndex = 0
        score = 0
        showResults = false
        selectedOption = -1
        isAnswered = false
        timeLeft = if (nivel == "Básico") 20 else if (nivel == "Intermedio") 15 else 10
        fetchQuestions()
    }

    LaunchedEffect(Unit) {
        fetchQuestions()
    }

    LaunchedEffect(currentQuestionIndex, isAnswered) {
        if (!isAnswered && !showResults && questions.isNotEmpty()) {
            timeLeft = 20
            while (timeLeft > 0 && !isAnswered) {
                delay(1000)
                timeLeft--
            }
            if (timeLeft == 0 && !isAnswered) {
                isAnswered = true 
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("QUIZ: $curso".uppercase(), fontWeight = FontWeight.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = courseColor, titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(gradientBg)) {
            if (questions.isNotEmpty()) {
                val currentQuestion = questions[currentQuestionIndex]

                Column(
                    modifier = Modifier.fillMaxSize().padding(20.dp).verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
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

                    LinearProgressIndicator(
                        progress = { if(questions.isNotEmpty()) (currentQuestionIndex + 1).toFloat() / questions.size else 0f },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp).height(12.dp).clip(RoundedCornerShape(6.dp)),
                        color = AccentYellow,
                        trackColor = White.copy(alpha = 0.2f)
                    )

                    if (currentQuestion.guiaAudio.isNotEmpty()) {
                        Text(
                            text = currentQuestion.guiaAudio,
                            color = AccentYellow,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth().shadow(15.dp, RoundedCornerShape(24.dp)),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = White),
                    ) {
                        Column(modifier = Modifier.padding(30.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = currentQuestion.pregunta,
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Black,
                                textAlign = TextAlign.Center,
                                color = courseColor,
                                lineHeight = 38.sp
                            )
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
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = bgColor),
                            elevation = CardDefaults.cardElevation(4.dp),
                            border = if (selectedOption == index) BorderStroke(3.dp, Color(0xFF311B92)) else null
                        ) {
                            Row(modifier = Modifier.padding(horizontal = 20.dp).fillMaxHeight(), verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    color = if (selectedOption == index) Color(0xFF311B92) else Color(0xFFE0E0E0),
                                    shape = CircleShape,
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text("${'A' + index}", color = if (selectedOption == index) White else Color.Black, fontWeight = FontWeight.Black, fontSize = 20.sp)
                                    }
                                }
                                Spacer(modifier = Modifier.width(20.dp))
                                Text(opcion, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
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
                                    currentQuestionIndex++
                                    selectedOption = -1
                                    isAnswered = false
                                } else {
                                    showResults = true
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(65.dp).shadow(10.dp, RoundedCornerShape(20.dp)),
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentYellow),
                        enabled = selectedOption != -1 || isAnswered
                    ) {
                        Text(
                            text = if (!isAnswered) "COMPROBAR" else if (currentQuestionIndex < questions.size - 1) "SIGUIENTE PREGUNTA" else "VER RESULTADOS FINALES", 
                            fontWeight = FontWeight.Black, 
                            fontSize = 18.sp,
                            color = Color(0xFF1A237E)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(30.dp))
                    
                    Button(
                        onClick = onBack,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.8f)),
                        shape = RoundedCornerShape(15.dp),
                        modifier = Modifier.fillMaxWidth(0.5f).height(55.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Logout, null, tint = White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("SALIR", fontWeight = FontWeight.Bold)
                    }
                }
            } else {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = AccentYellow)
            }
        }
    }

    if (showResults) {
        VictoryDialogQuiz(score, questions.size, viewModel, curso, nivel, onBack = onBack, onPlayAgain = { resetGame() })
    }
}

@Composable
fun VictoryDialogQuiz(score: Int, total: Int, viewModel: AuthViewModel, curso: String, nivel: String, onBack: () -> Unit, onPlayAgain: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    val porcentaje = (score.toFloat() / (total * 10) * 100).toInt()
    val stars = when {
        porcentaje == 100 -> 3
        porcentaje >= 70 -> 2
        porcentaje >= 40 -> 1
        else -> 0
    }
    val points = score * 5

    LaunchedEffect(Unit) {
        manejador.registrarPuntaje(
            Puntaje(
                estudianteUid = viewModel.currentUid,
                juegoTipo = "Quiz $curso",
                puntaje = points,
                estrellas = stars,
                nivelJugado = "$nivel",
                curso = curso
            ),
            docenteId = "DOCENTE_ID",
            estudianteNombre = viewModel.nombreCompleto,
            actividadTitulo = "Quiz de $curso ($nivel)"
        ) { _, _ -> }
    }

    Dialog(onDismissRequest = {}) {
        Card(
            shape = RoundedCornerShape(35.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            modifier = Modifier.fillMaxWidth().padding(10.dp).border(6.dp, Brush.linearGradient(listOf(AccentYellow, MainGreen)), RoundedCornerShape(35.dp))
        ) {
            Column(
                modifier = Modifier.padding(30.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("¡FIN DEL QUIZ!", fontSize = 30.sp, fontWeight = FontWeight.Black, color = Color(0xFF1A237E), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(15.dp))
                
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.EmojiEvents, null, tint = AccentYellow, modifier = Modifier.size(100.dp))
                    Text("🏆", fontSize = 40.sp, modifier = Modifier.offset(y = (-40).dp))
                }
                
                Spacer(modifier = Modifier.height(10.dp))
                Text("Aciertos: $score / ${total * 10}", fontWeight = FontWeight.Black, fontSize = 24.sp, color = MainGreen)
                Text(
                    text = when(stars) {
                        3 -> "¡PERFECTO! ERES UN GENIO"
                        2 -> "¡GENIAL! CASI PERFECTO"
                        1 -> "¡BIEN! PUEDES MEJORAR"
                        else -> "¡SIGUE PRACTICANDO!"
                    },
                    fontSize = 16.sp, color = Color.Gray, fontWeight = FontWeight.Bold
                )
                
                Row(modifier = Modifier.padding(vertical = 15.dp)) {
                    repeat(3) { i ->
                        Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = if (i < stars) AccentYellow else Color.LightGray, modifier = Modifier.size(45.dp).shadow(if(i < stars) 10.dp else 0.dp, CircleShape))
                    }
                }
                
                Card(colors = CardDefaults.cardColors(containerColor = MainGreen.copy(0.1f)), shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(15.dp).fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                        Text("RECOMPENSA: ", fontWeight = FontWeight.Bold, color = Color.DarkGray)
                        Text("+$points Puntos", fontWeight = FontWeight.Black, color = MainGreen)
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))
                Button(
                    onClick = onPlayAgain, 
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MainGreen)
                ) {
                    Icon(Icons.Default.Replay, null)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("JUGAR OTRA RONDA", fontWeight = FontWeight.Black, fontSize = 16.sp)
                }
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = onBack, 
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(2.dp, Color.Red)
                ) {
                    Text("SALIR AL MENÚ", fontWeight = FontWeight.Black, fontSize = 16.sp, color = Color.Red)
                }
            }
        }
    }
}
