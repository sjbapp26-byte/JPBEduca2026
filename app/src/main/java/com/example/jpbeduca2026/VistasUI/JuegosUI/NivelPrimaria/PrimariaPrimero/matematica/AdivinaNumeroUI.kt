package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.matematica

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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.BorderStroke
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Replay
import androidx.compose.ui.window.Dialog
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdivinaNumeroUI(viewModel: AuthViewModel, curso: String, nivel: String = "Básico", onBack: () -> Unit) {
    val rangeMax = when(nivel) {
        "Básico" -> 20
        "Intermedio" -> 50
        "Avanzado" -> 100
        else -> 100
    }
    var secretNumber by remember { mutableIntStateOf((1..rangeMax).random()) }
    var guess by remember { mutableStateOf("") }
    var hint by remember { mutableStateOf("¡ADIVINA EL NÚMERO MÁGICO!") }
    var subHint by remember { mutableStateOf("La esfera vidente conoce el secreto...") }
    var attempts by remember { mutableIntStateOf(0) }
    var gameOver by remember { mutableStateOf(false) }
    
    var minRange by remember { mutableIntStateOf(1) }
    var maxRange by remember { mutableIntStateOf(rangeMax) }

    val gradientBackground = Brush.verticalGradient(
        colors = listOf(Color(0xFF1A237E), Color(0xFF311B92), Color(0xFF4A148C))
    )

    fun resetGame() {
        secretNumber = (1..rangeMax).random()
        guess = ""
        hint = "¡ADIVINA EL NÚMERO MÁGICO!"
        subHint = "La esfera vidente conoce el secreto..."
        attempts = 0
        gameOver = false
        minRange = 1
        maxRange = rangeMax
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("ESFERA VIDENTE: $curso", fontWeight = FontWeight.Black, fontSize = 20.sp, letterSpacing = 1.sp) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF1A237E), titleContentColor = White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(gradientBackground)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(30.dp))
            
            // Rango de búsqueda
            Card(
                modifier = Modifier.padding(horizontal = 20.dp).fillMaxWidth(),
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = White.copy(alpha = 0.15f)),
                border = BorderStroke(2.dp, AccentYellow.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("MÍN", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = AccentYellow)
                        Text("$minRange", fontSize = 28.sp, fontWeight = FontWeight.Black, color = White)
                    }
                    Box(modifier = Modifier.weight(1f).height(6.dp).padding(horizontal = 15.dp).clip(CircleShape).background(White.copy(alpha = 0.2f))) {
                        Box(modifier = Modifier.fillMaxWidth().height(6.dp).background(Brush.horizontalGradient(listOf(AccentYellow, MainGreen)))) 
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("MÁX", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = AccentYellow)
                        Text("$maxRange", fontSize = 28.sp, fontWeight = FontWeight.Black, color = White)
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
            
            // Esfera Vidente
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(200.dp)
                    .shadow(30.dp, CircleShape)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0xFFE1F5FE), Color(0xFF03A9F4), Color(0xFF0D47A1)),
                            radius = 300f
                        ),
                        shape = CircleShape
                    )
                    .border(4.dp, White.copy(alpha = 0.4f), CircleShape)
            ) {
                Text("🔮", fontSize = 100.sp)
                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .offset(y = (-20).dp, x = (-20).dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(White.copy(alpha = 0.4f), Color.Transparent)
                            ),
                            shape = CircleShape
                        )
                )
            }
            
            Spacer(modifier = Modifier.height(40.dp))
            
            Card(
                modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth(),
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = White.copy(alpha = 0.95f)),
                elevation = CardDefaults.cardElevation(15.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = hint, fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color(0xFF1A237E), textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = subHint, fontSize = 16.sp, color = Color.DarkGray, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(modifier = Modifier.height(40.dp))

            if (!gameOver) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = guess,
                        onValueChange = { if(it.length <= 3 && it.all { c -> c.isDigit() }) guess = it },
                        modifier = Modifier.width(140.dp).height(100.dp),
                        shape = RoundedCornerShape(25.dp),
                        textStyle = androidx.compose.ui.text.TextStyle(textAlign = TextAlign.Center, fontSize = 45.sp, fontWeight = FontWeight.Black, color = Color(0xFF1A237E)),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentYellow, unfocusedBorderColor = White, focusedContainerColor = White, unfocusedContainerColor = White.copy(alpha = 0.9f))
                    )
                    
                    Spacer(modifier = Modifier.width(16.dp))

                    Button(
                        onClick = {
                            val num = guess.toIntOrNull()
                            if (num != null) {
                                attempts++
                                when {
                                    num < secretNumber -> {
                                        hint = "¡MÁS ALTO! ⬆️"
                                        subHint = "El número secreto es mayor que $num"
                                        if (num >= minRange) minRange = num + 1
                                    }
                                    num > secretNumber -> {
                                        hint = "¡MÁS BAJO! ⬇️"
                                        subHint = "El número secreto es menor que $num"
                                        if (num <= maxRange) maxRange = num - 1
                                    }
                                    else -> { gameOver = true }
                                }
                                guess = ""
                            }
                        },
                        modifier = Modifier.size(100.dp).shadow(10.dp, CircleShape),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = AccentYellow),
                        enabled = guess.isNotEmpty()
                    ) {
                        Text("OK", fontWeight = FontWeight.Black, fontSize = 24.sp, color = Color(0xFF1A237E))
                    }
                }
                
                Spacer(modifier = Modifier.height(30.dp))
                
                Surface(color = White.copy(alpha = 0.2f), shape = RoundedCornerShape(15.dp), modifier = Modifier.padding(bottom = 20.dp)) {
                    Text("INTENTOS: $attempts", fontSize = 18.sp, fontWeight = FontWeight.Black, color = White, modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp))
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            
            TextButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.Logout, null, tint = White.copy(0.7f))
                Spacer(modifier = Modifier.width(8.dp))
                Text("ABANDONAR JUEGO", color = White.copy(0.7f), fontWeight = FontWeight.Bold)
            }
            
            Spacer(modifier = Modifier.height(50.dp))
        }
    }

    if (gameOver) {
        VictoryDialog(attempts, secretNumber, viewModel, curso, nivel, onBack = onBack, onPlayAgain = { resetGame() })
    }
}

@Composable
fun VictoryDialog(attempts: Int, number: Int, viewModel: AuthViewModel, curso: String, nivel: String, onBack: () -> Unit, onPlayAgain: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    val stars = when {
        attempts <= 5 -> 3
        attempts <= 8 -> 2
        else -> 1
    }
    val points = 150
    
    LaunchedEffect(Unit) {
        manejador.registrarPuntaje(
            Puntaje(
                estudianteUid = viewModel.currentUid, 
                juegoTipo = "Adivina Número", 
                puntaje = points, 
                estrellas = stars, 
                nivelJugado = "$nivel", 
                curso = curso
            ),
            docenteId = "DOCENTE_ID",
            estudianteNombre = viewModel.nombreCompleto,
            actividadTitulo = "¡Descubrió el número secreto $number en $curso ($nivel)!"
        ) { _, _ -> }
    }

    Dialog(onDismissRequest = {}) {
        Card(shape = RoundedCornerShape(35.dp), colors = CardDefaults.cardColors(containerColor = White), modifier = Modifier.fillMaxWidth().padding(10.dp).border(6.dp, Brush.linearGradient(listOf(AccentYellow, MainGreen)), RoundedCornerShape(35.dp))) {
            Column(modifier = Modifier.padding(30.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("¡VICTORIA MÁGICA!", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color(0xFF1A237E), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(15.dp))
                
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.EmojiEvents, null, tint = AccentYellow, modifier = Modifier.size(100.dp))
                    Text("🏆", fontSize = 40.sp, modifier = Modifier.offset(y = (-40).dp))
                }
                
                Spacer(modifier = Modifier.height(10.dp))
                Text("El número era: $number", fontWeight = FontWeight.Black, fontSize = 24.sp, color = MainGreen)
                Text("Lo lograste en $attempts intentos", fontSize = 16.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                
                Row(modifier = Modifier.padding(vertical = 15.dp)) {
                    repeat(3) { i -> Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = if (i < stars) AccentYellow else Color.LightGray, modifier = Modifier.size(45.dp).shadow(if(i < stars) 10.dp else 0.dp, CircleShape)) }
                }
                
                Card(colors = CardDefaults.cardColors(containerColor = MainGreen.copy(0.1f)), shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(15.dp).fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                        Text("RECOMPENSA: ", fontWeight = FontWeight.Bold, color = Color.DarkGray)
                        Text("+$points Puntos", fontWeight = FontWeight.Black, color = MainGreen)
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))
                Button(onClick = onPlayAgain, modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(20.dp), colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) {
                    Icon(Icons.Default.Replay, null); Spacer(modifier = Modifier.width(10.dp)); Text("JUGAR OTRA RONDA", fontWeight = FontWeight.Black, fontSize = 16.sp)
                }
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(20.dp), border = BorderStroke(2.dp, Color.Red)) {
                    Text("SALIR AL MENÚ", fontWeight = FontWeight.Black, fontSize = 16.sp, color = Color.Red)
                }
            }
        }
    }
}
