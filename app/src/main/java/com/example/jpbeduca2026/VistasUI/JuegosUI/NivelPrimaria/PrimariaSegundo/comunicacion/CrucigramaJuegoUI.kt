package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaSegundo.comunicacion

import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay

data class CrosswordCell(
    val row: Int,
    val col: Int,
    val correctChar: Char,
    val number: Int? = null,
    val hClue: String? = null,
    val vClue: String? = null
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrucigramaJuegoUI(viewModel: AuthViewModel, curso: String, onBack: () -> Unit) {
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    
    fun playClickSound() { toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50) }

    DisposableEffect(Unit) {
        onDispose { toneGenerator.release() }
    }

    val mathData = remember {
        listOf(
            CrosswordCell(1, 1, 'G', 1, hClue = "Rama de la matemática que estudia figuras", vClue = "Unidad de medida de ángulos"),
            CrosswordCell(1, 2, 'E'), CrosswordCell(1, 3, 'O'), CrosswordCell(1, 4, 'M'), CrosswordCell(1, 5, 'E'), CrosswordCell(1, 6, 'T'), CrosswordCell(1, 7, 'R'), CrosswordCell(1, 8, 'I'), CrosswordCell(1, 9, 'A'),
            CrosswordCell(2, 1, 'R'), CrosswordCell(3, 1, 'A'), CrosswordCell(4, 1, 'D'), CrosswordCell(5, 1, 'O'),
            CrosswordCell(3, 1, 'A', 2, hClue = "Resultado de la suma"),
            CrosswordCell(3, 2, 'D'), CrosswordCell(3, 3, 'I'), CrosswordCell(3, 4, 'C'), CrosswordCell(3, 5, 'I'), CrosswordCell(3, 6, 'O'), CrosswordCell(3, 7, 'N'),
            CrosswordCell(1, 4, 'M', 3, vClue = "Número que se repite más en estadística"),
            CrosswordCell(2, 4, 'O'), CrosswordCell(4, 4, 'D'), CrosswordCell(5, 4, 'A'),
            CrosswordCell(5, 1, 'O', 4, hClue = "Figura de ocho lados"),
            CrosswordCell(5, 2, 'C'), CrosswordCell(5, 3, 'T'), CrosswordCell(5, 4, 'A'), CrosswordCell(5, 5, 'G'), CrosswordCell(5, 6, 'O'), CrosswordCell(5, 7, 'N'), CrosswordCell(5, 8, 'O'),
            CrosswordCell(1, 7, 'R', 5, vClue = "Línea que une el centro con un punto de la circ."),
            CrosswordCell(2, 7, 'A'), CrosswordCell(3, 7, 'D'), CrosswordCell(4, 7, 'I'), CrosswordCell(6, 7, 'O')
        )
    }

    val commData = remember {
        listOf(
            CrosswordCell(1, 1, 'L', 1, hClue = "Sistema de signos para comunicarse", vClue = "Donde leemos historias"),
            CrosswordCell(1, 2, 'E'), CrosswordCell(1, 3, 'N'), CrosswordCell(1, 4, 'G'), CrosswordCell(1, 5, 'U'), CrosswordCell(1, 6, 'A'), CrosswordCell(1, 7, 'J'), CrosswordCell(1, 8, 'E'),
            CrosswordCell(2, 1, 'I'), CrosswordCell(3, 1, 'B'), CrosswordCell(4, 1, 'R'), CrosswordCell(5, 1, 'O'),
            CrosswordCell(3, 1, 'B', 2, hClue = "Puntos que indican pausa larga"),
            CrosswordCell(3, 2, 'L'), CrosswordCell(3, 3, 'A'), CrosswordCell(3, 4, 'N'), CrosswordCell(3, 5, 'C'), CrosswordCell(3, 6, 'O'),
            CrosswordCell(1, 4, 'G', 3, vClue = "Palabra que indica acción"),
            CrosswordCell(2, 4, 'E'), CrosswordCell(3, 4, 'N'), CrosswordCell(4, 4, 'E'), CrosswordCell(5, 4, 'R'), CrosswordCell(6, 4, 'O'),
            CrosswordCell(5, 1, 'O', 4, hClue = "Antónimo de oscuro"),
            CrosswordCell(5, 2, 'R'), CrosswordCell(5, 3, 'O')
        )
    }

    val cienciaData = remember {
        listOf(
            CrosswordCell(1, 1, 'C', 1, hClue = "Unidad básica de la vida", vClue = "El centro del sistema solar"),
            CrosswordCell(1, 2, 'E'), CrosswordCell(1, 3, 'L'), CrosswordCell(1, 4, 'U'), CrosswordCell(1, 5, 'L'), CrosswordCell(1, 6, 'A'),
            CrosswordCell(2, 1, 'E'), CrosswordCell(3, 1, 'L'), CrosswordCell(4, 1, 'U'),
            CrosswordCell(3, 1, 'L', 2, hClue = "Satélite natural de la Tierra"),
            CrosswordCell(3, 2, 'U'), CrosswordCell(3, 3, 'N'), CrosswordCell(3, 4, 'A'),
            CrosswordCell(1, 4, 'U', 3, vClue = "Todo lo que ocupa un lugar en el espacio"),
            CrosswordCell(2, 4, 'N'), CrosswordCell(4, 4, 'I'), CrosswordCell(5, 4, 'V'), CrosswordCell(6, 4, 'E'), CrosswordCell(7, 4, 'R'), CrosswordCell(8, 4, 'S'), CrosswordCell(9, 4, 'O'),
            CrosswordCell(5, 1, 'A', 4, hClue = "Líquido vital"),
            CrosswordCell(5, 2, 'G'), CrosswordCell(5, 3, 'U'), CrosswordCell(5, 4, 'A')
        )
    }

    val crosswordCells = when(curso) {
        "Matemática" -> mathData
        "Ciencia y Ambiente" -> cienciaData
        "Religión" -> emptyList()
        else -> commData
    }.distinctBy { it.row to it.col }

    var userInputs by remember { mutableStateOf(mutableMapOf<Pair<Int, Int>, String>()) }
    var selectedCell by remember { mutableStateOf<Pair<Int, Int>?>(null) }
    var seconds by remember { mutableIntStateOf(0) }
    var isGameOver by remember { mutableStateOf(false) }
    val focusRequesters = remember { mutableMapOf<Pair<Int, Int>, FocusRequester>() }

    LaunchedEffect(isGameOver) { while (!isGameOver) { delay(1000); seconds++ } }

    val isComplete = crosswordCells.isNotEmpty() && crosswordCells.all { cell -> 
        userInputs[cell.row to cell.col]?.uppercase() == cell.correctChar.toString() 
    }
    
    if (isComplete && !isGameOver) isGameOver = true

    val currentCourseColor = when(curso) {
        "Matemática" -> Color(0xFF4A148C)
        "Ciencia y Ambiente" -> Color(0xFF1B5E20)
        "Religión" -> Color(0xFF795548)
        else -> Color(0xFF0D47A1)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("CRUCIGRAMA PROFESIONAL: $curso", fontWeight = FontWeight.Black, fontSize = 18.sp) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = currentCourseColor, titleContentColor = White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF5F5F5))
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            Card(
                shape = RoundedCornerShape(16.dp), 
                colors = CardDefaults.cardColors(containerColor = currentCourseColor), 
                modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                    Icon(Icons.Default.Timer, null, tint = AccentYellow, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("TIEMPO TRANSCURRIDO: ${seconds / 60}:${(seconds % 60).toString().padStart(2, '0')}", color = White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .padding(8.dp)
                    .shadow(10.dp, RoundedCornerShape(4.dp))
                    .background(Color.Black)
                    .border(2.dp, Color.Black)
            ) {
                Column {
                    for (r in 0 until 11) {
                        Row {
                            for (c in 0 until 11) {
                                val cellData = crosswordCells.find { it.row == r && it.col == c }
                                val isPlayable = cellData != null
                                val isSelected = selectedCell == (r to c)
                                val focusRequester = focusRequesters.getOrPut(r to c) { FocusRequester() }
                                
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .background(if (!isPlayable) Color.Black else if (isSelected) AccentYellow.copy(alpha = 0.5f) else Color.White)
                                        .border(0.5.dp, if(isPlayable) Color.LightGray else Color.Transparent)
                                        .clickable(enabled = isPlayable) { 
                                            playClickSound()
                                            selectedCell = r to c
                                            focusRequester.requestFocus() 
                                        }, 
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isPlayable) {
                                        if (cellData?.number != null) {
                                            Text(
                                                text = cellData.number.toString(), 
                                                fontSize = 9.sp, 
                                                fontWeight = FontWeight.Bold, 
                                                modifier = Modifier.align(Alignment.TopStart).padding(2.dp), 
                                                color = Color.Black
                                            )
                                        }
                                        BasicTextField(
                                            value = userInputs[r to c] ?: "", 
                                            onValueChange = { input -> 
                                                if (input.length <= 1) { 
                                                    val char = input.uppercase()
                                                    val newInputs = userInputs.toMutableMap()
                                                    newInputs[r to c] = char
                                                    userInputs = newInputs
                                                    
                                                    if (char.isNotEmpty()) {
                                                        val nextH = crosswordCells.find { it.row == r && it.col == c + 1 }
                                                        val nextV = crosswordCells.find { it.row == r + 1 && it.col == c }
                                                        
                                                        if (nextH != null) {
                                                            selectedCell = r to c + 1
                                                            focusRequesters[r to c + 1]?.requestFocus()
                                                        } else if (nextV != null) {
                                                            selectedCell = r + 1 to c
                                                            focusRequesters[r + 1 to c]?.requestFocus()
                                                        }
                                                    }
                                                } 
                                            }, 
                                            modifier = Modifier.fillMaxSize().focusRequester(focusRequester).wrapContentHeight(), 
                                            textStyle = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black, textAlign = TextAlign.Center), 
                                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters), 
                                            singleLine = true
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), 
                shape = RoundedCornerShape(12.dp), 
                colors = CardDefaults.cardColors(containerColor = White), 
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("PISTAS DEL DESAFÍO", fontSize = 20.sp, fontWeight = FontWeight.Black, color = currentCourseColor)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 2.dp, color = currentCourseColor.copy(alpha = 0.1f))
                    
                    Text("↔️ HORIZONTALES", fontWeight = FontWeight.ExtraBold, color = currentCourseColor, fontSize = 16.sp)
                    crosswordCells.filter { it.hClue != null }.sortedBy { it.number }.forEach { 
                        Text("${it.number}. ${it.hClue}", fontSize = 14.sp, modifier = Modifier.padding(vertical = 4.dp), color = Color.DarkGray) 
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text("↕️ VERTICALES", fontWeight = FontWeight.ExtraBold, color = currentCourseColor, fontSize = 16.sp)
                    crosswordCells.filter { it.vClue != null }.sortedBy { it.number }.forEach { 
                        Text("${it.number}. ${it.vClue}", fontSize = 14.sp, modifier = Modifier.padding(vertical = 4.dp), color = Color.DarkGray) 
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(30.dp))
            
            Button(
                onClick = {
                    val correct = crosswordCells.all { userInputs[it.row to it.col]?.uppercase() == it.correctChar.toString() }
                    if(correct) isGameOver = true
                }, 
                modifier = Modifier.fillMaxWidth(0.8f).height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = currentCourseColor),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("VERIFICAR RESPUESTAS", fontWeight = FontWeight.Black)
            }

            Spacer(modifier = Modifier.height(12.dp))

            var showHint by remember { mutableStateOf(false) }
            OutlinedButton(
                onClick = { showHint = true },
                modifier = Modifier.fillMaxWidth(0.6f),
                border = BorderStroke(1.dp, currentCourseColor),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Lightbulb, null, tint = currentCourseColor)
                Spacer(modifier = Modifier.width(8.dp))
                Text("VER UNA AYUDA", color = currentCourseColor)
            }

            if (showHint) {
                AlertDialog(
                    onDismissRequest = { showHint = false },
                    title = { Text("Pista de Sabio") },
                    text = { 
                        val cell = crosswordCells.filter { (userInputs[it.row to it.col] ?: "").isEmpty() }.randomOrNull()
                        if (cell != null) {
                            Text("En la celda (${cell.row}, ${cell.col}) va la letra: ${cell.correctChar}")
                        } else {
                            Text("¡Ya llenaste todas las celdas!")
                        }
                    },
                    confirmButton = { TextButton(onClick = { showHint = false }) { Text("GRACIAS") } }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            
            TextButton(onClick = onBack) {
                Text("SALIR AL MENÚ", color = Color.Gray, fontWeight = FontWeight.Bold)
            }
            
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
    if (isGameOver) VictoryDialogCrucigrama(viewModel, curso, seconds, onBack)
}

@Composable
fun VictoryDialogCrucigrama(viewModel: AuthViewModel, curso: String, seconds: Int, onBack: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    val stars = when { seconds < 120 -> 3; seconds < 240 -> 2; else -> 1 }
    
    LaunchedEffect(Unit) {
        manejador.registrarPuntaje(
            Puntaje(
                estudianteUid = viewModel.currentUid, 
                juegoTipo = "Crucigrama $curso", 
                puntaje = 100, 
                estrellas = stars, 
                nivelJugado = viewModel.nivelActual, 
                curso = curso
            ), 
            docenteId = "DOCENTE_ID", 
            estudianteNombre = viewModel.nombreCompleto, 
            actividadTitulo = "¡Sabio del Crucigrama!"
        ) { _, _ -> }
    }

    Dialog(onDismissRequest = onBack) {
        Card(
            shape = RoundedCornerShape(32.dp), 
            colors = CardDefaults.cardColors(containerColor = White), 
            modifier = Modifier.fillMaxWidth().padding(16.dp).border(6.dp, AccentYellow, RoundedCornerShape(32.dp))
        ) {
            Column(modifier = Modifier.padding(30.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("¡VICTORIA MAGISTRAL!", fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color(0xFF4A148C), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(20.dp))
                Icon(Icons.Default.EmojiEvents, null, tint = AccentYellow, modifier = Modifier.size(110.dp))
                Spacer(modifier = Modifier.height(20.dp))
                Row { repeat(3) { i -> Icon(Icons.Default.Star, null, tint = if (i < stars) AccentYellow else Color.LightGray, modifier = Modifier.size(50.dp)) } }
                Spacer(modifier = Modifier.height(10.dp))
                Text("Completado en ${seconds/60}m ${seconds%60}s", fontWeight = FontWeight.Bold, color = GrayText)
                Spacer(modifier = Modifier.height(30.dp))
                Button(
                    onClick = onBack, 
                    modifier = Modifier.fillMaxWidth().height(60.dp), 
                    shape = RoundedCornerShape(25.dp), 
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A148C))
                ) { 
                    Text("¡CONTINUAR!", fontWeight = FontWeight.Black, fontSize = 18.sp) 
                }
            }
        }
    }
}
