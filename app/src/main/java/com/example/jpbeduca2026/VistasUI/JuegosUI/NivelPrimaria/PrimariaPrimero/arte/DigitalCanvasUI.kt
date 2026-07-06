package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.arte

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ui.theme.*

data class PathState(val path: Path, val color: Color, val strokeWidth: Float)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DigitalCanvasUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val paths = remember { mutableStateListOf<PathState>() }
    var currentPath by remember { mutableStateOf<Path?>(null) }
    var currentColor by remember { mutableStateOf(Color.Red) }
    var currentWidth by remember { mutableStateOf(10f) }
    var win by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("LIENZO DIGITAL", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                actions = {
                    IconButton(onClick = { paths.clear() }) { Icon(Icons.Default.Delete, null, tint = White) }
                    IconButton(onClick = { win = true }) { Icon(Icons.Default.Save, null, tint = AccentYellow) }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF9C27B0), titleContentColor = White)
            )
        },
        bottomBar = {
            Surface(modifier = Modifier.fillMaxWidth().height(100.dp), color = White, shadowElevation = 10.dp) {
                Row(modifier = Modifier.fillMaxSize().padding(10.dp), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                    listOf(Color.Red, Color.Blue, Color.Yellow, Color.Green, Color.Black).forEach { color ->
                        Box(modifier = Modifier.size(45.dp).clip(CircleShape).background(color).clickable { currentColor = color }) {
                            if (currentColor == color) Icon(Icons.Default.Clear, null, tint = White, modifier = Modifier.align(Alignment.Center))
                        }
                    }
                    Slider(value = currentWidth, onValueChange = { currentWidth = it }, valueRange = 5f..50f, modifier = Modifier.width(100.dp))
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFEEEEEE))
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            currentPath = Path().apply { moveTo(offset.x, offset.y) }
                        },
                        onDrag = { change, dragAmount ->
                            currentPath?.lineTo(change.position.x, change.position.y)
                        },
                        onDragEnd = {
                            currentPath?.let { paths.add(PathState(it, currentColor, currentWidth)) }
                            currentPath = null
                        }
                    )
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                paths.forEach { ps ->
                    drawPath(path = ps.path, color = ps.color, style = Stroke(width = ps.strokeWidth, cap = StrokeCap.Round))
                }
                currentPath?.let {
                    drawPath(path = it, color = currentColor, style = Stroke(width = currentWidth, cap = StrokeCap.Round))
                }
            }
            
            if (paths.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("¡Usa tus dedos para dibujar algo!", color = Color.LightGray, fontWeight = FontWeight.Bold)
                }
            }
        }
    }

    if (win) {
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Dibujo", puntaje = 200, estrellas = 3, curso = "Arte"), "DOCENTE_ID", viewModel.nombreCompleto, "Gran Obra de Arte") {_,_->}
        }
        VentanaVictoria("¡ARTISTA GENIAL!", 200, 3, "Tu dibujo ha quedado fantástico.", onReintentar = { paths.clear(); win = false }, onSalir = onBack)
    }
}
