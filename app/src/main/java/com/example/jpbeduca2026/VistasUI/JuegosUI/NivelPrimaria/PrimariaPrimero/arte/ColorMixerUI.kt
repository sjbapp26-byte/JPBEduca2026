package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.arte

import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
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
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColorMixerUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    
    var color1 by remember { mutableStateOf<Color?>(null) }
    var color2 by remember { mutableStateOf<Color?>(null) }
    var mixedColor by remember { mutableStateOf(Color.White) }
    
    var targetColor by remember { mutableStateOf(Color.Green) }
    var score by remember { mutableIntStateOf(0) }
    var win by remember { mutableStateOf(false) }

    val primaries = listOf(
        "Rojo" to Color.Red,
        "Azul" to Color.Blue,
        "Amarillo" to Color.Yellow,
        "Blanco" to Color.White,
        "Negro" to Color.Black
    )

    val combinations = mapOf(
        setOf(Color.Red, Color.Yellow) to Color(0xFFFF9800), // Naranja
        setOf(Color.Blue, Color.Yellow) to Color.Green,
        setOf(Color.Red, Color.Blue) to Color(0xFF9C27B0), // Morado
        setOf(Color.Red, Color.White) to Color(0xFFFFC0CB), // Rosado
        setOf(Color.Black, Color.White) to Color.Gray,
        setOf(Color.Blue, Color.White) to Color(0xFF03A9F4) // Celeste
    )

    fun resetRound() {
        color1 = null
        color2 = null
        mixedColor = Color.White
        targetColor = combinations.values.random()
        win = false
    }

    LaunchedEffect(Unit) { resetRound() }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("LABORATORIO DE COLOR", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF9C27B0), titleContentColor = White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFF3E5F5)), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(20.dp))
            
            Text("OBJETIVO:", fontWeight = FontWeight.Black, fontSize = 18.sp, color = Color.DarkGray)
            Box(modifier = Modifier.size(100.dp).clip(RoundedCornerShape(20.dp)).background(targetColor).border(4.dp, White, RoundedCornerShape(20.dp)))
            
            Spacer(modifier = Modifier.height(30.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                ColorSlot(color1) { color1 = null }
                Icon(Icons.Default.Add, null, modifier = Modifier.padding(horizontal = 10.dp))
                ColorSlot(color2) { color2 = null }
                Text(" = ", fontSize = 30.sp, fontWeight = FontWeight.Black)
                Box(modifier = Modifier.size(80.dp).clip(CircleShape).background(mixedColor).border(2.dp, Color.Gray, CircleShape))
            }
            
            Spacer(modifier = Modifier.height(40.dp))
            
            Text("COLORES PRIMARIOS:", fontWeight = FontWeight.Bold, color = Color.Gray)
            Row(modifier = Modifier.fillMaxWidth().padding(20.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                primaries.forEach { (name, color) ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(modifier = Modifier.size(50.dp).clip(CircleShape).background(color).border(2.dp, Color.LightGray, CircleShape).clickable {
                            toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50)
                            if (color1 == null) color1 = color
                            else if (color2 == null) color2 = color
                            
                            if (color1 != null && color2 != null) {
                                mixedColor = combinations[setOf(color1!!, color2!!)] ?: Color.LightGray
                                if (mixedColor == targetColor) {
                                    score += 100
                                    win = true
                                }
                            }
                        })
                        Text(name, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            Button(onClick = { resetRound() }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9C27B0)), modifier = Modifier.padding(bottom = 40.dp)) {
                Icon(Icons.Default.Refresh, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("LIMPIAR MEZCLA")
            }
        }
    }

    if (win) {
        VentanaVictoria("¡MAESTRO DEL COLOR!", 100, 3, "Has logrado la mezcla perfecta.", onReintentar = { resetRound() }, onSalir = onBack)
    }
}

@Composable
fun ColorSlot(color: Color?, onClear: () -> Unit) {
    Box(modifier = Modifier.size(80.dp).clip(CircleShape).background(color ?: Color.Transparent).border(2.dp, Color.LightGray, CircleShape).clickable { onClear() }, contentAlignment = Alignment.Center) {
        if (color == null) Text("?", color = Color.LightGray, fontSize = 30.sp, fontWeight = FontWeight.Black)
    }
}
