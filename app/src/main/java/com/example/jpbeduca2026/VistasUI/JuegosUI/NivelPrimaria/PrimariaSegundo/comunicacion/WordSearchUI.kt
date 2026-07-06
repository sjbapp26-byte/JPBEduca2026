package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaSegundo.comunicacion

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun WordSearchUI(
    viewModel: AuthViewModel,
    curso: String,
    words: List<String>,
    onBack: () -> Unit
) {
    val gridSize = 10
    var grid by remember { mutableStateOf(Array(gridSize) { CharArray(gridSize) { ('A'..'Z').random() } }) }
    val foundWords = remember { mutableStateListOf<String>() }
    val selectedIndices = remember { mutableStateListOf<Int>() }
    var win by remember { mutableStateOf(false) }

    fun initGrid() {
        val newGrid = Array(gridSize) { CharArray(gridSize) { ('A'..'Z').random() } }
        words.forEach { word ->
            val row = (0 until gridSize).random()
            val col = (0 until (gridSize - word.length)).random()
            for (i in word.indices) { newGrid[row][col + i] = word[i].uppercaseChar() }
        }
        grid = newGrid
        foundWords.clear()
        selectedIndices.clear()
        win = false
    }

    LaunchedEffect(Unit) { initGrid() }

    val courseColor = when (curso) {
        "Comunicación" -> Color(0xFF1565C0); "Inglés" -> Color(0xFFC62828); "Religión" -> Color(0xFF795548)
        else -> MainGreen
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("SOPA DE LETRAS: $curso", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = courseColor, titleContentColor = White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFF1F8E9)), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(20.dp))
            Text("ENCUENTRA LAS PALABRAS:", fontWeight = FontWeight.Bold, color = Color.Gray)
            FlowRow(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.Center) {
                words.forEach { word ->
                    val found = foundWords.contains(word.uppercase())
                    Text(word, color = if (found) MainGreen else Color.Black, modifier = Modifier.padding(8.dp), fontWeight = if(found) FontWeight.Black else FontWeight.Normal)
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Card(modifier = Modifier.padding(10.dp).aspectRatio(1f).border(2.dp, courseColor, RoundedCornerShape(8.dp)), colors = CardDefaults.cardColors(containerColor = White)) {
                LazyVerticalGrid(columns = GridCells.Fixed(gridSize), modifier = Modifier.fillMaxSize()) {
                    items(gridSize * gridSize) { index ->
                        val r = index / gridSize; val c = index % gridSize
                        val isSelected = selectedIndices.contains(index)
                        Box(
                            modifier = Modifier.aspectRatio(1f).background(if (isSelected) AccentYellow.copy(0.5f) else White).border(0.5.dp, Color.LightGray).clickable {
                                if (isSelected) selectedIndices.remove(index) else selectedIndices.add(index)
                                val currentSelection = selectedIndices.map { grid[it/gridSize][it%gridSize] }.joinToString("")
                                if (words.any { it.uppercase() == currentSelection }) {
                                    foundWords.add(currentSelection); selectedIndices.clear()
                                    if (foundWords.size == words.size) win = true
                                }
                            },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(grid[r][c].toString(), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(onClick = { selectedIndices.clear() }, colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)) { Text("LIMPIAR SELECCIÓN") }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }

    if (win) {
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Sopa Letras", puntaje = 100, estrellas = 3, curso = curso), "DOCENTE_ID", viewModel.nombreCompleto, "Victoria en Sopa de Letras") {_,_->}
        }
        VentanaVictoria("¡VISTA DE ÁGUILA!", 100, 3, "Encontraste todas las palabras de $curso.", onReintentar = { initGrid() }, onSalir = onBack)
    }
}
