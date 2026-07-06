package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaTercero.ciencia

import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClasificaResiduosUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    
    val items = listOf(
        "Cáscara de Plátano" to "Orgánico",
        "Botella de Vidrio" to "Reciclable",
        "Papel Usado" to "Reciclable",
        "Restos de Manzana" to "Orgánico",
        "Lata de Atún" to "Reciclable"
    ).shuffled()
    
    var index by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var win by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("CLASIFICA RESIDUOS", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF388E3C), titleContentColor = White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFE8F5E9)), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(50.dp))
            
            Text("¿Dónde va este residuo?", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
            
            Spacer(modifier = Modifier.height(30.dp))
            
            Card(modifier = Modifier.size(250.dp, 150.dp), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(items[index].first, fontSize = 24.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center)
                }
            }
            
            Spacer(modifier = Modifier.height(60.dp))
            
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                BinButton("ORGÁNICO", Color(0xFF795548), Modifier.weight(1f)) {
                    if (items[index].second == "Orgánico") score += 20 else toneGenerator.startTone(ToneGenerator.TONE_SUP_ERROR, 200)
                    if (index < items.size - 1) index++ else win = true
                }
                BinButton("RECICLABLE", Color(0xFF1976D2), Modifier.weight(1f)) {
                    if (items[index].second == "Reciclable") score += 20 else toneGenerator.startTone(ToneGenerator.TONE_SUP_ERROR, 200)
                    if (index < items.size - 1) index++ else win = true
                }
            }
        }
    }
    
    if (win) {
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Clasifica", puntaje = score, estrellas = 3, curso = "Ciencia y Ambiente"), "DOCENTE_ID", viewModel.nombreCompleto, "Gran Reciclador") {_,_->}
        }
        VentanaVictoria("¡AMIGO DE LA TIERRA!", score, 3, "Sabes clasificar los residuos perfectamente.", onReintentar = { index = 0; score = 0; win = false }, onSalir = onBack)
    }
}

@Composable
fun BinButton(text: String, color: Color, modifier: Modifier, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = modifier.height(120.dp), shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = color)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("🗑️", fontSize = 30.sp)
            Text(text, fontWeight = FontWeight.Black, textAlign = TextAlign.Center)
        }
    }
}
