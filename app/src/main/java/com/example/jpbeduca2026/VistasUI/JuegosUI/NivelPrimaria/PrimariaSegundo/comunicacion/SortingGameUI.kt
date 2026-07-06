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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
fun SortingGameUI(
    viewModel: AuthViewModel,
    curso: String,
    title: String,
    category1: String,
    category2: String,
    items: List<Pair<String, Int>>, // Item and Category (1 or 2)
    onBack: () -> Unit
) {
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    
    var currentItemIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var win by remember { mutableStateOf(false) }
    var lives by remember { mutableIntStateOf(3) }
    var gameOver by remember { mutableStateOf(false) }

    val courseColor = when (curso) {
        "Comunicación" -> Color(0xFF1565C0)
        "Ciencia y Ambiente" -> Color(0xFF00796B)
        "Religión" -> Color(0xFF795548)
        else -> MainGreen
    }

    fun handleSelection(cat: Int) {
        if (items[currentItemIndex].second == cat) {
            score += 20
            toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50)
        } else {
            lives--
            toneGenerator.startTone(ToneGenerator.TONE_SUP_ERROR, 200)
            if (lives == 0) gameOver = true
        }
        
        if (!gameOver) {
            if (currentItemIndex < items.size - 1) currentItemIndex++
            else win = true
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(title.uppercase(), fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = courseColor, titleContentColor = White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFF8F9FA)), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(20.dp))
            
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Puntos: $score", fontWeight = FontWeight.Bold)
                Text("Vidas: ${"❤️".repeat(lives)}", color = Color.Red, fontWeight = FontWeight.Black)
            }
            
            Spacer(modifier = Modifier.height(40.dp))
            
            Text("¿QUÉ TIPO ES ESTE ELEMENTO?", color = Color.Gray, fontWeight = FontWeight.Bold)
            
            Spacer(modifier = Modifier.height(20.dp))
            
            // Item Card
            Card(
                modifier = Modifier.size(220.dp).padding(10.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = items[currentItemIndex].first, fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.Black, textAlign = TextAlign.Center)
                }
            }
            
            Spacer(modifier = Modifier.height(60.dp))
            
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(
                    onClick = { handleSelection(1) },
                    modifier = Modifier.weight(1f).height(100.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF42A5F5))
                ) {
                    Text(category1, fontWeight = FontWeight.Black, fontSize = 18.sp, textAlign = TextAlign.Center)
                }
                
                Button(
                    onClick = { handleSelection(2) },
                    modifier = Modifier.weight(1f).height(100.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF66BB6A))
                ) {
                    Text(category2, fontWeight = FontWeight.Black, fontSize = 18.sp, textAlign = TextAlign.Center)
                }
            }
        }
    }

    if (win) {
        val stars = if(lives == 3) 3 else if(lives == 2) 2 else 1
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = title, puntaje = score, estrellas = stars, curso = curso), "DOCENTE_ID", viewModel.nombreCompleto, "Victoria en Desafío de Clasificación") {_,_->}
        }
        VentanaVictoria(title, score, stars, "Eres un experto clasificando elementos de $curso.", onReintentar = { currentItemIndex = 0; score = 0; lives = 3; win = false; gameOver = false }, onSalir = onBack)
    }
}
