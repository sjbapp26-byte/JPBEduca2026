package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaSegundo.matematica

import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.animation.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.BorderStroke
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LaberintoMatematicaUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    fun playMoveSound() { toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50) }
    fun playWinSound() { toneGenerator.startTone(ToneGenerator.TONE_CDMA_CONFIRM, 200) }

    DisposableEffect(Unit) { onDispose { toneGenerator.release() } }

    var timeLeft by remember { mutableIntStateOf(0) }
    var initialTime by remember { mutableIntStateOf(0) }
    var gameStarted by remember { mutableStateOf(false) }
    var gameOver by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var timeSelection by remember { mutableStateOf(true) }

    val mazeSize = 15
    var mazeData by remember { mutableStateOf(generatePerfectMaze(mazeSize, mazeSize)) }
    var userPath by remember { mutableStateOf(listOf<Pair<Int, Int>>()) }
    var currentPos by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    fun resetGame() {
        mazeData = generatePerfectMaze(mazeSize, mazeSize)
        userPath = listOf()
        currentPos = null
        timeLeft = initialTime
        gameOver = false
        gameStarted = true
    }

    LaunchedEffect(gameStarted, timeLeft) {
        if (gameStarted && !gameOver && timeLeft > 0) {
            delay(1000)
            timeLeft--
            if (timeLeft == 0) {
                gameOver = true
                gameStarted = false
            }
        }
    }

    val cosmicBg = Brush.verticalGradient(listOf(Color(0xFF0F0C29), Color(0xFF302B63), Color(0xFF24243E)))

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("LABERINTO CÓSMICO", fontWeight = FontWeight.Black, fontSize = 22.sp, letterSpacing = 2.sp) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF0F0C29), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(cosmicBg)) {
            if (timeSelection) {
                SelectionTimeScreen { time ->
                    initialTime = time * 60; timeLeft = initialTime
                    timeSelection = false; gameStarted = true
                }
            } else {
                Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = White.copy(0.1f), shape = RoundedCornerShape(12.dp), border = BorderStroke(1.dp, Color.Cyan.copy(0.5f))) {
                            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Timer, null, tint = if (timeLeft < 30) Color.Red else Color.Cyan, modifier = Modifier.size(22.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("${timeLeft / 60}:${(timeLeft % 60).toString().padStart(2, '0')}", fontWeight = FontWeight.Black, fontSize = 20.sp, color = White)
                            }
                        }
                        Text("GRADO: ${viewModel.grado}", color = AccentYellow, fontWeight = FontWeight.Black)
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .shadow(20.dp, RoundedCornerShape(15.dp))
                            .clip(RoundedCornerShape(15.dp))
                            .background(Color.Black.copy(0.3f))
                            .border(3.dp, Color.Cyan.copy(0.3f), RoundedCornerShape(15.dp))
                            .pointerInput(Unit) {
                                detectDragGestures(
                                    onDragStart = { offset ->
                                        val cellSize = size.width / mazeSize
                                        val x = (offset.x / cellSize).toInt().coerceIn(0, mazeSize - 1)
                                        val y = (offset.y / cellSize).toInt().coerceIn(0, mazeSize - 1)
                                        if (x == 0 && y == 0) { userPath = listOf(0 to 0); currentPos = 0 to 0 }
                                    },
                                    onDrag = { change, _ ->
                                        val cellSize = size.width / mazeSize
                                        val x = (change.position.x / cellSize).toInt().coerceIn(0, mazeSize - 1)
                                        val y = (change.position.y / cellSize).toInt().coerceIn(0, mazeSize - 1)
                                        
                                        if (currentPos != null) {
                                            val last = userPath.last()
                                            if (x != last.first || y != last.second) {
                                                if ((kotlin.math.abs(x - last.first) == 1 && y == last.second) || (kotlin.math.abs(y - last.second) == 1 && x == last.first)) {
                                                    val hasWall = if (x > last.first) mazeData.vWalls[last.second][last.first] else if (x < last.first) mazeData.vWalls[y][x] else if (y > last.second) mazeData.hWalls[last.second][last.first] else mazeData.hWalls[y][x]
                                                    if (!hasWall) {
                                                        if (userPath.size > 1 && userPath[userPath.size - 2] == (x to y)) { userPath = userPath.dropLast(1); currentPos = x to y }
                                                        else if (!userPath.contains(x to y)) {
                                                            userPath = userPath + (x to y); currentPos = x to y; playMoveSound()
                                                            if (x == mazeSize - 1 && y == mazeSize - 1) { score = 100; playWinSound(); gameOver = true; gameStarted = false }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                )
                            }
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val cellSize = size.width / mazeSize
                            for (y in 0 until mazeSize) {
                                for (x in 0 until mazeSize) {
                                    if (mazeData.hWalls[y][x]) drawLine(color = Color.Cyan.copy(0.4f), start = Offset(x * cellSize, (y + 1) * cellSize), end = Offset((x + 1) * cellSize, (y + 1) * cellSize), strokeWidth = 2.dp.toPx())
                                    if (mazeData.vWalls[y][x]) drawLine(color = Color.Cyan.copy(0.4f), start = Offset((x + 1) * cellSize, y * cellSize), end = Offset((x + 1) * cellSize, (y + 1) * cellSize), strokeWidth = 2.dp.toPx())
                                }
                            }
                            
                            drawCircle(Color(0xFF00E676), center = Offset(cellSize / 2, cellSize / 2), radius = cellSize / 3)
                            drawCircle(Color(0xFFFF1744), center = Offset((mazeSize - 0.5f) * cellSize, (mazeSize - 0.5f) * cellSize), radius = cellSize / 3)

                            if (userPath.size > 1) {
                                for (i in 0 until userPath.size - 1) {
                                    val start = userPath[i]; val end = userPath[i + 1]
                                    drawLine(color = Color(0xFF00E676), start = Offset(start.first * cellSize + cellSize / 2, start.second * cellSize + cellSize / 2), end = Offset(end.first * cellSize + cellSize / 2, end.second * cellSize + cellSize / 2), strokeWidth = 5.dp.toPx(), cap = StrokeCap.Round)
                                }
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(30.dp))
                    Button(onClick = { userPath = listOf(); currentPos = null }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF1744)), shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth(0.5f).height(55.dp).shadow(10.dp, RoundedCornerShape(20.dp))) {
                        Text("REINICIAR RUTA", fontWeight = FontWeight.Black)
                    }
                    Spacer(modifier = Modifier.height(30.dp))
                }
            }
        }
    }

    if (gameOver) {
        VictoryDialogLaberinto(score, initialTime - timeLeft, initialTime, viewModel, onBack = onBack, onPlayAgain = { resetGame() })
    }
}

@Composable
fun SelectionTimeScreen(onTimeSelected: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("DESAFÍO DEL LABERINTO", fontSize = 28.sp, fontWeight = FontWeight.Black, color = White, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(10.dp))
        Text("Selecciona el tiempo límite:", color = White.copy(0.7f), fontSize = 16.sp)
        Spacer(modifier = Modifier.height(40.dp))
        TimeButton(2, onTimeSelected)
        TimeButton(4, onTimeSelected)
        TimeButton(6, onTimeSelected)
    }
}

@Composable
fun TimeButton(minutes: Int, onClick: (Int) -> Unit) {
    Button(onClick = { onClick(minutes) }, modifier = Modifier.fillMaxWidth(0.8f).padding(vertical = 10.dp).height(75.dp).shadow(15.dp, RoundedCornerShape(22.dp)), shape = RoundedCornerShape(22.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF311B92))) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Timer, null, tint = Color.Cyan, modifier = Modifier.size(28.dp))
            Spacer(modifier = Modifier.width(15.dp))
            Text("$minutes MINUTOS", fontSize = 22.sp, fontWeight = FontWeight.Black, color = White)
        }
    }
}

data class MazeData(val hWalls: Array<BooleanArray>, val vWalls: Array<BooleanArray>)

fun generatePerfectMaze(width: Int, height: Int): MazeData {
    val hWalls = Array(height) { BooleanArray(width) { true } }
    val vWalls = Array(height) { BooleanArray(width) { true } }
    val visited = Array(height) { BooleanArray(width) { false } }
    val random = Random()

    fun carve(x: Int, y: Int) {
        visited[y][x] = true
        val dirs = listOf(0 to -1, 0 to 1, -1 to 0, 1 to 0).shuffled()
        for ((dx, dy) in dirs) {
            val nx = x + dx; val ny = y + dy
            if (nx in 0 until width && ny in 0 until height && !visited[ny][nx]) {
                if (dx == 1) vWalls[y][x] = false
                else if (dx == -1) vWalls[y][nx] = false
                else if (dy == 1) hWalls[y][x] = false
                else if (dy == -1) hWalls[ny][x] = false
                carve(nx, ny)
            }
        }
    }
    carve(0, 0)
    hWalls[height-1][width-1] = false; vWalls[height-1][width-1] = false 
    return MazeData(hWalls, vWalls)
}

@Composable
fun VictoryDialogLaberinto(score: Int, timeUsed: Int, totalTime: Int, viewModel: AuthViewModel, onBack: () -> Unit, onPlayAgain: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    val isWin = score == 100
    val stars = when {
        isWin && timeUsed < totalTime / 4 -> 3
        isWin && timeUsed < totalTime / 2 -> 2
        isWin -> 1
        else -> 0
    }
    val points = if(isWin) 200 else 20

    LaunchedEffect(Unit) {
        manejador.registrarPuntaje(
            Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Laberinto", puntaje = points, estrellas = stars, nivelJugado = viewModel.grado, curso = "Matemática"),
            docenteId = "DOCENTE_ID", estudianteNombre = viewModel.nombreCompleto, actividadTitulo = if(isWin) "¡Escapó del Laberinto!" else "Intento de Laberinto"
        ) { _, _ -> }
    }

    Dialog(onDismissRequest = {}) {
        Card(shape = RoundedCornerShape(35.dp), colors = CardDefaults.cardColors(containerColor = White), modifier = Modifier.fillMaxWidth().padding(10.dp).border(6.dp, Brush.linearGradient(listOf(Color.Cyan, MainGreen)), RoundedCornerShape(35.dp))) {
            Column(modifier = Modifier.padding(30.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(if(isWin) "¡LABERINTO SUPERADO!" else "¡TIEMPO AGOTADO!", fontSize = 26.sp, fontWeight = FontWeight.Black, color = Color(0xFF0F0C29), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(15.dp))
                Icon(if(isWin) Icons.Default.EmojiEvents else Icons.Default.Timer, null, tint = if(isWin) AccentYellow else Color.Red, modifier = Modifier.size(100.dp))
                Spacer(modifier = Modifier.height(10.dp))
                Text("Tiempo usado: ${timeUsed / 60}m ${timeUsed % 60}s", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                
                Row(modifier = Modifier.padding(vertical = 15.dp)) {
                    repeat(3) { i -> Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = if (i < stars) AccentYellow else Color.LightGray, modifier = Modifier.size(45.dp).shadow(if(i < stars) 10.dp else 0.dp, CircleShape)) }
                }
                
                Text("RECOMPENSA: +$points Puntos", fontWeight = FontWeight.Black, color = MainGreen, fontSize = 18.sp)

                Spacer(modifier = Modifier.height(25.dp))
                Button(onClick = onPlayAgain, modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(20.dp), colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) {
                    Icon(Icons.Default.Replay, null); Spacer(modifier = Modifier.width(10.dp)); Text("VOLVER A JUGAR", fontWeight = FontWeight.Black)
                }
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(20.dp), border = BorderStroke(2.dp, Color.Red)) {
                    Text("SALIR AL MENÚ", fontWeight = FontWeight.Black, color = Color.Red)
                }
            }
        }
    }
}
