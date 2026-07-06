package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion

import android.media.AudioManager
import android.media.ToneGenerator
import android.speech.tts.TextToSpeech
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnscrambleGameUI(
    viewModel: AuthViewModel,
    curso: String,
    sentences: List<String> = emptyList(),
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    val tts = remember { mutableStateOf<TextToSpeech?>(null) }
    
    LaunchedEffect(Unit) {
        tts.value = TextToSpeech(context) { status ->
            if (status != TextToSpeech.ERROR) {
                tts.value?.language = if (curso == "Inglés") Locale.US else Locale("es", "ES")
            }
        }
    }

    val gameSentences = remember {
        if (sentences.isNotEmpty()) sentences
        else when(curso) {
            "Inglés" -> listOf(
                "THE CAT IS ON THE TABLE",
                "I LIKE TO PLAY SOCCER",
                "LEARNING ENGLISH IS VERY FUN",
                "MY SCHOOL IS VERY BIG",
                "I EAT AN APPLE EVERY DAY",
                "THE SUN SHINES BRIGHTLY",
                "WE LOVE OUR TEACHERS",
                "AN APPLE A DAY KEEPS THE DOCTOR AWAY"
            )
            "Comunicación" -> listOf(
                "LA LECTURA ES MUY IMPORTANTE",
                "EL RESPETO ES UN VALOR",
                "LAS PLANTAS NECESITAN AGUA",
                "MI FAMILIA ME AMA MUCHO",
                "EL PERÚ ES UN GRAN PAÍS"
            )
            else -> listOf("ORDENA ESTA FRASE AHORA")
        }.shuffled()
    }
    
    var currentSentenceIndex by remember { mutableIntStateOf(0) }
    var shuffledWords by remember { mutableStateOf(emptyList<String>()) }
    var userWords by remember { mutableStateOf(mutableStateListOf<String>()) }
    var win by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }

    fun initSentence() {
        if (currentSentenceIndex < gameSentences.size) {
            val original = gameSentences[currentSentenceIndex]
            shuffledWords = original.split(" ").shuffled()
            userWords.clear()
            win = false
        }
    }

    LaunchedEffect(currentSentenceIndex) { initSentence() }

    val courseColor = when (curso) {
        "Comunicación" -> Color(0xFF1565C0)
        "Inglés" -> Color(0xFFC62828)
        else -> MainGreen
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if(curso == "Inglés") "UNSCRAMBLE WORDS" else "ORDENA EL RETO: $curso", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = courseColor, titleContentColor = White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFF0F4F8)), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(30.dp))
            
            Text(if(curso == "Inglés") "BUILD THE CORRECT SENTENCE:" else "CONSTRUYE LA FRASE CORRECTA:", fontWeight = FontWeight.Bold, color = Color.Gray)
            
            Spacer(modifier = Modifier.height(20.dp))
            
            // Área de construcción
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).height(150.dp).border(2.dp, courseColor.copy(0.3f), RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = White)
            ) {
                FlowRow(modifier = Modifier.padding(16.dp).fillMaxSize(), horizontalArrangement = Arrangement.Center) {
                    userWords.forEach { word ->
                        WordChip(word, courseColor) {
                            userWords.remove(word)
                            toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50)
                        }
                    }
                }
            }
            
            if (curso == "Inglés") {
                IconButton(onClick = { tts.value?.speak(gameSentences[currentSentenceIndex], TextToSpeech.QUEUE_FLUSH, null, null) }) {
                    Icon(Icons.Default.VolumeUp, "Listen", tint = courseColor)
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            
            // Palabras disponibles
            Text(if(curso == "Inglés") "AVAILABLE WORDS:" else "PALABRAS DISPONIBLES:", fontSize = 12.sp, fontWeight = FontWeight.Black, color = courseColor)
            Spacer(modifier = Modifier.height(10.dp))
            
            FlowRow(modifier = Modifier.padding(horizontal = 20.dp), horizontalArrangement = Arrangement.Center) {
                shuffledWords.forEach { word ->
                    val isUsed = userWords.contains(word)
                    if (!isUsed) {
                        WordChip(word, courseColor) {
                            userWords.add(word)
                            toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50)
                            
                            if (userWords.size == shuffledWords.size) {
                                if (userWords.joinToString(" ") == gameSentences[currentSentenceIndex]) {
                                    score += 50
                                    if (currentSentenceIndex < gameSentences.size - 1) {
                                        currentSentenceIndex++
                                    } else {
                                        win = true
                                    }
                                } else {
                                    toneGenerator.startTone(ToneGenerator.TONE_SUP_ERROR, 200)
                                }
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(onClick = { userWords.clear() }, colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)) {
                Icon(Icons.Default.Refresh, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(if(curso == "Inglés") "RESTART SENTENCE" else "REINICIAR FRASE")
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }

    if (win) {
        val finalScore = score
        LaunchedEffect(Unit) {
            ManejadorRT().registrarPuntaje(Puntaje(estudianteUid = viewModel.currentUid, juegoTipo = "Ordena Frase", puntaje = finalScore, estrellas = 3, curso = curso), "DOCENTE_ID", viewModel.nombreCompleto, "Maestro de las Oraciones") {_,_->}
        }
        VentanaVictoria(
            titulo = if(curso == "Inglés") "PERFECT SENTENCE!" else "¡FRASE PERFECTA!",
            puntaje = finalScore,
            estrellas = 3,
            mensaje = if(curso == "Inglés") "You have ordered all sentences correctly." else "Has ordenado todas las frases de $curso correctamente.",
            onReintentar = { currentSentenceIndex = 0; initSentence() },
            onSalir = onBack
        )
    }
}

@Composable
fun WordChip(word: String, color: Color, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.padding(4.dp).clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        color = color.copy(0.1f),
        border = BorderStroke(1.dp, color)
    ) {
        Text(word, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), fontWeight = FontWeight.Black, color = color)
    }
}
