package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.matematica

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.BorderStroke
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay
import kotlin.math.pow
import kotlin.math.sqrt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompletarOperacionUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val totalPreguntas = 10 
    var preguntaActual by remember { mutableIntStateOf(1) }
    var aciertos by remember { mutableIntStateOf(0) }
    var op1 by remember { mutableStateOf("") }
    var op2 by remember { mutableStateOf("") }
    var operacionSymbol by remember { mutableStateOf("+") }
    var resultadoEsperado by remember { mutableStateOf("") }
    var valorFaltantePos by remember { mutableIntStateOf(0) }
    
    var userInput by remember { mutableStateOf("") }
    var isCorrect by remember { mutableStateOf<Boolean?>(null) }
    var showResultAnim by remember { mutableStateOf(false) }
    var gameOver by remember { mutableStateOf(false) }

    fun generarPregunta() {
        val grado = viewModel.grado
        val ops = mutableListOf("+", "-")
        
        // Para inicial, mantenemos números muy bajos
        val isInicial = grado.contains("3") || grado.contains("4") || grado.contains("5")
        
        val op = ops.random()
        operacionSymbol = op
        
        if (isInicial) {
            when (op) {
                "+" -> {
                    val n1 = (1..3).random(); val n2 = (1..2).random()
                    op1 = n1.toString(); op2 = n2.toString(); resultadoEsperado = (n1 + n2).toString()
                }
                "-" -> {
                    val n1 = (2..4).random(); val n2 = (1..(n1-1)).random()
                    op1 = n1.toString(); op2 = n2.toString(); resultadoEsperado = (n1 - n2).toString()
                }
            }
        } else {
            // Lógica para otros grados si fuera necesario, pero este UI es de Inicial
            when (op) {
                "+" -> {
                    val n1 = (1..20).random(); val n2 = (1..20).random()
                    op1 = n1.toString(); op2 = n2.toString(); resultadoEsperado = (n1 + n2).toString()
                }
                "-" -> {
                    val n1 = (10..30).random(); val n2 = (1..10).random()
                    op1 = n1.toString(); op2 = n2.toString(); resultadoEsperado = (n1 - n2).toString()
                }
            }
        }
        
        valorFaltantePos = (0..2).random()
        userInput = ""
        isCorrect = null
    }

    fun resetGame() {
        preguntaActual = 1
        aciertos = 0
        gameOver = false
        generarPregunta()
    }

    LaunchedEffect(Unit) { generarPregunta() }

    val bgGradient = Brush.verticalGradient(listOf(Color(0xFF006064), Color(0xFF00838F)))

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("OPERACIÓN FALTANTE", fontWeight = FontWeight.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF006064), titleContentColor = White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(bgGradient)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LinearProgressIndicator(
                progress = { preguntaActual.toFloat() / totalPreguntas },
                modifier = Modifier.fillMaxWidth().height(12.dp),
                color = AccentYellow,
                trackColor = White.copy(alpha = 0.2f)
            )
            
            Spacer(modifier = Modifier.height(30.dp))
            
            Text("NIVEL: ${viewModel.nivelActual.uppercase()}", fontWeight = FontWeight.Black, color = White, fontSize = 14.sp)
            Text("DESAFÍO $preguntaActual DE $totalPreguntas", fontSize = 24.sp, fontWeight = FontWeight.Black, color = AccentYellow)
            
            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.padding(16.dp).fillMaxWidth().shadow(15.dp, RoundedCornerShape(30.dp)),
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = White)
            ) {
                Column(modifier = Modifier.padding(vertical = 50.dp, horizontal = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
                        CajaEntradaOperacion(valor = op1, esFaltante = valorFaltantePos == 0, input = userInput, onValueChange = { userInput = it })
                        Text(" $operacionSymbol ", fontSize = 40.sp, fontWeight = FontWeight.Black, color = Color(0xFF006064))
                        CajaEntradaOperacion(valor = op2, esFaltante = valorFaltantePos == 1, input = userInput, onValueChange = { userInput = it })
                        Text(" = ", fontSize = 40.sp, fontWeight = FontWeight.Black, color = Color(0xFF006064))
                        CajaEntradaOperacion(valor = resultadoEsperado, esFaltante = valorFaltantePos == 2, input = userInput, onValueChange = { userInput = it })
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
            
            Button(
                onClick = {
                    val correctVal = when(valorFaltantePos) { 0 -> op1; 1 -> op2; else -> resultadoEsperado }
                    if (userInput.trim() == correctVal) { aciertos++; isCorrect = true } else { isCorrect = false }
                    showResultAnim = true
                },
                enabled = userInput.isNotEmpty() && isCorrect == null,
                modifier = Modifier.fillMaxWidth(0.85f).height(75.dp).shadow(10.dp, RoundedCornerShape(25.dp)),
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AccentYellow)
            ) {
                Text("COMPROBAR RESULTADO", fontWeight = FontWeight.Black, fontSize = 20.sp, color = Color(0xFF006064))
            }
            
            AnimatedVisibility(visible = showResultAnim) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Spacer(modifier = Modifier.height(25.dp))
                    Text(
                        if (isCorrect == true) "¡EXCELENTE! ✨" else "¡ERA: ${when(valorFaltantePos){0->op1; 1->op2; else->resultadoEsperado}}!",
                        fontSize = 32.sp, fontWeight = FontWeight.Black, color = if (isCorrect == true) AccentYellow else Color(0xFFFF5252), textAlign = TextAlign.Center
                    )
                    
                    LaunchedEffect(showResultAnim) {
                        delay(2000)
                        if (preguntaActual < totalPreguntas) {
                            preguntaActual++
                            generarPregunta()
                            showResultAnim = false
                        } else {
                            gameOver = true
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(50.dp))
            
            TextButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.Logout, null, tint = White.copy(alpha = 0.7f))
                Spacer(modifier = Modifier.width(8.dp))
                Text("ABANDONAR RETO", color = White.copy(alpha = 0.7f), fontWeight = FontWeight.Bold)
            }
        }
    }

    if (gameOver) {
        val points = aciertos * 20
        val stars = when {
            aciertos == totalPreguntas -> 3
            aciertos >= totalPreguntas * 0.7 -> 2
            aciertos >= totalPreguntas * 0.4 -> 1
            else -> 0
        }
        
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(
                Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Completar Operación", puntaje = points, estrellas = stars, nivelJugado = viewModel.grado, curso = "Matemática"),
                docenteId = "DOCENTE_ID",
                estudianteNombre = viewModel.nombreCompleto,
                actividadTitulo = "¡Desafío de Operaciones Completado!"
            ) { _, _ -> }
        }

        VentanaVictoria(
            titulo = "¡DESAFÍO LOGRADO!",
            puntaje = points,
            estrellas = stars,
            mensaje = "Lograste $aciertos de $totalPreguntas correctas.",
            onReintentar = { resetGame() },
            onSalir = onBack
        )
    }
}

@Composable
fun CajaEntradaOperacion(valor: String, esFaltante: Boolean, input: String, onValueChange: (String) -> Unit) {
    if (esFaltante) {
        OutlinedTextField(
            value = input,
            onValueChange = { onValueChange(it) },
            modifier = Modifier.width(100.dp),
            textStyle = TextStyle(fontSize = 32.sp, textAlign = TextAlign.Center, fontWeight = FontWeight.Black, color = Color(0xFF006064)),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentYellow, unfocusedBorderColor = Color.LightGray, focusedContainerColor = Color(0xFFF1F8E9)),
            shape = RoundedCornerShape(15.dp)
        )
    } else {
        Text(text = valor, fontSize = 42.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black, modifier = Modifier.padding(horizontal = 8.dp))
    }
}

@Composable
fun VictoryDialogCompletar(aciertos: Int, total: Int, viewModel: AuthViewModel, onBack: () -> Unit, onPlayAgain: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    val points = aciertos * 20
    val stars = when {
        aciertos == total -> 3
        aciertos >= total * 0.7 -> 2
        aciertos >= total * 0.4 -> 1
        else -> 0
    }
    
    LaunchedEffect(Unit) {
        manejador.registrarPuntaje(
            Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Completar Operación", puntaje = points, estrellas = stars, nivelJugado = viewModel.grado, curso = "Matemática"),
            docenteId = "DOCENTE_ID",
            estudianteNombre = viewModel.nombreCompleto,
            actividadTitulo = "¡Desafío de Operaciones Completado!"
        ) { _, _ -> }
    }

    Dialog(onDismissRequest = {}) {
        Card(shape = RoundedCornerShape(35.dp), colors = CardDefaults.cardColors(containerColor = White), modifier = Modifier.fillMaxWidth().padding(10.dp).border(6.dp, Brush.linearGradient(listOf(AccentYellow, MainGreen)), RoundedCornerShape(35.dp))) {
            Column(modifier = Modifier.padding(30.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("¡DESAFÍO LOGRADO!", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color(0xFF006064), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(15.dp))
                Icon(Icons.Default.EmojiEvents, null, tint = AccentYellow, modifier = Modifier.size(100.dp))
                Spacer(modifier = Modifier.height(10.dp))
                Text("Lograste $aciertos de $total", fontWeight = FontWeight.Black, fontSize = 24.sp, color = MainGreen)

                Row(modifier = Modifier.padding(vertical = 15.dp)) {
                    repeat(3) { i -> Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = if (i < stars) AccentYellow else Color.LightGray, modifier = Modifier.size(45.dp).shadow(if(i < stars) 10.dp else 0.dp, CircleShape)) }
                }

                Card(colors = CardDefaults.cardColors(containerColor = MainGreen.copy(0.1f)), shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(15.dp).fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                        Text("GANASTE: ", fontWeight = FontWeight.Bold, color = Color.DarkGray)
                        Text("+$points Puntos", fontWeight = FontWeight.Black, color = MainGreen)
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))
                Button(onClick = onPlayAgain, modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(20.dp), colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) {
                    Icon(Icons.Default.Replay, null); Spacer(modifier = Modifier.width(10.dp)); Text("INTENTAR DE NUEVO", fontWeight = FontWeight.Black)
                }
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(20.dp), border = BorderStroke(2.dp, Color.Red)) {
                    Text("VOLVER AL MENÚ", fontWeight = FontWeight.Black, color = Color.Red)
                }
            }
        }
    }
}
