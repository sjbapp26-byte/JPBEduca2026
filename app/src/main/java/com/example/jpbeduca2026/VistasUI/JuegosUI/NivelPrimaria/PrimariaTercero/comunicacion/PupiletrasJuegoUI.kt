package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaTercero.comunicacion

import android.media.AudioManager
import android.media.ToneGenerator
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
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.jpbeduca2026.Utils.GameLogic
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*
import kotlin.math.abs
import kotlin.math.max

data class WordPosition(val word: String, val cells: List<Pair<Int, Int>>, val color: Color)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PupiletrasJuegoUI(viewModel: AuthViewModel, curso: String, onBack: () -> Unit) {
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    
    fun playClickSound() { toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50) }
    fun playFoundSound() { toneGenerator.startTone(ToneGenerator.TONE_CDMA_CONFIRM, 150) }

    DisposableEffect(Unit) {
        onDispose { toneGenerator.release() }
    }

    val wordCount = when {
        viewModel.grado.contains("1") || viewModel.grado.contains("2") || viewModel.grado.contains("3") -> 8
        else -> 12
    }
    
    val wordsWithColors = remember {
        when (curso) {
            "Matemática" -> {
                listOf(
                    "SUMA" to Color(0xFFE91E63),
                    "RESTA" to Color(0xFF2196F3),
                    "MULTIPLICA" to Color(0xFF4CAF50),
                    "DIVISION" to Color(0xFFFF9800),
                    "NUMERO" to Color(0xFF9C27B0),
                    "FRACCION" to Color(0xFF00BCD4),
                    "ANGULO" to Color(0xFFFF5722),
                    "CALCULO" to Color(0xFF3F51B5),
                    "RADICACION" to Color(0xFF8BC34A),
                    "POTENCIA" to Color(0xFF673AB7),
                    "ECUACION" to Color(0xFF795548),
                    "GEOMETRIA" to Color(0xFF009688),
                    "ALGEBRA" to Color(0xFF607D8B),
                    "LOGICA" to Color(0xFFFFC107)
                ).shuffled().take(wordCount)
            }
            "Religión" -> GameLogic.getWordsReligion(viewModel.nivelActual).take(wordCount)
            else -> GameLogic.getWordsComunicacion(viewModel.nivelActual).take(wordCount)
        }
    }
    
    val wordNames = remember { wordsWithColors.map { it.first } }
    val gridSize = 13
    val (grid, wordPositions) = remember { generateGridPro(gridSize, wordsWithColors) }
    
    var foundWords by remember { mutableStateOf(setOf<String>()) }
    var selectedCells by remember { mutableStateOf(listOf<Pair<Int, Int>>()) }
    var selectionInProgress by remember { mutableStateOf(false) }
    
    val courseColor = when(curso) {
        "Matemática" -> Color(0xFF1A237E)
        "Religión" -> Color(0xFF795548)
        else -> Color(0xFF2E7D32)
    }
    val bgGradient = Brush.verticalGradient(listOf(courseColor, courseColor.copy(alpha = 0.8f)))

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("SOPA DE LETRAS: $curso".uppercase(), fontWeight = FontWeight.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = courseColor, titleContentColor = White)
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
            Spacer(modifier = Modifier.height(16.dp))
            
            Card(
                modifier = Modifier.padding(horizontal = 20.dp).fillMaxWidth().shadow(10.dp, RoundedCornerShape(25.dp)),
                shape = RoundedCornerShape(25.dp),
                colors = CardDefaults.cardColors(containerColor = White.copy(alpha = 0.95f))
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("PALABRAS ENCONTRADAS", color = courseColor, fontWeight = FontWeight.Black, fontSize = 16.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("${foundWords.size}", fontSize = 32.sp, fontWeight = FontWeight.Black, color = courseColor)
                        Text(" / ${wordNames.size}", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = GrayText)
                    }
                    LinearProgressIndicator(
                        progress = { if (wordNames.isNotEmpty()) foundWords.size.toFloat() / wordNames.size else 0f },
                        modifier = Modifier.fillMaxWidth().padding(top = 10.dp).height(12.dp).clip(CircleShape),
                        color = courseColor,
                        trackColor = Color.LightGray.copy(alpha = 0.3f)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(10.dp))
            
            Text(
                text = if (selectionInProgress) "BUSCANDO..." else "¡ENCUENTRA LAS PALABRAS!",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = AccentYellow,
                modifier = Modifier.padding(8.dp)
            )
            
            Card(
                modifier = Modifier.padding(8.dp).shadow(20.dp, RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(4.dp, AccentYellow),
                colors = CardDefaults.cardColors(containerColor = White)
            ) {
                Box(
                    modifier = Modifier
                        .padding(6.dp)
                        .pointerInput(gridSize) {
                            detectDragGestures(
                                onDragStart = { offset ->
                                    playClickSound()
                                    val cellSize = size.width.toFloat() / gridSize
                                    val col = (offset.x / cellSize).toInt().coerceIn(0, gridSize - 1)
                                    val row = (offset.y / cellSize).toInt().coerceIn(0, gridSize - 1)
                                    selectedCells = listOf(row to col)
                                    selectionInProgress = true
                                },
                                onDrag = { change, _ ->
                                    change.consume()
                                    val cellSize = size.width.toFloat() / gridSize
                                    val col = (change.position.x / cellSize).toInt().coerceIn(0, gridSize - 1)
                                    val row = (change.position.y / cellSize).toInt().coerceIn(0, gridSize - 1)

                                    val start = selectedCells.firstOrNull()
                                    if (start != null) {
                                        val dr = row - start.first
                                        val dc = col - start.second
                                        if (dr == 0 || dc == 0 || abs(dr) == abs(dc)) {
                                            val steps = max(abs(dr), abs(dc))
                                            val newCells = mutableListOf<Pair<Int, Int>>()
                                            val stepR = if (dr == 0) 0 else dr / abs(dr)
                                            val stepC = if (dc == 0) 0 else dc / abs(dc)
                                            for (i in 0..steps) {
                                                newCells.add((start.first + i * stepR) to (start.second + i * stepC))
                                            }
                                            if (newCells != selectedCells) selectedCells = newCells
                                        }
                                    }
                                },
                                onDragEnd = {
                                    selectionInProgress = false
                                    if (selectedCells.isNotEmpty()) {
                                        val word = selectedCells.map { grid[it.first][it.second] }.joinToString("")
                                        val revWord = word.reversed()
                                        if (wordNames.contains(word) && !foundWords.contains(word)) {
                                            foundWords = foundWords + word
                                            playFoundSound()
                                        } else if (wordNames.contains(revWord) && !foundWords.contains(revWord)) {
                                            foundWords = foundWords + revWord
                                            playFoundSound()
                                        }
                                    }
                                    selectedCells = emptyList()
                                },
                                onDragCancel = {
                                    selectionInProgress = false
                                    selectedCells = emptyList()
                                }
                            )
                        }
                ) {
                    Column {
                        for (r in 0 until gridSize) {
                            Row {
                                for (c in 0 until gridSize) {
                                    val char = grid[r][c]
                                    val isSelected = selectedCells.contains(r to c)
                                    val wordPos = wordPositions.find { wp -> wp.cells.contains(r to c) && foundWords.contains(wp.word) }
                                    
                                    Box(
                                        modifier = Modifier
                                            .size(27.dp)
                                            .padding(1.dp)
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(
                                                when {
                                                    isSelected -> AccentYellow
                                                    wordPos != null -> wordPos.color.copy(alpha = 0.35f)
                                                    else -> Color(0xFFF5F5F5)
                                                }
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = char.toString(),
                                            fontWeight = FontWeight.Black,
                                            fontSize = 17.sp,
                                            color = when {
                                                isSelected -> Color.Black
                                                wordPos != null -> wordPos.color
                                                else -> Color(0xFF37474F)
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            FlowRow(
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                wordsWithColors.forEach { (word, color) ->
                    val isFound = foundWords.contains(word)
                    Surface(
                        color = if (isFound) color.copy(alpha = 0.2f) else White.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(15.dp),
                        border = androidx.compose.foundation.BorderStroke(2.dp, if (isFound) color else White.copy(alpha = 0.3f)),
                        modifier = Modifier.padding(4.dp)
                    ) {
                        Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                            if (isFound) Icon(Icons.Default.Check, null, tint = color, modifier = Modifier.size(18.dp))
                            Text(
                                text = word,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isFound) color else White,
                                textDecoration = if (isFound) TextDecoration.LineThrough else null,
                                modifier = Modifier.padding(start = if (isFound) 6.dp else 0.dp)
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            
            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.8f)),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.padding(bottom = 40.dp).height(60.dp).fillMaxWidth(0.6f).shadow(10.dp, RoundedCornerShape(20.dp))
            ) {
                Icon(Icons.AutoMirrored.Filled.Logout, null, tint = White)
                Spacer(modifier = Modifier.width(10.dp))
                Text("SALIR AL MENÚ", color = White, fontWeight = FontWeight.Black, fontSize = 18.sp)
            }

            if (foundWords.isNotEmpty() && foundWords.size == wordNames.size) {
                VictoryDialog(viewModel, "Pupiletras $curso", onBack)
            }
        }
    }
}

@Composable
fun VictoryDialog(viewModel: AuthViewModel, juego: String, onBack: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    LaunchedEffect(Unit) {
        manejador.registrarPuntaje(
            Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = juego, puntaje = 100, estrellas = 3, nivelJugado = viewModel.nivelActual),
            "DOCENTE_ID", viewModel.nombreCompleto, "¡Experto en $juego!"
        ) { _, _ -> }
    }
    Dialog(onDismissRequest = onBack) {
        Card(shape = RoundedCornerShape(35.dp), colors = CardDefaults.cardColors(containerColor = White), modifier = Modifier.fillMaxWidth().padding(16.dp).border(5.dp, AccentYellow, RoundedCornerShape(35.dp))) {
            Column(modifier = Modifier.padding(35.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("¡FANTÁSTICO!", fontSize = 30.sp, fontWeight = FontWeight.Black, color = Color(0xFF1A237E), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(20.dp))
                Icon(Icons.Default.EmojiEvents, null, tint = AccentYellow, modifier = Modifier.size(130.dp))
                Spacer(modifier = Modifier.height(20.dp))
                Text("Has encontrado todas las palabras.", textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, color = GrayText, fontSize = 18.sp)
                Row(modifier = Modifier.padding(vertical = 20.dp)) { repeat(3) { Icon(Icons.Default.Star, null, tint = AccentYellow, modifier = Modifier.size(55.dp)) } }
                Button(onClick = onBack, modifier = Modifier.fillMaxWidth().height(65.dp), shape = RoundedCornerShape(25.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A237E))) { Text("¡CONTINUAR!", fontWeight = FontWeight.Black, fontSize = 20.sp) }
            }
        }
    }
}

fun generateGridPro(size: Int, words: List<Pair<String, Color>>): Pair<List<List<Char>>, List<WordPosition>> {
    val grid = MutableList(size) { MutableList(size) { ' ' } }
    val positions = mutableListOf<WordPosition>()
    words.forEach { (word, color) ->
        var placed = false; var attempts = 0
        while (!placed && attempts < 150) {
            val direction = (0..2).random()
            val row = when(direction) { 0 -> (0 until size).random(); else -> (0 until size - word.length + 1).random() }
            val col = when(direction) { 1 -> (0 until size).random(); else -> (0 until size - word.length + 1).random() }
            val cells = mutableListOf<Pair<Int, Int>>(); var canPlace = true
            for (i in word.indices) {
                val r = when(direction) { 0 -> row; else -> row + i }; val c = when(direction) { 1 -> col; else -> col + i }
                if (grid[r][c] != ' ' && grid[r][c] != word[i]) { canPlace = false; break }
                cells.add(r to c)
            }
            if (canPlace) {
                for (i in word.indices) grid[cells[i].first][cells[i].second] = word[i]
                positions.add(WordPosition(word, cells, color)); placed = true
            }
            attempts++
        }
    }
    for (r in 0 until size) for (c in 0 until size) if (grid[r][c] == ' ') grid[r][c] = ('A'..'Z').random()
    return grid to positions
}
