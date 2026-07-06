package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion

import android.media.AudioManager
import android.media.ToneGenerator
import android.speech.tts.TextToSpeech
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.QuestionMark
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Utils.GameLogic
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay
import java.util.*

data class MemoryCard(
    val id: Int,
    val content: String,
    val pairId: Int,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemoriaJuegoUI(viewModel: AuthViewModel, curso: String, nivel: String = "Básico", onBack: () -> Unit) {
    val context = LocalContext.current
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    val tts = remember { mutableStateOf<TextToSpeech?>(null) }
    
    val isEnglish = curso.contains("Inglés", true) || curso.contains("English", true)

    LaunchedEffect(Unit) {
        tts.value = TextToSpeech(context) { status ->
            if (status != TextToSpeech.ERROR) {
                tts.value?.language = if (isEnglish) Locale.US else Locale("es", "ES")
            }
        }
    }

    fun playClickSound() { toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50) }
    fun playMatchSound() { toneGenerator.startTone(ToneGenerator.TONE_CDMA_CONFIRM, 150) }
    fun playMismatchSound() { toneGenerator.startTone(ToneGenerator.TONE_SUP_CONGESTION, 150) }

    DisposableEffect(Unit) { 
        onDispose { 
            toneGenerator.release()
            tts.value?.shutdown()
        } 
    }

    val isPrimary = !viewModel.nivel.contains("Inicial")
    val pairCount = if (isPrimary) {
        when(nivel) {
            "Básico" -> 6
            "Intermedio" -> 10
            "Avanzado" -> 15
            else -> 8
        }
    } else {
        when(nivel) {
            "Básico" -> 4
            "Intermedio" -> 6
            "Avanzado" -> 8
            else -> 4
        }
    }
    
    var cards by remember { mutableStateOf<List<MemoryCard>>(emptyList()) }
    var flippedIndices by remember { mutableStateOf<List<Int>>(emptyList()) }
    var matchesFound by remember { mutableIntStateOf(0) }
    var attempts by remember { mutableIntStateOf(0) }
    var win by remember { mutableStateOf(false) }

    val courseColor = when {
        curso.contains("Matemática") -> Color(0xFF2E7D32)
        curso.contains("Comunicación") -> Color(0xFF1565C0)
        curso.contains("Ciencia") -> Color(0xFF00796B)
        curso.contains("Religión") -> Color(0xFF795548)
        curso.contains("Arte") -> Color(0xFF9C27B0)
        isEnglish -> Color(0xFFC62828)
        else -> Color(0xFFC62828)
    }

    fun resetGame() {
        if ((viewModel.grado.contains("Tres Años") || viewModel.grado.contains("3 Años")) && curso == "Matemática") {
            val partida = GameLogic.generarPartidaMemoria(curso, nivel)
            val tempCards = mutableListOf<MemoryCard>()
            partida.parejas.forEach { pareja ->
                tempCards.add(MemoryCard(pareja.id * 2, pareja.a, pareja.id))
                tempCards.add(MemoryCard(pareja.id * 2 + 1, pareja.b, pareja.id))
            }
            cards = tempCards.shuffled()
        } else {
            cards = generateMemoryContent(pairCount, viewModel.grado, curso)
        }
        flippedIndices = emptyList()
        matchesFound = 0
        attempts = 0
        win = false
    }

    LaunchedEffect(Unit) { resetGame() }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if(isEnglish) "PICTURE MATCH" else "PAREJAS: $curso", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                actions = { IconButton(onClick = { resetGame() }) { Icon(Icons.Default.Refresh, null, tint = AccentYellow) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = courseColor, titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Brush.verticalGradient(listOf(courseColor.copy(0.8f), courseColor)))) {
            Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(modifier = Modifier.height(16.dp))
                Card(modifier = Modifier.padding(horizontal = 20.dp).fillMaxWidth().shadow(10.dp, RoundedCornerShape(20.dp)), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceAround, verticalAlignment = Alignment.CenterVertically) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(if(isEnglish) "PAIRS" else "PAREJAS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                            Text("$matchesFound / $pairCount", fontSize = 24.sp, fontWeight = FontWeight.Black, color = courseColor)
                        }
                        Box(modifier = Modifier.width(1.dp).height(40.dp).background(Color.LightGray))
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(if(isEnglish) "ATTEMPTS" else "INTENTOS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                            Text("$attempts", fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color.Black)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                LazyVerticalGrid(
                    columns = GridCells.Fixed(if (pairCount > 6) 4 else 3),
                    modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    itemsIndexed(cards) { index, card ->
                        MemoryCardItem(card = card, color = courseColor) {
                            if (flippedIndices.size < 2 && !card.isFlipped && !card.isMatched) {
                                playClickSound()
                                val newCards = cards.toMutableList()
                                newCards[index] = card.copy(isFlipped = true)
                                cards = newCards
                                flippedIndices = flippedIndices + index
                                
                                if (isEnglish && card.content.any { it.isLetter() }) {
                                    tts.value?.speak(card.content, TextToSpeech.QUEUE_FLUSH, null, null)
                                }

                                if (flippedIndices.size == 2) {
                                    attempts++
                                    if (cards[flippedIndices[0]].pairId == cards[flippedIndices[1]].pairId) {
                                        playMatchSound()
                                        matchesFound++
                                        val matchedCards = cards.toMutableList()
                                        matchedCards[flippedIndices[0]] = matchedCards[flippedIndices[0]].copy(isMatched = true)
                                        matchedCards[flippedIndices[1]] = matchedCards[flippedIndices[1]].copy(isMatched = true)
                                        cards = matchedCards
                                        flippedIndices = emptyList()
                                        if (matchesFound == pairCount) win = true
                                    } else {
                                        playMismatchSound()
                                    }
                                }
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = Color.Red), modifier = Modifier.padding(bottom = 30.dp).fillMaxWidth(0.6f).height(55.dp), shape = RoundedCornerShape(20.dp)) {
                    Icon(Icons.AutoMirrored.Filled.Logout, null); Spacer(modifier = Modifier.width(8.dp)); Text(if(isEnglish) "EXIT" else "SALIR")
                }
            }
        }
    }

    LaunchedEffect(flippedIndices) {
        if (flippedIndices.size == 2) {
            val i1 = flippedIndices[0]; val i2 = flippedIndices[1]
            if (cards[i1].pairId != cards[i2].pairId) {
                delay(1000)
                val resetCards = cards.toMutableList()
                resetCards[i1] = resetCards[i1].copy(isFlipped = false)
                resetCards[i2] = resetCards[i2].copy(isFlipped = false)
                cards = resetCards
                flippedIndices = emptyList()
            }
        }
    }

    if (win) {
        val pts = 100 + (pairCount * 10) - (attempts * 2)
        val stars = if (attempts <= pairCount + 2) 3 else if (attempts <= pairCount + 6) 2 else 1
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(
                Puntaje(
                    estudianteUid = viewModel.currentUid, 
                    juegoTipo = "Parejas $curso", 
                    puntaje = pts, 
                    estrellas = stars, 
                    nivelJugado = "$nivel",
                    curso = curso
                ), 
                "DOCENTE_ID", 
                viewModel.nombreCompleto, 
                "Memoria en $curso ($nivel)"
            ) {_,_->}
        }
        VentanaVictoria(
            titulo = if(isEnglish) "INCREDIBLE MEMORY!" else "¡MEMORIA INCREÍBLE!", 
            puntaje = pts, 
            estrellas = stars, 
            mensaje = if(isEnglish) "You found all pairs in $curso." else "Has encontrado todas las parejas de $curso.", 
            onReintentar = { resetGame() }, 
            onSalir = onBack
        )
    }
}

@Composable
fun MemoryCardItem(card: MemoryCard, color: Color, onClick: () -> Unit) {
    val rotation by animateFloatAsState(targetValue = if (card.isFlipped || card.isMatched) 180f else 0f, animationSpec = tween(500), label = "")
    Box(modifier = Modifier.aspectRatio(1f).graphicsLayer { rotationY = rotation; cameraDistance = 12f * density }.shadow(4.dp, RoundedCornerShape(12.dp)).clip(RoundedCornerShape(12.dp)).clickable { onClick() }.background(if (rotation <= 90f) color else White).border(2.dp, if (rotation <= 90f) White.copy(0.5f) else color, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
        if (rotation <= 90f) { Icon(Icons.Default.QuestionMark, null, tint = White, modifier = Modifier.size(30.dp)) }
        else { Text(text = card.content, fontSize = 24.sp, fontWeight = FontWeight.Black, color = if(card.isMatched) MainGreen else color, modifier = Modifier.graphicsLayer { rotationY = 180f }) }
    }
}

fun generateMemoryContent(pairs: Int, grado: String, curso: String): List<MemoryCard> {
    val base = when {
        curso.contains("Matemática") -> listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "+", "-", "x", "÷", "=", "√", "^", "π")
        curso.contains("Ciencia") -> listOf("🌿", "🦁", "🌎", "☀️", "💧", "♻️", "🍎", "🦴", "🫁", "🐋", "🦠", "🧬")
        curso.contains("Religión") -> listOf("✝️", "📖", "⛪", "🙏", "🕊️", "🍞", "🍷", "🚢", "⭐", "👼")
        curso.contains("Comunicación") -> listOf("A", "E", "I", "O", "U", "B", "C", "D", "F", "G", "H", "J")
        curso.contains("Arte") -> listOf("🎨", "🖌️", "🎼", "🎸", "🎹", "🎺", "🖍️", "🗿", "🖼️", "🎭")
        curso.contains("Inglés") -> listOf("DOG", "CAT", "SUN", "APPLE", "CAR", "HOUSE", "SCHOOL", "BOOK", "PEN", "FISH")
        else -> listOf("⭐", "🌟", "✨", "🔥", "🌈", "🎈", "⚽", "🎮", "🚗", "🚲")
    }
    val selected = base.shuffled().take(pairs)
    val cards = mutableListOf<MemoryCard>()
    selected.forEachIndexed { i, s ->
        cards.add(MemoryCard(i * 2, s, i))
        cards.add(MemoryCard(i * 2 + 1, s, i))
    }
    return cards.shuffled()
}
