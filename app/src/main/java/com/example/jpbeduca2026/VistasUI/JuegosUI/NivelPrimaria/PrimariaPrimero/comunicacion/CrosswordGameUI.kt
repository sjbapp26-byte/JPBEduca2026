package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion
import com.example.jpbeduca2026.Modelo.CrosswordWord

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrosswordGameUI(
    viewModel: AuthViewModel,
    curso: String,
    palabras: List<CrosswordWord>,
    onBack: () -> Unit
) {
    val gridSize = 10
    var grid by remember { mutableStateOf(Array(gridSize) { CharArray(gridSize) { ' ' } }) }
    var userGrid by remember { mutableStateOf(Array(gridSize) { CharArray(gridSize) { ' ' } }) }
    var selectedWord by remember { mutableStateOf<CrosswordWord?>(null) }
    var win by remember { mutableStateOf(false) }
    
    // Inicializar grid con las palabras correctas
    LaunchedEffect(palabras) {
        val newGrid = Array(gridSize) { CharArray(gridSize) { ' ' } }
        palabras.forEach { cw ->
            for (i in cw.word.indices) {
                if (cw.isHorizontal) newGrid[cw.row][cw.col + i] = cw.word[i].uppercaseChar()
                else newGrid[cw.row + i][cw.col] = cw.word[i].uppercaseChar()
            }
        }
        grid = newGrid
    }

    fun checkWin(): Boolean {
        for (r in 0 until gridSize) {
            for (c in 0 until gridSize) {
                if (grid[r][c] != ' ' && grid[r][c] != userGrid[r][c]) return false
            }
        }
        return true
    }

    val bgGradient = Brush.verticalGradient(listOf(Color(0xFFE3F2FD), Color(0xFFBBDEFB)))

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("CRUCIGRAMA: $curso", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF1976D2), titleContentColor = White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).background(bgGradient).verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            
            // Grid de 10x10
            Card(
                modifier = Modifier.padding(10.dp).aspectRatio(1f).border(2.dp, Color(0xFF1976D2), RoundedCornerShape(8.dp)),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = White)
            ) {
                Column {
                    for (r in 0 until gridSize) {
                        Row(modifier = Modifier.weight(1f)) {
                            for (c in 0 until gridSize) {
                                val isOccupied = grid[r][c] != ' '
                                val isSelected = selectedWord?.let { cw ->
                                    if (cw.isHorizontal) r == cw.row && c in cw.col until (cw.col + cw.word.length)
                                    else c == cw.col && r in cw.row until (cw.row + cw.word.length)
                                } ?: false

                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .background(if (isOccupied) (if (isSelected) AccentYellow.copy(0.4f) else White) else Color.DarkGray)
                                        .border(0.5.dp, Color.LightGray)
                                        .clickable(enabled = isOccupied) {
                                            selectedWord = palabras.find { cw ->
                                                if (cw.isHorizontal) r == cw.row && c in cw.col until (cw.col + cw.word.length)
                                                else c == cw.col && r in cw.row until (cw.row + cw.word.length)
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isOccupied) {
                                        Text(
                                            text = if (userGrid[r][c] == ' ') "" else userGrid[r][c].toString(),
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color.Black
                                        )
                                        // Número de pista si es el inicio de una palabra
                                        val wordIndex = palabras.indexOfFirst { it.row == r && it.col == c }
                                        if (wordIndex != -1) {
                                            Text(
                                                text = (wordIndex + 1).toString(),
                                                fontSize = 8.sp,
                                                modifier = Modifier.align(Alignment.TopStart).padding(2.dp),
                                                color = Color.Gray
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Panel de Pista y Teclado Virtual (simplificado con entrada de texto para la palabra seleccionada)
            if (selectedWord != null) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = White),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Lightbulb, null, tint = AccentYellow)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("PISTA: ${selectedWord!!.clue}", fontWeight = FontWeight.Bold, color = Color.DarkGray)
                        }
                        
                        var inputVal by remember(selectedWord) { mutableStateOf("") }
                        
                        OutlinedTextField(
                            value = inputVal,
                            onValueChange = { 
                                if (it.length <= selectedWord!!.word.length) {
                                    inputVal = it.uppercase()
                                    val newUserGrid = userGrid.map { row -> row.copyOf() }.toTypedArray()
                                    for (i in inputVal.indices) {
                                        if (selectedWord!!.isHorizontal) newUserGrid[selectedWord!!.row][selectedWord!!.col + i] = inputVal[i]
                                        else newUserGrid[selectedWord!!.row + i][selectedWord!!.col] = inputVal[i]
                                    }
                                    userGrid = newUserGrid
                                    if (checkWin()) win = true
                                }
                            },
                            label = { Text("Escribe la palabra") },
                            modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen)
                        )
                    }
                }
            } else {
                Text("Toca un cuadro blanco para ver la pista", color = Color.Gray, modifier = Modifier.padding(20.dp))
            }
            
            Spacer(modifier = Modifier.height(30.dp))
            
            // Listado de Pistas
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
                Text("LISTA DE PISTAS:", fontWeight = FontWeight.Black, color = Color(0xFF1976D2))
                palabras.forEachIndexed { index, cw ->
                    Text("${index + 1}. ${cw.clue}", fontSize = 14.sp, modifier = Modifier.padding(vertical = 4.dp))
                }
            }
            
            Spacer(modifier = Modifier.height(100.dp))
        }
    }

    if (win) {
        val pts = 150
        val stars = 3
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(
                Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Crucigrama", puntaje = pts, estrellas = stars, curso = curso), 
                "DOCENTE_ID", 
                viewModel.nombreCompleto, 
                "Completó el Crucigrama"
            ) {_,_->}
        }
        VentanaVictoria("¡ERUDITO DEL CURSO!", pts, stars, "Has completado todas las palabras correctamente.", onReintentar = { win = false; userGrid = Array(gridSize) { CharArray(gridSize) { ' ' } } }, onSalir = onBack)
    }
}
