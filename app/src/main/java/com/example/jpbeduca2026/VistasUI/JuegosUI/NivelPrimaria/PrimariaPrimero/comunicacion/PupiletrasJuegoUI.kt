package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion

import android.media.AudioManager
import android.media.ToneGenerator
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.platform.LocalContext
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
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import java.util.*
import kotlin.math.abs
import kotlin.math.max

data class WordPosition(val word: String, val cells: List<Pair<Int, Int>>, val color: Color)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PupiletrasJuegoUI(viewModel: AuthViewModel, curso: String, nivel: String = "Básico", onBack: () -> Unit) {
    val context = LocalContext.current
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    val tts = remember { mutableStateOf<TextToSpeech?>(null) }
    
    val isEnglish = curso.contains("Inglés", true) || curso.contains("English", true)

    LaunchedEffect(Unit) {
        tts.value = TextToSpeech(context) { status ->
            if (status != TextToSpeech.ERROR) {
                tts.value?.language = if (isEnglish) Locale.US else Locale("es", "ES")
            }
        }
    }

    fun playClickSound() { toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50) }
    fun playFoundSound() { 
        toneGenerator.startTone(ToneGenerator.TONE_CDMA_CONFIRM, 150)
    }

    DisposableEffect(Unit) {
        onDispose { 
            toneGenerator.release()
            tts.value?.shutdown()
        }
    }

    val isMath3Anios = (curso.contains("Matemática", ignoreCase = true) || curso.contains("Matematica", ignoreCase = true)) && 
        (viewModel.grado.contains("Tres Años", ignoreCase = true) || viewModel.grado.contains("3 Años", ignoreCase = true))
    
    // Configuración para 3 años Matemática
    val config3Anios = remember { if (isMath3Anios) GameLogic.generarSopaLetras(curso, nivel) else null }
    
    val wordCount = when(nivel) {
        "Básico" -> 6
        "Intermedio" -> 10
        "Avanzado" -> 14
        else -> 8
    }
    
    val wordsWithColors = remember {
        if (isMath3Anios && config3Anios != null) {
            val colors = listOf(Color(0xFFE91E63), Color(0xFF2196F3), Color(0xFF4CAF50), Color(0xFFFF9800), Color(0xFF9C27B0))
            config3Anios.palabras.mapIndexed { index, s -> s to colors[index % colors.size] }
        } else {
            when {
                curso.contains("Matemática") -> GameLogic.getWordsMatematica(nivel).take(wordCount)
                curso.contains("Religión") -> GameLogic.getWordsReligion(nivel).take(wordCount)
                isEnglish -> GameLogic.getWordsIngles(nivel).take(wordCount)
                else -> GameLogic.getWordsComunicacion(nivel).take(wordCount)
            }
        }
    }
    
    val wordNames = remember { wordsWithColors.map { it.first } }
    val gridSize = if (isMath3Anios && config3Anios != null) max(config3Anios.filas, config3Anios.columnas) else 13
    
    val (grid, wordPositions) = remember { 
        if (isMath3Anios && config3Anios != null) {
            val fullGrid = config3Anios.matriz.map { it.map { s -> s[0] } }
            val positions = mutableListOf<WordPosition>()
            config3Anios.palabras.forEachIndexed { index, word ->
                val wordCells = mutableListOf<Pair<Int, Int>>()
                for (r in 0 until config3Anios.filas) {
                    val rowStr = config3Anios.matriz[r].joinToString("")
                    val startCol = rowStr.indexOf(word)
                    if (startCol != -1) {
                        for (i in word.indices) wordCells.add(r to (startCol + i))
                    }
                }
                if (wordCells.isEmpty()) {
                    for (c in 0 until config3Anios.columnas) {
                        val colStr = (0 until config3Anios.filas).map { config3Anios.matriz[it][c] }.joinToString("")
                        val startRow = colStr.indexOf(word)
                        if (startRow != -1) {
                            for (i in word.indices) wordCells.add((startRow + i) to c)
                        }
                    }
                }
                if (wordCells.isNotEmpty()) {
                    positions.add(WordPosition(word, wordCells, wordsWithColors[index].second))
                }
            }
            fullGrid to positions
        } else {
            generateGridPro(gridSize, wordsWithColors)
        }
    }
    
    var foundWords by remember { mutableStateOf(setOf<String>()) }
    var selectedCells by remember { mutableStateOf(listOf<Pair<Int, Int>>()) }
    var selectionInProgress by remember { mutableStateOf(false) }
    
    val courseColor = when {
        curso.contains("Matemática") -> Color(0xFF1A237E)
        curso.contains("Religión") -> Color(0xFF795548)
        isEnglish -> Color(0xFFC62828)
        else -> Color(0xFF2E7D32)
    }
    val bgGradient = Brush.verticalGradient(listOf(courseColor, courseColor.copy(alpha = 0.8f)))

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if(isEnglish) "WORD SEARCH" else "SOPA DE LETRAS: $curso".uppercase(), fontWeight = FontWeight.Black) },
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
                    Text(if(isEnglish) "WORDS FOUND" else "PALABRAS ENCONTRADAS", color = courseColor, fontWeight = FontWeight.Black, fontSize = 16.sp)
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
                text = config3Anios?.guiaAudio ?: (if (selectionInProgress) (if(isEnglish) "SEARCHING..." else "BUSCANDO...") else (if(isEnglish) "FIND THE WORDS!" else "¡ENCUENTRA LAS PALABRAS!")),
                fontSize = if (isMath3Anios) 18.sp else 16.sp,
                fontWeight = FontWeight.Black,
                color = AccentYellow,
                modifier = Modifier.padding(12.dp),
                textAlign = TextAlign.Center
            )
            
            Card(
                modifier = Modifier.padding(8.dp).shadow(20.dp, RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(4.dp, AccentYellow),
                colors = CardDefaults.cardColors(containerColor = White)
            ) {
                Box(
                    modifier = Modifier
                        .padding(if (isMath3Anios) 15.dp else 6.dp)
                        .pointerInput(gridSize) {
                            detectDragGestures(
                                onDragStart = { offset ->
                                    playClickSound()
                                    val totalWidth = size.width.toFloat()
                                    val cellSize = totalWidth / (if (isMath3Anios) config3Anios!!.columnas else gridSize)
                                    val col = (offset.x / cellSize).toInt().coerceIn(0, (if (isMath3Anios) config3Anios!!.columnas else gridSize) - 1)
                                    val row = (offset.y / cellSize).toInt().coerceIn(0, (if (isMath3Anios) config3Anios!!.filas else gridSize) - 1)
                                    selectedCells = listOf(row to col)
                                    selectionInProgress = true
                                },
                                onDrag = { change, _ ->
                                    change.consume()
                                    val totalWidth = size.width.toFloat()
                                    val cellSize = totalWidth / (if (isMath3Anios) config3Anios!!.columnas else gridSize)
                                    val col = (change.position.x / cellSize).toInt().coerceIn(0, (if (isMath3Anios) config3Anios!!.columnas else gridSize) - 1)
                                    val row = (change.position.y / cellSize).toInt().coerceIn(0, (if (isMath3Anios) config3Anios!!.filas else gridSize) - 1)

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
                                            tts.value?.speak(word, TextToSpeech.QUEUE_FLUSH, null, null)
                                        } else if (wordNames.contains(revWord) && !foundWords.contains(revWord)) {
                                            foundWords = foundWords + revWord
                                            playFoundSound()
                                            tts.value?.speak(revWord, TextToSpeech.QUEUE_FLUSH, null, null)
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
                        val rowCount = if (isMath3Anios) config3Anios!!.filas else gridSize
                        val colCount = if (isMath3Anios) config3Anios!!.columnas else gridSize
                        
                        for (r in 0 until rowCount) {
                            Row {
                                for (c in 0 until colCount) {
                                    val char = grid[r][c]
                                    val isSelected = selectedCells.contains(r to c)
                                    val wordPos = wordPositions.find { wp -> wp.cells.contains(r to c) && foundWords.contains(wp.word) }
                                    
                                    Box(
                                        modifier = Modifier
                                            .size(if (isMath3Anios) 60.dp else 27.dp)
                                            .padding(1.dp)
                                            .clip(RoundedCornerShape(if (isMath3Anios) 8.dp else 4.dp))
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
                                            fontSize = if (isMath3Anios) 30.sp else 17.sp,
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
                        modifier = Modifier.padding(4.dp).clickable { tts.value?.speak(word, TextToSpeech.QUEUE_FLUSH, null, null) }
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
                Text(if(isEnglish) "EXIT TO MENU" else "SALIR AL MENÚ", color = White, fontWeight = FontWeight.Black, fontSize = 18.sp)
            }

            if (foundWords.isNotEmpty() && foundWords.size == wordNames.size) {
                LaunchedEffect(Unit) {
                    ManejadorRT().registrarPuntaje(
                        Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Pupiletras $curso", puntaje = 100, estrellas = 3, nivelJugado = viewModel.nivelActual, curso = curso),
                        "DOCENTE_ID", viewModel.nombreCompleto, "¡Experto en $curso!"
                    ) { _, _ -> }
                }
                VentanaVictoria(
                    titulo = if(isEnglish) "EXCELLENT!" else "¡FANTÁSTICO!",
                    puntaje = 100,
                    estrellas = 3,
                    mensaje = if(isEnglish) "You found all the words!" else "Has encontrado todas las palabras.",
                    onReintentar = { foundWords = emptySet() },
                    onSalir = onBack
                )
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
