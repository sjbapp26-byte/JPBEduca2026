package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.ciencia

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.Utils.GameLogic
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.comunicacion.QuizJuegoUI
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CienciaJuegosUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    var itemsToClassify by remember { mutableStateOf(GameLogic.getWasteClassificationData()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var showResults by remember { mutableStateOf(false) }

    val bins = listOf(
        BinData("Blanco", "Plástico/Vidrio", Color(0xFFE0E0E0), Color.Black),
        BinData("Azul", "Papel/Cartón", Color(0xFF1976D2), White),
        BinData("Marrón", "Orgánico", Color(0xFF795548), White),
        BinData("Negro", "No Reciclable", Color(0xFF212121), White)
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("CLASIFICA LOS RESIDUOS", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = MainGreen, titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFF1F8E9))) {
            if (showResults) {
                PantallaResultadosCiencia(score, itemsToClassify.size * 10, viewModel, "Clasifica Residuos", onBack)
            } else if (currentIndex < itemsToClassify.size) {
                val currentItem = itemsToClassify[currentIndex]
                Column(modifier = Modifier.fillMaxSize().padding(20.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("¡Arrastra o toca el contenedor correcto!", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkGreen, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(30.dp))
                    
                    Card(modifier = Modifier.size(180.dp).shadow(10.dp, RoundedCornerShape(24.dp)), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Delete, null, tint = MainGreen, modifier = Modifier.size(60.dp))
                                Text(currentItem.first, fontSize = 20.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center, modifier = Modifier.padding(10.dp))
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(40.dp))
                    
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        bins.take(2).forEach { bin ->
                            BinItem(bin, modifier = Modifier.weight(1f)) {
                                if (bin.name == currentItem.second) score += 10
                                currentIndex++
                                if (currentIndex == itemsToClassify.size) showResults = true
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        bins.drop(2).forEach { bin ->
                            BinItem(bin, modifier = Modifier.weight(1f)) {
                                if (bin.name == currentItem.second) score += 10
                                currentIndex++
                                if (currentIndex == itemsToClassify.size) showResults = true
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.weight(1f))
                    Text("Progreso: ${currentIndex}/${itemsToClassify.size}", fontWeight = FontWeight.Bold, color = GrayText)
                }
            }
        }
    }
}

@Composable
fun BinItem(bin: BinData, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = modifier.height(120.dp),
        colors = CardDefaults.cardColors(containerColor = bin.color),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Icon(Icons.Default.DeleteSweep, null, tint = bin.textColor, modifier = Modifier.size(40.dp))
            Text(bin.label, color = bin.textColor, fontWeight = FontWeight.Black, fontSize = 12.sp, textAlign = TextAlign.Center)
        }
    }
}

data class BinData(val name: String, val label: String, val color: Color, val textColor: Color)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalvaPlanetaUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    var actions by remember { mutableStateOf(GameLogic.getSavePlanetActions()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var showResults by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("SALVA EL PLANETA", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF1976D2), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFE3F2FD))) {
            if (showResults) {
                PantallaResultadosCiencia(score, actions.size * 10, viewModel, "Salva el Planeta", onBack)
            } else if (currentIndex < actions.size) {
                val currentAction = actions[currentIndex]
                Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("¿Esta acción ayuda al planeta? 🌍", fontSize = 22.sp, fontWeight = FontWeight.Black, color = Color(0xFF1565C0), textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(40.dp))
                    
                    Card(modifier = Modifier.fillMaxWidth().height(200.dp).shadow(8.dp, RoundedCornerShape(30.dp)), shape = RoundedCornerShape(30.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().padding(20.dp)) {
                            Text(currentAction.first, fontSize = 24.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color.DarkGray)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(60.dp))
                    
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                        Button(
                            onClick = {
                                if (currentAction.second) score += 10
                                currentIndex++
                                if (currentIndex == actions.size) showResults = true
                            },
                            modifier = Modifier.weight(1f).height(100.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Check, null, modifier = Modifier.size(40.dp))
                                Text("SÍ AYUDA", fontWeight = FontWeight.Black)
                            }
                        }
                        
                        Button(
                            onClick = {
                                if (!currentAction.second) score += 10
                                currentIndex++
                                if (currentIndex == actions.size) showResults = true
                            },
                            modifier = Modifier.weight(1f).height(100.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF44336)),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Close, null, modifier = Modifier.size(40.dp))
                                Text("NO AYUDA", fontWeight = FontWeight.Black)
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploradorCientificoUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    QuizJuegoUI(viewModel = viewModel, curso = "Ciencia y Ambiente", onBack = onBack)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RompecabezasEcoUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    var pieces by remember { mutableStateOf(listOf("Bosques", "Océanos", "Animales", "Plantas").shuffled()) }
    val correctOrder = listOf("Bosques", "Océanos", "Animales", "Plantas")
    var showResults by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("ROMPECABEZAS ECO", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF2E7D32), titleContentColor = White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFE8F5E9)).padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            if (showResults) {
                PantallaResultadosCiencia(100, 100, viewModel, "Rompecabezas Eco", onBack)
            } else {
                Text("Ordena las palabras para completar el ecosistema", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkGreen, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(30.dp))
                
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(pieces) { piece ->
                        Card(modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Text(piece, fontWeight = FontWeight.Black, fontSize = 18.sp)
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(30.dp))
                Button(onClick = { pieces = pieces.shuffled() }, colors = ButtonDefaults.buttonColors(containerColor = AccentYellow)) {
                    Text("MEZCLAR", color = DarkGreen, fontWeight = FontWeight.Black)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Button(onClick = { if(pieces == correctOrder) showResults = true else pieces = pieces.shuffled() }, modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(20.dp), colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) {
                    Text("COMPROBAR ORDEN", fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AventuraReciclajeUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    var collected by remember { mutableIntStateOf(0) }
    val goal = 10
    var timeLeft by remember { mutableIntStateOf(30) }
    var gameActive by remember { mutableStateOf(true) }

    LaunchedEffect(gameActive) {
        while (timeLeft > 0 && gameActive) {
            delay(1000)
            timeLeft--
        }
        if (timeLeft == 0) gameActive = false
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("AVENTURA RECICLAJE", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFFFF9800), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFFFF3E0))) {
            if (!gameActive) {
                PantallaResultadosCiencia(collected * 10, goal * 10, viewModel, "Aventura Reciclaje", onBack)
            } else {
                Column(modifier = Modifier.fillMaxSize().padding(20.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Recolectado: $collected / $goal", fontWeight = FontWeight.Black, fontSize = 18.sp, color = Color(0xFFE65100))
                        Text("Tiempo: $timeLeft s", fontWeight = FontWeight.Black, fontSize = 18.sp, color = if(timeLeft < 5) Color.Red else Color.Black)
                    }
                    
                    Spacer(modifier = Modifier.height(50.dp))
                    
                    Box(modifier = Modifier.size(200.dp).background(Color.White, CircleShape).border(4.dp, AccentYellow, CircleShape).clickable {
                        collected++
                        if(collected >= goal) gameActive = false
                    }, contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Recycling, null, tint = MainGreen, modifier = Modifier.size(100.dp))
                    }
                    
                    Spacer(modifier = Modifier.height(30.dp))
                    Text("¡Toca el icono para recolectar residuos!", textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, color = GrayText)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimalesCasaUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val retos = remember { GameLogic.getAnimalHabitatReto() }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var showResults by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("ANIMALES EN SU CASA", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFFFBC02D), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFFFF9C4))) {
            if (showResults) {
                PantallaResultadosCiencia(score, retos.size * 10, viewModel, "Animales Casa", onBack)
            } else if (currentIndex < retos.size) {
                val reto = retos[currentIndex]
                Column(modifier = Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(reto.consigna, fontSize = 22.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(reto.imagenBase, fontSize = 80.sp)
                    Spacer(modifier = Modifier.height(40.dp))
                    reto.opciones.forEachIndexed { index, opt ->
                        Button(
                            onClick = {
                                if (index == reto.respuestaCorrecta) score += 10
                                currentIndex++
                                if (currentIndex == retos.size) showResults = true
                            },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).height(60.dp),
                            shape = RoundedCornerShape(15.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = White, contentColor = Color.Black)
                        ) {
                            Text(opt, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComidaSanaUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val retos = remember { GameLogic.getComidaSanaReto() }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var win by remember { mutableStateOf(false) }

    val bgGradient = Brush.verticalGradient(listOf(Color(0xFFFCE4EC), Color(0xFFF8BBD0)))

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("COMIDA SANA", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFFE91E63), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(bgGradient)) {
            if (currentIndex < retos.size) {
                val reto = retos[currentIndex]
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = White),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                reto.consigna,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Black,
                                textAlign = TextAlign.Center,
                                color = Color(0xFF880E4F)
                            )
                        }
                    }
                    
                    Box(
                        modifier = Modifier
                            .size(150.dp)
                            .background(White, CircleShape)
                            .border(4.dp, Color(0xFFE91E63), CircleShape)
                            .shadow(10.dp, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(reto.imagenBase, fontSize = 80.sp)
                    }
                    
                    Spacer(modifier = Modifier.height(60.dp))
                    
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        reto.opciones.forEachIndexed { index, opt ->
                            Card(
                                onClick = {
                                    if (index == reto.respuestaCorrecta) score += 10
                                    if (currentIndex < retos.size - 1) {
                                        currentIndex++
                                    } else {
                                        win = true
                                    }
                                },
                                modifier = Modifier.size(120.dp).shadow(8.dp, RoundedCornerShape(25.dp)),
                                shape = RoundedCornerShape(25.dp),
                                colors = CardDefaults.cardColors(containerColor = White),
                                border = BorderStroke(2.dp, Color(0xFFF8BBD0))
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                    Text(opt, fontSize = 60.sp)
                                }
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(40.dp))
                    LinearProgressIndicator(
                        progress = { (currentIndex + 1).toFloat() / retos.size },
                        modifier = Modifier.fillMaxWidth().height(12.dp).clip(CircleShape),
                        color = Color(0xFFE91E63),
                        trackColor = White.copy(alpha = 0.5f)
                    )
                }
            }
        }
    }

    if (win) {
        val finalScore = score
        val stars = if (finalScore >= retos.size * 8) 3 else if (finalScore >= retos.size * 5) 2 else 1
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(
                Puntaje(
                    estudianteUid = viewModel.currentUid,
                    juegoTipo = "Comida Sana",
                    puntaje = finalScore,
                    estrellas = stars,
                    curso = "Ciencia y Ambiente",
                    nivelJugado = viewModel.nivelActual
                ),
                "DOCENTE_ID",
                viewModel.nombreCompleto,
                "Experto en Nutrición"
            ) { _, _ -> }
        }
        VentanaVictoria(
            titulo = "¡MUY SALUDABLE!",
            puntaje = finalScore,
            estrellas = stars,
            mensaje = "Has aprendido mucho sobre comida sana.",
            onReintentar = {
                currentIndex = 0
                score = 0
                win = false
            },
            onSalir = onBack
        )
    }
}

@Composable
fun PantallaResultadosCiencia(score: Int, total: Int, viewModel: AuthViewModel, juego: String, onBack: () -> Unit) {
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
                curso = "Ciencia y Ambiente"
            ),
            docenteId = "DOCENTE_ID",
            estudianteNombre = viewModel.nombreCompleto,
            actividadTitulo = "Juego de Ciencia: $juego"
        ) { _, _ -> }
    }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("¡BUEN TRABAJO!", fontSize = 32.sp, fontWeight = FontWeight.Black, color = DarkGreen)
        Spacer(modifier = Modifier.height(20.dp))
        Icon(Icons.Default.EmojiEvents, null, modifier = Modifier.size(120.dp), tint = AccentYellow)
        Spacer(modifier = Modifier.height(20.dp))
        Row { repeat(3) { i -> Icon(Icons.Default.Star, null, modifier = Modifier.size(60.dp), tint = if (i < stars) AccentYellow else Color.LightGray) } }
        Spacer(modifier = Modifier.height(30.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = White)) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("PUNTAJE OBTENIDO", fontSize = 16.sp, color = GrayText, fontWeight = FontWeight.Bold)
                Text("$score / $total", fontSize = 48.sp, fontWeight = FontWeight.Black, color = MainGreen)
            }
        }
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(20.dp), colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) {
            Text("VOLVER AL MENÚ", fontWeight = FontWeight.Black, fontSize = 20.sp)
        }
    }
}
