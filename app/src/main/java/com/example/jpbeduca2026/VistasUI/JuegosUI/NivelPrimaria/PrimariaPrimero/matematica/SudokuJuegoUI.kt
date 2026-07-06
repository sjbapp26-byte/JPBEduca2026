package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.matematica

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import kotlinx.coroutines.delay
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SudokuJuegoUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val esGradoValido = viewModel.grado.contains("4") || viewModel.grado.contains("5") || viewModel.grado.contains("6")
    
    if (!esGradoValido) {
        Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(DarkGreen, MainGreen))), contentAlignment = Alignment.Center) {
            Card(
                modifier = Modifier.padding(24.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = White)
            ) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🔒 NIVEL AVANZADO", fontSize = 22.sp, fontWeight = FontWeight.Black, color = Color.Red)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Este juego es para 4to, 5to y 6to de primaria.", textAlign = TextAlign.Center, color = GrayText)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) {
                        Text("REGRESAR AL MENÚ")
                    }
                }
            }
        }
        return
    }

    var board by remember { mutableStateOf(generate9x9Sudoku()) }
    var selectedCell by remember { mutableStateOf<Pair<Int, Int>?>(null) }
    var showResults by remember { mutableStateOf(false) }
    var seconds by remember { mutableIntStateOf(0) }
    var isRunning by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    val focusRequesters = remember { Array(9) { Array(9) { FocusRequester() } } }

    LaunchedEffect(isRunning) {
        while (isRunning) {
            delay(1000)
            seconds++
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("SUDOKU MÁXIMO", fontWeight = FontWeight.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null, tint = White) }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = DarkGreen, titleContentColor = White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Brush.verticalGradient(listOf(Color(0xFF003300), Color(0xFF006600))))
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(15.dp))
            
            Card(
                shape = RoundedCornerShape(25.dp),
                colors = CardDefaults.cardColors(containerColor = White.copy(alpha = 0.2f)),
                modifier = Modifier.padding(horizontal = 20.dp).border(2.dp, AccentYellow, RoundedCornerShape(25.dp))
            ) {
                Row(modifier = Modifier.padding(vertical = 12.dp, horizontal = 24.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Timer, null, tint = AccentYellow, modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "TIEMPO: ${seconds / 60}:${(seconds % 60).toString().padStart(2, '0')}",
                        fontWeight = FontWeight.Black,
                        fontSize = 24.sp,
                        color = White
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .padding(8.dp)
                    .shadow(20.dp, RoundedCornerShape(16.dp))
                    .background(Color.White)
                    .border(5.dp, Color(0xFF002200), RoundedCornerShape(16.dp))
                    .padding(6.dp)
            ) {
                Column {
                    for (row in 0 until 9) {
                        Row {
                            for (col in 0 until 9) {
                                val cell = board[row][col]
                                val isSelected = selectedCell == Pair(row, col)
                                
                                val isRightBlockEdge = (col + 1) % 3 == 0 && col < 8
                                val isBottomBlockEdge = (row + 1) % 3 == 0 && row < 8

                                Box(
                                    modifier = Modifier
                                        .size(41.dp) 
                                        .border(0.5.dp, Color.LightGray)
                                        .background(
                                            when {
                                                isSelected -> AccentYellow.copy(alpha = 0.5f)
                                                (row / 3 + col / 3) % 2 == 0 -> Color(0xFFF9F9F9)
                                                else -> White
                                            }
                                        )
                                        .clickable {
                                            if (!cell.fixed) {
                                                selectedCell = row to col
                                                focusRequesters[row][col].requestFocus()
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (cell.fixed) {
                                        Text(
                                            text = cell.value.toString(),
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color(0xFF1B5E20)
                                        )
                                    } else {
                                        BasicTextField(
                                            value = if (cell.value == 0) "" else cell.value.toString(),
                                            onValueChange = { input ->
                                                if (input.isEmpty()) {
                                                    val newBoard = board.map { it.toList() }.toMutableList()
                                                    newBoard[row] = newBoard[row].toMutableList().apply { this[col] = cell.copy(value = 0) }
                                                    board = newBoard
                                                } else {
                                                    val lastChar = input.last()
                                                    if (lastChar.isDigit() && lastChar != '0') {
                                                        val newBoard = board.map { it.toList() }.toMutableList()
                                                        newBoard[row] = newBoard[row].toMutableList().apply { this[col] = cell.copy(value = lastChar.toString().toInt()) }
                                                        board = newBoard
                                                        errorMessage = null
                                                    }
                                                }
                                            },
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .wrapContentHeight()
                                                .focusRequester(focusRequesters[row][col]),
                                            textStyle = TextStyle(
                                                fontSize = 24.sp,
                                                fontWeight = FontWeight.Black,
                                                color = Color(0xFFD32F2F),
                                                textAlign = TextAlign.Center
                                            ),
                                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                            singleLine = true
                                        )
                                    }
                                    
                                    if (isRightBlockEdge) {
                                        Box(modifier = Modifier.align(Alignment.CenterEnd).fillMaxHeight().width(3.dp).background(Color(0xFF002200)))
                                    }
                                    if (isBottomBlockEdge) {
                                        Box(modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(3.dp).background(Color(0xFF002200)))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (errorMessage != null) {
                Card(
                    modifier = Modifier.padding(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Yellow),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        errorMessage!!, 
                        color = Color.Black, 
                        fontSize = 14.sp, 
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(12.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            Button(
                onClick = { 
                    if (isSudokuSolved(board)) {
                        isRunning = false
                        showResults = true
                    } else {
                        errorMessage = "❌ ALGO NO CUADRA. ¡VERIFICA TUS NÚMEROS!"
                    }
                },
                modifier = Modifier.fillMaxWidth(0.85f).height(70.dp).shadow(15.dp, RoundedCornerShape(20.dp)),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AccentYellow)
            ) {
                Icon(Icons.Default.CheckCircle, null, tint = DarkGreen, modifier = Modifier.size(35.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("FINALIZAR RETO", fontWeight = FontWeight.Black, fontSize = 22.sp, color = DarkGreen)
            }
            
            Spacer(modifier = Modifier.height(30.dp))
            
            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.9f)),
                shape = RoundedCornerShape(15.dp),
                modifier = Modifier.fillMaxWidth(0.5f).height(55.dp)
            ) {
                Icon(Icons.Default.Logout, null, tint = White)
                Spacer(modifier = Modifier.width(10.dp))
                Text("SALIR", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = White)
            }
            
            Spacer(modifier = Modifier.height(50.dp))
        }
    }

    if (showResults) {
        SudokuVictoryDialog(seconds, viewModel, onBack)
    }
}

@Composable
fun SudokuVictoryDialog(seconds: Int, viewModel: AuthViewModel, onBack: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    val stars = when {
        seconds <= 300 -> 3
        seconds <= 600 -> 2
        else -> 1
    }

    LaunchedEffect(Unit) {
        manejador.registrarPuntaje(
            Puntaje(
                estudianteUid = viewModel.currentUid,
                juegoTipo = "Sudoku",
                puntaje = 100,
                estrellas = stars,
                nivelJugado = viewModel.grado
            ),
            docenteId = "DOCENTE_ID",
            estudianteNombre = viewModel.nombreCompleto,
            actividadTitulo = "¡Genio del Sudoku Matemático!"
        ) { _, _ -> }
    }

    Dialog(onDismissRequest = onBack) {
        Card(
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            modifier = Modifier.fillMaxWidth().padding(16.dp).border(4.dp, AccentYellow, RoundedCornerShape(32.dp))
        ) {
            Column(
                modifier = Modifier.padding(35.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("¡ERES UN GENIO!", fontSize = 30.sp, fontWeight = FontWeight.Black, color = MainGreen, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(20.dp))
                
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.EmojiEvents, null, tint = AccentYellow, modifier = Modifier.size(130.dp))
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                Text("Tiempo de resolución: ${seconds / 60}m ${seconds % 60}s", fontWeight = FontWeight.Bold, color = GrayText, fontSize = 18.sp)
                
                Row(modifier = Modifier.padding(vertical = 20.dp)) {
                    repeat(3) { i ->
                        Icon(Icons.Default.Star, null, tint = if (i < stars) AccentYellow else Color.LightGray, modifier = Modifier.size(55.dp))
                    }
                }
                
                Button(
                    onClick = onBack, 
                    modifier = Modifier.fillMaxWidth().height(65.dp),
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MainGreen)
                ) {
                    Text("¡EXCELENTE!", fontWeight = FontWeight.Black, fontSize = 20.sp)
                }
            }
        }
    }
}

data class SudokuCell(val value: Int, val fixed: Boolean)

fun generate9x9Sudoku(): List<List<SudokuCell>> {
    val solved = listOf(
        listOf(5, 3, 4, 6, 7, 8, 9, 1, 2),
        listOf(6, 7, 2, 1, 9, 5, 3, 4, 8),
        listOf(1, 9, 8, 3, 4, 2, 5, 6, 7),
        listOf(8, 5, 9, 7, 6, 1, 4, 2, 3),
        listOf(4, 2, 6, 8, 5, 3, 7, 9, 1),
        listOf(7, 1, 3, 9, 2, 4, 8, 5, 6),
        listOf(9, 6, 1, 5, 3, 7, 2, 8, 4),
        listOf(2, 8, 7, 4, 1, 9, 6, 3, 5),
        listOf(3, 4, 5, 2, 8, 6, 1, 7, 9)
    )
    
    return solved.map { row ->
        row.map { value -> 
            val isFixed = (1..100).random() > 60
            SudokuCell(if (isFixed) value else 0, isFixed) 
        }
    }
}

fun isSudokuSolved(board: List<List<SudokuCell>>): Boolean {
    if (board.any { row -> row.any { it.value == 0 } }) return false
    
    for (r in 0 until 9) {
        if (board[r].map { it.value }.distinct().size != 9) return false
    }
    
    for (c in 0 until 9) {
        val col = (0 until 9).map { r -> board[r][c].value }
        if (col.distinct().size != 9) return false
    }
    
    for (br in 0 until 3) {
        for (bc in 0 until 3) {
            val block = mutableListOf<Int>()
            for (r in 0 until 3) {
                for (c in 0 until 3) {
                    block.add(board[br * 3 + r][bc * 3 + c].value)
                }
            }
            if (block.distinct().size != 9) return false
        }
    }

    return true
}
