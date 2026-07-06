package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaTercero.religion

import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay

data class RelCell(val r: Int, val c: Int, val char: Char, val num: Int? = null)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrucigramaReligionUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    
    fun playClickSound() { toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50) }
    fun playSuccessSound() { toneGenerator.startTone(ToneGenerator.TONE_CDMA_CONFIRM, 150) }
    fun playErrorSound() { toneGenerator.startTone(ToneGenerator.TONE_SUP_ERROR, 200) }

    DisposableEffect(Unit) {
        onDispose { toneGenerator.release() }
    }

    val totalSeconds = when {
        viewModel.grado.contains("1") || viewModel.grado.contains("2") || viewModel.grado.contains("Inicial") -> 2 * 60
        viewModel.grado.contains("3") || viewModel.grado.contains("4") -> 3 * 60
        else -> 4 * 60
    }

    var timeLeft by remember { mutableIntStateOf(totalSeconds) }
    var isGameOver by remember { mutableStateOf(false) }
    var isVictory by remember { mutableStateOf(false) }

    val verticalWord = "PENTECOSTES"
    
    // ... rest of data
    val finalWords = listOf(
        "PUERTAS" to 0, "SEMANA" to 1, "MANOS" to 2, "COSTADO" to 3,
        "ALEGRIA" to 2, "PECADOS" to 2, "SOPLO" to 1, "JESUS" to 4,
        "MOSTRO" to 3, "PADRE" to 3, "DISCIPULOS" to 2
    )

    val cells = remember {
        val list = mutableListOf<RelCell>()
        finalWords.forEachIndexed { rowIndex, (word, keyIndex) ->
            word.forEachIndexed { charIndex, char ->
                val colOffset = charIndex - keyIndex
                list.add(RelCell(rowIndex, 5 + colOffset, char))
            }
        }
        list.add(RelCell(6, 6, 'O', 1)) // O in SOPLO
        list.add(RelCell(4, 7, 'G', 2)) // G in ALEGRIA
        list.add(RelCell(9, 8, 'E', 3)) // E in PADRE
        list.add(RelCell(7, 5, 'S', 4)) // S in JESUS (key col)
        list.add(RelCell(3, 8, 'D', 5)) // D in COSTADO
        list.add(RelCell(1, 6, 'E', 6)) // E in SEMANA
        list.add(RelCell(8, 7, 'R', 7)) // R in MOSTRO
        list.add(RelCell(10, 11, 'S', 8)) // S in DISCIPULOS
        list
    }

    var userInputs by remember { mutableStateOf(mutableMapOf<Pair<Int, Int>, String>()) }
    var bottomInputs by remember { mutableStateOf(mutableMapOf<Int, String>()) }
    var selectedCell by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    LaunchedEffect(isGameOver, isVictory) {
        if (!isGameOver && !isVictory) {
            while (timeLeft > 0) {
                delay(1000)
                timeLeft--
            }
            if (timeLeft == 0) isGameOver = true
        }
    }

    val passage = """
        "Al atardecer de ese mismo día, el primero de la SEMANA, estando cerradas las PUERTAS del lugar donde se encontraban los discípulos, por temor a los judíos, llegó Jesús y poniéndose en medio de ellos, les dijo: '¡La PAZ esté con ustedes!' Mientras decía esto, les MOSTRÓ sus MANOS y su COSTADO. Los discípulos se llenaron de ALEGRÍA cuando vieron al Señor. JESÚS les dijo de nuevo: '¡La paz esté con ustedes! Como el PADRE me envió a mí, yo también los envío a ustedes'. Al decir esto, SOPLÓ sobre ellos y añadió: 'Reciban el Espíritu Santo. Los PECADOS serán perdonados a los que ustedes se los perdonen, y serán retenidos a los que se los retengan".
        
        San Juan 20, 19-23
    """.trimIndent()

    val mainBgColor = Color(0xFF1A237E)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("CRUCIGRAMA SAGRADO", fontWeight = FontWeight.Black, color = White) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = mainBgColor)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).background(mainBgColor).verticalScroll(rememberScrollState()).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Timer Card
            Card(
                shape = RoundedCornerShape(24.dp), 
                colors = CardDefaults.cardColors(containerColor = White), 
                modifier = Modifier.padding(bottom = 16.dp).fillMaxWidth().shadow(8.dp, RoundedCornerShape(24.dp))
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                    Icon(Icons.Default.Timer, null, tint = if(timeLeft < 30) Color.Red else mainBgColor, modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "TIEMPO: ${timeLeft / 60}:${(timeLeft % 60).toString().padStart(2, '0')}", 
                        color = if(timeLeft < 30) Color.Red else mainBgColor, 
                        fontSize = 22.sp, 
                        fontWeight = FontWeight.Black
                    )
                }
            }

            Card(modifier = Modifier.fillMaxWidth().padding(8.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("LA VENIDA DEL ESPÍRITU SANTO", fontWeight = FontWeight.Black, color = Color(0xFF5D4037))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(passage, fontSize = 12.sp, fontStyle = FontStyle.Italic, textAlign = TextAlign.Justify)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Crossword Grid
            Box(modifier = Modifier.fillMaxWidth().padding(8.dp).shadow(10.dp, RoundedCornerShape(8.dp)).background(Color.Black).border(2.dp, AccentYellow), contentAlignment = Alignment.Center) {
                Column(modifier = Modifier.padding(4.dp)) {
                    for (r in 0 until 11) {
                        Row {
                            for (c in 0 until 13) {
                                val cell = cells.find { it.r == r && it.c == c }
                                if (cell != null) {
                                    val isKey = c == 5
                                    Box(
                                        modifier = Modifier
                                            .size(27.dp)
                                            .border(0.5.dp, Color.LightGray)
                                            .background(if (isKey) AccentYellow.copy(alpha = 0.5f) else White)
                                            .clickable { 
                                                playClickSound()
                                                selectedCell = r to c
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (cell.num != null) {
                                            Text(cell.num.toString(), fontSize = 8.sp, modifier = Modifier.align(Alignment.TopStart).padding(2.dp), fontWeight = FontWeight.Bold)
                                        }
                                        BasicTextField(
                                            value = userInputs[r to c] ?: "",
                                            onValueChange = { if (it.length <= 1) {
                                                val new = userInputs.toMutableMap()
                                                new[r to c] = it.uppercase()
                                                userInputs = new
                                            }},
                                            modifier = Modifier.fillMaxSize().wrapContentHeight(),
                                            textStyle = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center),
                                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters),
                                            enabled = !isGameOver && !isVictory
                                        )
                                    }
                                } else {
                                    Spacer(modifier = Modifier.size(27.dp))
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Descubre la palabra oculta trasladando las letras numeradas:", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = White)
            Spacer(modifier = Modifier.height(8.dp))

            // Bottom Grid Challenge (CINCUENTA)
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                val solution = "CINCUENTA"
                for (i in 1..9) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier.size(32.dp).border(2.dp, AccentYellow).background(White),
                            contentAlignment = Alignment.Center
                        ) {
                            BasicTextField(
                                value = bottomInputs[i] ?: "",
                                onValueChange = { if (it.length <= 1) {
                                    val new = bottomInputs.toMutableMap()
                                    new[i] = it.uppercase()
                                    bottomInputs = new
                                }},
                                modifier = Modifier.fillMaxSize().wrapContentHeight(),
                                textStyle = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center),
                                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters),
                                enabled = !isGameOver && !isVictory
                            )
                        }
                        Text(i.toString(), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = White)
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
            Button(
                onClick = {
                    val isCrosswordCorrect = cells.all { userInputs[it.r to it.c]?.firstOrNull() == it.char }
                    val isBottomCorrect = bottomInputs.values.joinToString("") == "CINCUENTA"
                    if (isCrosswordCorrect && isBottomCorrect) {
                        isVictory = true
                        playSuccessSound()
                    } else {
                        playErrorSound()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AccentYellow),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text("COMPROBAR RESPUESTAS", fontWeight = FontWeight.Black, color = Color.Black)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            TextButton(onClick = onBack) {
                Text("SALIR AL MENÚ", color = White.copy(alpha = 0.7f), fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }

    if (isVictory) {
        val stars = when { timeLeft > totalSeconds * 0.5 -> 3; timeLeft > totalSeconds * 0.2 -> 2; else -> 1 }
        GameResultDialog(
            isVictory = true,
            score = 100,
            estrellas = stars,
            message = "¡FE FELICITO! Has completado el crucigrama sagrado.",
            onRetry = {
                timeLeft = totalSeconds
                userInputs = mutableMapOf()
                bottomInputs = mutableMapOf()
                isVictory = false
            },
            onExit = onBack,
            viewModel = viewModel,
            juego = "Crucigrama Religión"
        )
    }

    if (isGameOver && !isVictory) {
        GameResultDialog(
            isVictory = false,
            score = 0,
            estrellas = 0,
            message = "¡TIEMPO AGOTADO! La paciencia es una virtud, inténtalo de nuevo.",
            onRetry = {
                timeLeft = totalSeconds
                userInputs = mutableMapOf()
                bottomInputs = mutableMapOf()
                isGameOver = false
            },
            onExit = onBack,
            viewModel = viewModel,
            juego = "Crucigrama Religión"
        )
    }
}

@Composable
fun GameResultDialog(
    isVictory: Boolean,
    score: Int,
    estrellas: Int,
    message: String,
    onRetry: () -> Unit,
    onExit: () -> Unit,
    viewModel: AuthViewModel,
    juego: String
) {
    val manejador = remember { ManejadorRT() }

    if (isVictory) {
        LaunchedEffect(Unit) {
            manejador.registrarPuntaje(
                Puntaje(
                    estudianteUid = viewModel.currentUid,
                    juegoTipo = juego,
                    puntaje = score,
                    estrellas = estrellas,
                    nivelJugado = viewModel.nivelActual
                ),
                docenteId = "DOCENTE_ID",
                estudianteNombre = viewModel.nombreCompleto,
                actividadTitulo = "¡Experto en $juego!"
            ) { _, _ -> }
        }
    }

    Dialog(onDismissRequest = {}) {
        Card(
            shape = RoundedCornerShape(35.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            modifier = Modifier.fillMaxWidth().padding(16.dp).border(6.dp, if(isVictory) AccentYellow else Color.Red, RoundedCornerShape(35.dp))
        ) {
            Column(
                modifier = Modifier.padding(30.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if(isVictory) "¡LO LOGRASTE!" else "¡DERROTA!",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    color = if(isVictory) Color(0xFF1A237E) else Color.Red,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                Icon(
                    imageVector = if(isVictory) Icons.Default.EmojiEvents else Icons.Default.SentimentVeryDissatisfied,
                    contentDescription = null,
                    tint = if(isVictory) AccentYellow else Color.Red,
                    modifier = Modifier.size(100.dp)
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                Text(message, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, color = GrayText, fontSize = 16.sp)
                
                if (isVictory) {
                    Row(modifier = Modifier.padding(vertical = 16.dp)) {
                        repeat(3) { i ->
                            Icon(Icons.Default.Star, null, tint = if(i < estrellas) AccentYellow else Color.LightGray, modifier = Modifier.size(45.dp))
                        }
                    }
                } else {
                    Spacer(modifier = Modifier.height(20.dp))
                }
                
                Button(
                    onClick = onRetry, 
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = if(isVictory) Color(0xFF1A237E) else Color.DarkGray)
                ) {
                    Text("JUGAR OTRA VEZ", fontWeight = FontWeight.Black, fontSize = 16.sp)
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                TextButton(onClick = onExit) {
                    Text("SALIR AL MENÚ", color = Color.Gray, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
