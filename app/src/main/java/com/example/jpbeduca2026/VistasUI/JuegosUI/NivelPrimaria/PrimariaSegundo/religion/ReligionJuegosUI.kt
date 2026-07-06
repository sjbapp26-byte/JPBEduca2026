package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaSegundo.religion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Star
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.example.jpbeduca2026.Utils.GameLogic
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JesusTimelineUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val events = remember {
        listOf(
            "Nacimiento en Belén",
            "Bautismo por Juan",
            "Milagro de los panes",
            "Última Cena",
            "Resurrección"
        ).shuffled()
    }
    val correctOrder = listOf("Nacimiento en Belén", "Bautismo por Juan", "Milagro de los panes", "Última Cena", "Resurrección")
    
    var userOrder by remember { mutableStateOf(events) }
    var win by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("VIDA DE JESÚS") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFEFEBE9)).padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Ordena los eventos cronológicamente:", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(20.dp))
            
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(userOrder) { event ->
                    Card(modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            Text(event, fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(30.dp))
            Button(onClick = { userOrder = userOrder.shuffled() }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8D6E63))) {
                Text("MEZCLAR")
            }
            Spacer(modifier = Modifier.height(10.dp))
            Button(onClick = { if(userOrder == correctOrder) win = true else userOrder = userOrder.shuffled() }, modifier = Modifier.fillMaxWidth().height(60.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF795548))) {
                Text("COMPROBAR HISTORIA", fontWeight = FontWeight.Black)
            }
        }
    }
    
    if (win) {
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Línea de Tiempo", puntaje = 150, estrellas = 3, curso = "Religión"), "DOCENTE_ID", viewModel.nombreCompleto, "Victoria en Historia de Jesús") {_,_->}
        }
        VentanaVictoria("¡SABIO DE LA BIBLIA!", 150, 3, "Conoces muy bien la vida de Jesús.", onReintentar = { userOrder = events.shuffled(); win = false }, onSalir = onBack)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MentiraOVerdadUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val questions = remember { GameLogic.getMentiraOVerdadReligion() }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var win by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("MENTIRA O VERDAD", fontWeight = FontWeight.Black) }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }) }
    ) { padding ->
        if (currentIndex < questions.size) {
            val (question, answer) = questions[currentIndex]
            Column(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFEFEBE9)).padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Text(question, fontSize = 24.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(40.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                    Button(onClick = { if(answer) score += 10; currentIndex++ }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))) {
                        Text("VERDAD", fontWeight = FontWeight.Black)
                    }
                    Button(onClick = { if(!answer) score += 10; currentIndex++ }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF44336))) {
                        Text("MENTIRA", fontWeight = FontWeight.Black)
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text("Pregunta ${currentIndex + 1} de ${questions.size}", color = Color.Gray)
            }
        } else {
            win = true
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
    }

    if (win) {
        val stars = if(score >= 80) 3 else if(score >= 50) 2 else 1
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Mentira o Verdad", puntaje = score, estrellas = stars, curso = "Religión"), "DOCENTE_ID", viewModel.nombreCompleto, "Victoria en Mentira o Verdad") {_,_->}
        }
        VentanaVictoria("¡RESULTADO FINAL!", score, stars, "Has terminado el juego de Mentira o Verdad.", onReintentar = { currentIndex = 0; score = 0; win = false }, onSalir = onBack)
    }
}

@Composable
fun PantallaResultadosReligion(score: Int, total: Int, viewModel: AuthViewModel, juego: String, onBack: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    val percentage = (score.toFloat() / total * 100).toInt()
    val stars = when {
        percentage >= 90 -> 3
        percentage >= 60 -> 2
        percentage >= 30 -> 1
        else -> 0
    }

    LaunchedEffect(Unit) {
        manejador.registrarPuntaje(
            Puntaje(
                estudianteUid = viewModel.currentUid,
                juegoTipo = juego,
                puntaje = score,
                estrellas = stars,
                nivelJugado = viewModel.nivelActual,
                curso = "Religión"
            ),
            docenteId = "DOCENTE_ID",
            estudianteNombre = viewModel.nombreCompleto,
            actividadTitulo = "Juego de Religión: $juego"
        ) { _, _ -> }
    }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("¡BUEN TRABAJO!", fontSize = 32.sp, fontWeight = FontWeight.Black, color = Color(0xFF5D4037))
        Spacer(modifier = Modifier.height(20.dp))
        Icon(Icons.Default.EmojiEvents, null, modifier = Modifier.size(120.dp), tint = Color(0xFFFFC107))
        Spacer(modifier = Modifier.height(20.dp))
        Row { repeat(3) { i -> Icon(Icons.Default.Star, null, modifier = Modifier.size(60.dp), tint = if (i < stars) Color(0xFFFFC107) else Color.LightGray) } }
        Spacer(modifier = Modifier.height(30.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = White)) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("PUNTAJE OBTENIDO", fontSize = 16.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                Text("$score / $total", fontSize = 48.sp, fontWeight = FontWeight.Black, color = Color(0xFF795548))
            }
        }
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(20.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5D4037))) {
            Text("VOLVER AL MENÚ", fontWeight = FontWeight.Black, fontSize = 20.sp)
        }
    }
}
