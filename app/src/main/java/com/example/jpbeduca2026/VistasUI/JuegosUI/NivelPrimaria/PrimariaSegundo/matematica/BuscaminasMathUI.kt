package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaSegundo.matematica

import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Timer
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
import androidx.compose.ui.window.Dialog
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay

data class MineCell(
    val hasMine: Boolean,
    val isRevealed: Boolean = false,
    val isFlagged: Boolean = false,
    val neighboringMines: Int = 0
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuscaminasMathUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    var difficultyLevel by remember { mutableIntStateOf(1) } // 1, 2, 3 minutos
    var showDifficultySelection by remember { mutableStateOf(true) }
    
    var rows by remember { mutableIntStateOf(8) }
    var cols by remember { mutableIntStateOf(8) }
    var mineCount by remember { mutableIntStateOf(10) }
    
    var board by remember { mutableStateOf(emptyList<List<MineCell>>()) }
    var gameOver by remember { mutableStateOf(false) }
    var win by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableIntStateOf(60) }
    var isRunning by remember { mutableStateOf(false) }

    fun createBoard(r: Int, c: Int, mines: Int): List<List<MineCell>> {
        val grid = MutableList(r) { MutableList(c) { MineCell(false) } }
        var m = 0
        while (m < mines) {
            val rr = (0 until r).random()
            val cc = (0 until c).random()
            if (!grid[rr][cc].hasMine) {
                grid[rr][cc] = grid[rr][cc].copy(hasMine = true)
                m++
            }
        }
        for (i in 0 until r) {
            for (j in 0 until c) {
                if (!grid[i][j].hasMine) {
                    var count = 0
                    for (di in -1..1) {
                        for (dj in -1..1) {
                            val ni = i + di; val nj = j + dj
                            if (ni in 0 until r && nj in 0 until c && grid[ni][nj].hasMine) count++
                        }
                    }
                    grid[i][j] = grid[i][j].copy(neighboringMines = count)
                }
            }
        }
        return grid
    }

    fun revealCell(r: Int, c: Int, currentBoard: List<List<MineCell>>): List<List<MineCell>> {
        if (r !in 0 until rows || c !in 0 until cols || currentBoard[r][c].isRevealed || currentBoard[r][c].isFlagged) return currentBoard
        
        var newBoard = currentBoard.map { it.toMutableList() }.toMutableList()
        newBoard[r][c] = newBoard[r][c].copy(isRevealed = true)
        
        if (newBoard[r][c].hasMine) {
            gameOver = true; isRunning = false; toneGenerator.startTone(ToneGenerator.TONE_SUP_ERROR, 500)
            return newBoard
        }
        
        toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50)
        
        if (newBoard[r][c].neighboringMines == 0) {
            for (di in -1..1) {
                for (dj in -1..1) {
                    newBoard = revealCell(r + di, c + dj, newBoard).map { it.toMutableList() }.toMutableList()
                }
            }
        }
        return newBoard
    }

    fun checkWin(currentBoard: List<List<MineCell>>): Boolean {
        var unrevealedCount = 0
        currentBoard.forEach { row -> row.forEach { if (!it.isRevealed) unrevealedCount++ } }
        return unrevealedCount == mineCount
    }

    LaunchedEffect(isRunning, timeLeft) {
        if (isRunning && timeLeft > 0) {
            delay(1000)
            timeLeft--
            if (timeLeft == 0) { gameOver = true; isRunning = false }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("BUSCAMINAS MATH", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF37474F), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Brush.verticalGradient(listOf(Color(0xFF263238), Color(0xFF455A64))))) {
            if (showDifficultySelection) {
                Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    Text("ELIGE TU NIVEL", color = White, fontSize = 28.sp, fontWeight = FontWeight.Black)
                    Spacer(modifier = Modifier.height(30.dp))
                    DifficultyButton("BÁSICO (1 min)", 8, 8, 10, 60) { r, c, m, t -> rows = r; cols = c; mineCount = m; timeLeft = t; difficultyLevel = 1; board = createBoard(r, c, m); showDifficultySelection = false; isRunning = true }
                    DifficultyButton("MEDIO (2 min)", 10, 10, 20, 120) { r, c, m, t -> rows = r; cols = c; mineCount = m; timeLeft = t; difficultyLevel = 2; board = createBoard(r, c, m); showDifficultySelection = false; isRunning = true }
                    DifficultyButton("DIFÍCIL (3 min)", 12, 12, 35, 180) { r, c, m, t -> rows = r; cols = c; mineCount = m; timeLeft = t; difficultyLevel = 3; board = createBoard(r, c, m); showDifficultySelection = false; isRunning = true }
                }
            } else {
                Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = White.copy(0.1f), shape = RoundedCornerShape(12.dp)) {
                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Timer, null, tint = AccentYellow)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("${timeLeft / 60}:${(timeLeft % 60).toString().padStart(2, '0')}", color = White, fontWeight = FontWeight.Black, fontSize = 20.sp)
                            }
                        }
                        Text("Minas: $mineCount", color = White, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Box(modifier = Modifier.weight(1f).aspectRatio(1f).border(4.dp, Color.Black, RoundedCornerShape(8.dp)).padding(4.dp)) {
                        LazyVerticalGrid(columns = GridCells.Fixed(cols), modifier = Modifier.fillMaxSize()) {
                            items(rows * cols) { index ->
                                val r = index / cols; val c = index % cols
                                val cell = board[r][c]
                                Box(
                                    modifier = Modifier.aspectRatio(1f).padding(2.dp).clip(RoundedCornerShape(4.dp)).background(if (cell.isRevealed) White.copy(0.9f) else Color.Gray).clickable {
                                        if (!gameOver && !win) {
                                            board = revealCell(r, c, board)
                                            if (checkWin(board)) { win = true; isRunning = false }
                                        }
                                    },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (cell.isRevealed) {
                                        if (cell.hasMine) Text("💣", fontSize = 18.sp)
                                        else if (cell.neighboringMines > 0) {
                                            Text(text = cell.neighboringMines.toString(), color = when(cell.neighboringMines) { 1 -> Color.Blue 2 -> Color(0xFF388E3C) 3 -> Color.Red 4 -> Color(0xFF7B1FA2) else -> Color.Black }, fontWeight = FontWeight.Black)
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(onClick = { showDifficultySelection = true; isRunning = false; gameOver = false; win = false }, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) { Text("REINICIAR", fontWeight = FontWeight.Bold) }
                }
            }
        }
    }

    if (win) {
        val pts = difficultyLevel * 50
        val stars = 3
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(
                Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Buscaminas", puntaje = pts, estrellas = stars, curso = "Matemática"), 
                "DOCENTE_ID", 
                viewModel.nombreCompleto, 
                "Victoria en Buscaminas"
            ) {_,_->}
        }
        VentanaVictoria("¡DESACTIVASTE LAS BOMBAS!", pts, stars, "Eres un experto en lógica matemática.", onReintentar = { win = false; showDifficultySelection = true }, onSalir = onBack)
    }
    
    if (gameOver && !win) {
        Dialog(onDismissRequest = onBack) {
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("💥 ¡BOOM! 💥", fontSize = 32.sp, fontWeight = FontWeight.Black, color = Color.Red)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Pisaste una mina o el tiempo se acabó.", textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = { gameOver = false; showDifficultySelection = true }, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) { Text("REINTENTAR") }
                    TextButton(onClick = onBack) { Text("SALIR AL MENÚ", color = Color.Gray) }
                }
            }
        }
    }
}

@Composable
fun DifficultyButton(text: String, r: Int, c: Int, m: Int, t: Int, onClick: (Int, Int, Int, Int) -> Unit) {
    Button(
        onClick = { onClick(r, c, m, t) },
        modifier = Modifier.fillMaxWidth(0.8f).padding(vertical = 8.dp).height(65.dp),
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(containerColor = White, contentColor = Color.Black)
    ) {
        Text(text, fontWeight = FontWeight.Black, fontSize = 18.sp)
    }
}
