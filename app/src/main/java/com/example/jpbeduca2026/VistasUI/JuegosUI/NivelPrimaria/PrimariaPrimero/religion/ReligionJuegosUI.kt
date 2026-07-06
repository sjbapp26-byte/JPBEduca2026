package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.religion

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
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
    val allEvents = remember { GameLogic.getJesusPublicLifeEvents() }
    // Seleccionamos un subconjunto aleatorio de 7 eventos para mantener el interés pero cubrir más
    val gameEvents = remember { allEvents.shuffled().take(7) }
    val correctOrder = remember { allEvents.filter { it in gameEvents } }
    var userOrder by remember { mutableStateOf(gameEvents.shuffled()) }
    var selectedIndices by remember { mutableStateOf<List<Int>>(emptyList()) }
    var win by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var attempts by remember { mutableIntStateOf(0) }

    fun swap(i: Int, j: Int) {
        val newList = userOrder.toMutableList()
        val temp = newList[i]
        newList[i] = newList[j]
        newList[j] = temp
        userOrder = newList
        attempts++
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("VIDA PÚBLICA DE JESÚS", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF5D4037), titleContentColor = White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFF5F5DC)).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(4.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "ORDENA CRONOLÓGICAMENTE",
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF5D4037),
                        fontSize = 18.sp
                    )
                    Text(
                        "Toca dos tarjetas para intercambiarlas hasta que el orden sea el correcto.",
                        textAlign = TextAlign.Center,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                itemsIndexed(userOrder) { index, event ->
                    val isSelected = selectedIndices.contains(index)
                    Card(
                        onClick = {
                            if (isSelected) {
                                selectedIndices = emptyList()
                            } else {
                                selectedIndices = selectedIndices + index
                                if (selectedIndices.size == 2) {
                                    swap(selectedIndices[0], selectedIndices[1])
                                    selectedIndices = emptyList()
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth().animateContentSize(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Color(0xFFD7CCC8) else White
                        ),
                        border = BorderStroke(if (isSelected) 3.dp else 1.dp, if (isSelected) Color(0xFF5D4037) else Color.LightGray),
                        elevation = CardDefaults.cardElevation(if (isSelected) 8.dp else 2.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Surface(
                                color = Color(0xFF5D4037),
                                shape = CircleShape,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("${index + 1}", color = White, fontWeight = FontWeight.Black)
                                }
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = event,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.DarkGray,
                                modifier = Modifier.weight(1f)
                            )
                            if (isSelected) {
                                Icon(Icons.Default.Star, null, tint = Color(0xFFFFC107))
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    if (userOrder == correctOrder) {
                        score = 100
                        win = true
                    } else {
                        // Feedback visual de error (opcional)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(65.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF795548)),
                elevation = ButtonDefaults.buttonElevation(8.dp)
            ) {
                Text("VERIFICAR ORDEN", fontWeight = FontWeight.Black, fontSize = 20.sp)
            }
        }
    }

    if (win) {
        val finalScore = score
        val stars = if(attempts <= 10) 3 else if(attempts <= 15) 2 else 1
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(
                Puntaje(
                    estudianteUid = viewModel.currentUid,
                    juegoTipo = "Vida de Jesús",
                    puntaje = finalScore,
                    estrellas = stars,
                    curso = "Religión"
                ),
                "DOCENTE_ID",
                viewModel.nombreCompleto,
                "Maestro de la Vida de Jesús"
            ) { _, _ -> }
        }
        VentanaVictoria(
            titulo = "¡ORDEN PERFECTO!",
            puntaje = finalScore,
            estrellas = stars,
            mensaje = "Has ordenado correctamente los momentos de la vida pública de Jesús.",
            onReintentar = {
                val newEvents = allEvents.shuffled().take(7)
                userOrder = newEvents.shuffled()
                win = false
                attempts = 0
            },
            onSalir = onBack
        )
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
