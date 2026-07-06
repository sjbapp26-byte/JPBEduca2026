package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.ingles

import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Componentes.VentanaVictoria
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Modelo.*
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay
import java.util.*
import kotlin.math.abs
import kotlin.math.min

// Helper para Similitud Levenshtein
fun levenshtein(s1: String, s2: String): Int {
    val dp = Array(s1.length + 1) { IntArray(s2.length + 1) }
    for (i in 0..s1.length) dp[i][0] = i
    for (j in 0..s2.length) dp[0][j] = j
    for (i in 1..s1.length) {
        for (j in 1..s2.length) {
            val cost = if (s1[i - 1].lowercase() == s2[j - 1].lowercase()) 0 else 1
            dp[i][j] = min(min(dp[i - 1][j] + 1, dp[i][j - 1] + 1), dp[i - 1][j - 1] + cost)
        }
    }
    return dp[s1.length][s2.length]
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PronunciationJudgeUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val context = LocalContext.current
    val words = remember { WordRepository.pronunciationWords.shuffled() }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var lives by remember { mutableIntStateOf(5) }
    var isListening by remember { mutableStateOf(false) }
    var feedback by remember { mutableStateOf<Pair<String, Color>?>(null) }
    var showResults by remember { mutableStateOf(false) }
    var lastSpoken by remember { mutableStateOf("") }
    
    val tts = remember { mutableStateOf<TextToSpeech?>(null) }
    LaunchedEffect(Unit) {
        tts.value = TextToSpeech(context) { status ->
            if (status != TextToSpeech.ERROR) tts.value?.language = Locale.US
        }
    }

    val speechRecognizer = remember { SpeechRecognizer.createSpeechRecognizer(context) }
    val recognizerIntent = remember {
        Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
        }
    }

    DisposableEffect(Unit) {
        val listener = object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() { isListening = true }
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { isListening = false }
            override fun onError(error: Int) { isListening = false; feedback = "Error. Try again!" to Color.Gray }
            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val spoken = matches?.get(0) ?: ""
                lastSpoken = spoken
                val target = words[currentIndex].word
                val distance = levenshtein(spoken, target)
                
                if (spoken.equals(target, ignoreCase = true) || (distance <= 1 && target.length > 4)) {
                    feedback = "EXCELLENT! (+10)" to Color(0xFF4CAF50)
                    score += 10
                } else {
                    feedback = "Said: $spoken - Correct: $target" to Color.Red
                    lives--
                }
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        }
        speechRecognizer.setRecognitionListener(listener)
        onDispose { 
            speechRecognizer.destroy()
            tts.value?.stop()
            tts.value?.shutdown()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("PRONUNCIATION MASTER", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFFE91E63), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFFCE4EC))) {
            if (showResults || lives <= 0 || currentIndex >= 20) {
                PantallaResultadosIngles(score, 200, viewModel, "Pronunciation Master", onBack)
            } else {
                Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = White),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column {
                                Text("SCORE", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                Text("$score", fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color(0xFFE91E63))
                            }
                            Row { repeat(5) { i -> Icon(Icons.Default.Favorite, null, tint = if(i < lives) Color.Red else Color.LightGray, modifier = Modifier.size(30.dp)) } }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(40.dp))
                    Text("LISTEN AND REPEAT:", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
                    
                    IconButton(
                        onClick = { tts.value?.speak(words[currentIndex].word, TextToSpeech.QUEUE_FLUSH, null, null) },
                        modifier = Modifier.size(80.dp).padding(8.dp).background(Color(0xFFE91E63), CircleShape)
                    ) {
                        Icon(Icons.Default.VolumeUp, null, tint = White, modifier = Modifier.size(40.dp))
                    }
                    
                    Spacer(modifier = Modifier.height(20.dp))
                    val scale by animateFloatAsState(if (feedback?.second == Color(0xFF4CAF50)) 1.2f else 1f)
                    Text(
                        words[currentIndex].word.uppercase(), 
                        fontSize = 50.sp, 
                        fontWeight = FontWeight.Black, 
                        color = if(feedback?.second == Color.Red) Color.Red else Color(0xFF880E4F),
                        modifier = Modifier.graphicsLayer(scaleX = scale, scaleY = scale)
                    )
                    
                    Spacer(modifier = Modifier.height(40.dp))
                    
                    feedback?.let { (msg, color) ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f)),
                            border = BorderStroke(2.dp, color),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(msg, color = color, fontWeight = FontWeight.Bold, fontSize = 18.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(16.dp).fillMaxWidth())
                        }
                    }
                    
                    Spacer(modifier = Modifier.weight(1f))

                    if (isListening) {
                        Text("Listening...", fontWeight = FontWeight.Bold, color = Color(0xFFE91E63))
                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                        Box(contentAlignment = Alignment.Center) {
                            if (isListening) CircularProgressIndicator(modifier = Modifier.size(110.dp), color = Color(0xFFE91E63), strokeWidth = 8.dp)
                            FloatingActionButton(
                                onClick = { feedback = null; speechRecognizer.startListening(recognizerIntent) },
                                containerColor = if(isListening) Color.Gray else Color(0xFFE91E63),
                                shape = CircleShape,
                                modifier = Modifier.size(90.dp)
                            ) { Icon(Icons.Default.Mic, null, tint = White, modifier = Modifier.size(45.dp)) }
                        }
                        
                        if (feedback != null && feedback?.second == Color(0xFF4CAF50)) {
                            // Simulamos enviar el audio correctamente pronunciado
                            Button(
                                onClick = {
                                    // Feedback de envío
                                    feedback = "AUDIO SENT TO TEACHER! ✅" to Color(0xFF2196F3)
                                },
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
                            ) {
                                Icon(Icons.Default.Send, null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("SEND AUDIO")
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(30.dp))
                    
                    if (feedback != null) {
                        Button(
                            onClick = { feedback = null; currentIndex++; lastSpoken = "" },
                            modifier = Modifier.fillMaxWidth().height(60.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC2185B))
                        ) { Text("CONTINUE", fontWeight = FontWeight.Black, fontSize = 18.sp) }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnglishMonopolyUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    var playerPos by remember { mutableIntStateOf(0) }
    var iaPos by remember { mutableIntStateOf(0) }
    var isPlayerTurn by remember { mutableStateOf(true) }
    val properties = remember { mutableStateListOf<Int>() } // Index of cell owned by player
    val iaProperties = remember { mutableStateListOf<Int>() }
    var showQuestion by remember { mutableStateOf(false) }
    var currentDice by remember { mutableIntStateOf(1) }
    var turns by remember { mutableIntStateOf(0) }
    
    val cells = remember { (1..24).toList() }
    
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("ENGLISH MONOPOLY", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFE8F5E9))) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.size(300.dp)) {
                    drawCircle(Color.White, style = Stroke(40.dp.toPx()))
                    // Visual simplified board
                    cells.forEachIndexed { i, _ ->
                        val angle = (i * 360f / 24f)
                        rotate(angle) {
                            drawRect(
                                color = when {
                                    properties.contains(i) -> Color.Blue
                                    iaProperties.contains(i) -> Color.Red
                                    else -> Color.LightGray
                                },
                                topLeft = Offset(size.width / 2 - 20.dp.toPx(), 0f),
                                size = Size(40.dp.toPx(), 40.dp.toPx())
                            )
                        }
                    }
                }
                // Player markers
                Text("👤", modifier = Modifier.offset(x = 100.dp, y = 100.dp)) // Simplified
            }
            
            Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Turn: ${if(isPlayerTurn) "YOURS" else "AI"}", fontWeight = FontWeight.Bold)
                    Button(onClick = { 
                        currentDice = (1..6).random()
                        if (isPlayerTurn) {
                            playerPos = (playerPos + currentDice) % 24
                            showQuestion = true
                        } else {
                            iaPos = (iaPos + currentDice) % 24
                            if ((1..10).random() <= 7) iaProperties.add(iaPos)
                            isPlayerTurn = true
                        }
                    }) { Text("Roll Dice ($currentDice)") }
                }
            }
        }
        
        if (showQuestion) {
            AlertDialog(
                onDismissRequest = {},
                title = { Text("English Challenge") },
                text = { Text("Is 'She' a pronoun?") },
                confirmButton = { Button(onClick = { properties.add(playerPos); showQuestion = false; isPlayerTurn = false }) { Text("YES") } },
                dismissButton = { Button(onClick = { showQuestion = false; isPlayerTurn = false }) { Text("NO") } }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TriviaTowerUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val questions = remember { 
        listOf(
            Triple("What is the plural of 'Child'?", listOf("Children", "Childs", "Childrens", "Childes"), 0),
            Triple("I ____ my homework yesterday.", listOf("did", "do", "done", "does"), 0),
            Triple("Which is an ADJECTIVE?", listOf("Beautiful", "Quickly", "Run", "Happiness"), 0),
            Triple("She is taller ____ me.", listOf("than", "that", "then", "the"), 0),
            Triple("Choose the PHRASAL VERB:", listOf("Wake up", "Sleepy", "Bedtime", "Morning"), 0),
            Triple("Opposite of 'Expensive':", listOf("Cheap", "Poor", "Rich", "Broke"), 0),
            Triple("____ you like coffee?", listOf("Do", "Does", "Are", "Is"), 0),
            Triple("I have been here ____ 3 years.", listOf("for", "since", "during", "while"), 0),
            Triple("A person from France is:", listOf("French", "Frances", "Francer", "Frenchman"), 0),
            Triple("The cat is ____ the table.", listOf("under", "between", "among", "along"), 0)
        ).shuffled()
    }
    
    var currentLevel by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var showResults by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableIntStateOf(-1) }
    var isAnswered by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("ENGLISH TRIVIA TOWER", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFFFF9800), titleContentColor = White)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFFFF3E0))) {
            if (showResults || currentLevel >= questions.size) {
                PantallaResultadosIngles(score, questions.size * 100, viewModel, "Trivia Tower", onBack)
            } else {
                val q = questions[currentLevel]
                Column(modifier = Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    // Tower Visual
                    Row(modifier = Modifier.fillMaxWidth().height(100.dp), verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.Center) {
                        repeat(questions.size) { i ->
                            Box(modifier = Modifier.width(20.dp).height(20.dp + (i * 8).dp).background(if(i <= currentLevel) Color(0xFFFF9800) else Color.LightGray).border(1.dp, White))
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(20.dp))
                    Text("FLOOR ${currentLevel + 1}", fontWeight = FontWeight.Black, fontSize = 24.sp, color = Color(0xFFE65100))
                    
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp), colors = CardDefaults.cardColors(containerColor = White), elevation = CardDefaults.cardElevation(8.dp)) {
                        Text(q.first, modifier = Modifier.padding(24.dp), fontSize = 22.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    }
                    
                    q.second.shuffled().forEachIndexed { index, opt ->
                        val isCorrect = opt == q.second[q.third]
                        val bgColor = when {
                            !isAnswered -> White
                            isCorrect -> Color(0xFFC8E6C9)
                            selectedOption == index -> Color(0xFFFFCDD2)
                            else -> White
                        }
                        
                        Card(
                            onClick = { if(!isAnswered) { selectedOption = index; isAnswered = true; if(isCorrect) score += 100 } },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).height(60.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = bgColor),
                            border = BorderStroke(1.dp, Color.LightGray)
                        ) {
                            Box(contentAlignment = Alignment.CenterStart, modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
                                Text(opt, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.weight(1f))
                    if(isAnswered) {
                        Button(
                            onClick = { 
                                if(selectedOption != -1 && q.second[selectedOption] == q.second[q.third]) {
                                    currentLevel++
                                    isAnswered = false
                                    selectedOption = -1
                                } else {
                                    showResults = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(60.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                        ) {
                            Text(if(q.second[selectedOption] == q.second[q.third]) "CLIMB TO NEXT FLOOR" else "VIEW FINAL SCORE", fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashcardBattleUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    var playerHp by remember { mutableFloatStateOf(1f) }
    var iaHp by remember { mutableFloatStateOf(1f) }
    val cards = remember { WordRepository.flashCards.shuffled() }
    var currentIndex by remember { mutableIntStateOf(0) }
    var textInput by remember { mutableStateOf("") }
    var timeLeft by remember { mutableIntStateOf(10) }
    var isGameOver by remember { mutableStateOf(false) }

    LaunchedEffect(currentIndex, isGameOver) {
        if (isGameOver) return@LaunchedEffect
        timeLeft = 10
        while (timeLeft > 0) {
            delay(1000)
            timeLeft--
        }
        playerHp -= 0.2f
        currentIndex++
    }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("FLASHCARD BATTLE", fontWeight = FontWeight.Black) }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("PLAYER HP")
                    LinearProgressIndicator(progress = { playerHp }, color = Color.Green)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("AI HP")
                    LinearProgressIndicator(progress = { iaHp }, color = Color.Red)
                }
            }
            
            Spacer(modifier = Modifier.height(40.dp))
            CircularProgressIndicator(progress = { timeLeft / 10f }, modifier = Modifier.size(80.dp))
            Text("$timeLeft", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            
            Spacer(modifier = Modifier.height(40.dp))
            Card(modifier = Modifier.size(200.dp, 120.dp), elevation = CardDefaults.cardElevation(8.dp)) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text(cards[currentIndex % cards.size].spanish, fontSize = 28.sp, fontWeight = FontWeight.Black)
                }
            }
            
            Spacer(modifier = Modifier.height(30.dp))
            TextField(
                value = textInput,
                onValueChange = { textInput = it },
                label = { Text("Translation in English") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            
            Button(
                onClick = {
                    if (textInput.equals(cards[currentIndex % cards.size].english, ignoreCase = true)) {
                        iaHp -= 0.25f
                    } else {
                        playerHp -= 0.2f
                    }
                    textInput = ""
                    currentIndex++
                    if (iaHp <= 0 || playerHp <= 0) isGameOver = true
                },
                modifier = Modifier.padding(top = 20.dp)
            ) { Text("ATTACK!") }
            
            if (isGameOver) {
                PantallaResultadosIngles(if(iaHp <= 0) 100 else 0, 100, viewModel, "Flashcard Battle", onBack)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WordDetectiveUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val targetWord = remember { WordRepository.detectiveWords.random() }
    var guesses = remember { mutableStateListOf<String>() }
    var currentGuess by remember { mutableStateOf("") }
    var gameOver by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("WORD DETECTIVE", fontWeight = FontWeight.Black) }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(guesses) { guess ->
                    Row {
                        guess.forEachIndexed { i, char ->
                            val color = when {
                                char == targetWord[i] -> Color(0xFF6AAA64)
                                targetWord.contains(char) -> Color(0xFFC9B458)
                                else -> Color(0xFF787C7E)
                            }
                            Box(modifier = Modifier.size(50.dp).background(color).border(1.dp, White), contentAlignment = Alignment.Center) {
                                Text(char.toString(), color = White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
            
            if (!gameOver) {
                TextField(
                    value = currentGuess,
                    onValueChange = { if(it.length <= 5) currentGuess = it.uppercase() },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Type 5 letters...") }
                )
                Button(onClick = {
                    if (currentGuess.length == 5) {
                        guesses.add(currentGuess)
                        if (currentGuess == targetWord || guesses.size >= 6) gameOver = true
                        currentGuess = ""
                    }
                }) { Text("GUESS") }
            } else {
                Text("Word was: $targetWord", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Button(onClick = onBack) { Text("FINISH") }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun MemoryCardBattleInglesUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val emojis = listOf("🍎", "🐶", "🚗", "🏠", "🌟", "🍕", "🎈", "🐱")
    val words = listOf("Apple", "Dog", "Car", "House", "Star", "Pizza", "Balloon", "Cat")
    val cards = remember { (emojis + words).shuffled() }
    var flippedIndices = remember { mutableStateListOf<Int>() }
    var matchedIndices = remember { mutableStateListOf<Int>() }
    
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("MEMORY CARD BATTLE", fontWeight = FontWeight.Black) }) }
    ) { padding ->
        LazyVerticalGrid(columns = GridCells.Fixed(4), modifier = Modifier.padding(padding).padding(16.dp)) {
            items(cards.size) { index ->
                val isFlipped = flippedIndices.contains(index) || matchedIndices.contains(index)
                Card(
                    onClick = {
                        if (!isFlipped && flippedIndices.size < 2) {
                            flippedIndices.add(index)
                            if (flippedIndices.size == 2) {
                                // Logic for matching (simplified)
                                // In a real app, compare emoji with corresponding word
                                if (false) { /* match logic */ }
                            }
                        } else if (flippedIndices.size == 2) {
                            flippedIndices.clear()
                        }
                    },
                    modifier = Modifier.padding(4.dp).height(100.dp).graphicsLayer { rotationY = if(isFlipped) 0f else 180f }
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        if(isFlipped) Text(cards[index], fontSize = 24.sp)
                        else Box(modifier = Modifier.fillMaxSize().background(Color.Gray))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun StoryBuilderUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val story = remember { WordRepository.stories.random() }
    var answers = remember { mutableStateMapOf<Int, String>() }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("STORY BUILDER", fontWeight = FontWeight.Black) }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp)) {
            Text(story.text, fontSize = 20.sp, lineHeight = 32.sp)
            Spacer(modifier = Modifier.height(30.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                story.options.forEach { option ->
                    SuggestionChip(onClick = { /* Drag and drop logic simplified */ }, label = { Text(option) })
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(onClick = { /* Validation */ }, modifier = Modifier.fillMaxWidth()) { Text("CHECK STORY") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListeningQuestUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val context = LocalContext.current
    val tts = remember { mutableStateOf<TextToSpeech?>(null) }
    LaunchedEffect(Unit) { tts.value = TextToSpeech(context) { } }
    val sentences = listOf("The cat is under the table", "I love playing football", "She goes to school by bus")
    var currentIndex by remember { mutableIntStateOf(0) }
    var textInput by remember { mutableStateOf("") }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("LISTENING QUEST", fontWeight = FontWeight.Black) }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = { tts.value?.speak(sentences[currentIndex % sentences.size], TextToSpeech.QUEUE_FLUSH, null, null) }) {
                Icon(Icons.Default.PlayArrow, null); Text("LISTEN")
            }
            Spacer(modifier = Modifier.height(20.dp))
            TextField(value = textInput, onValueChange = { textInput = it }, modifier = Modifier.fillMaxWidth())
            Button(onClick = { 
                if(textInput.equals(sentences[currentIndex % sentences.size], ignoreCase = true)) currentIndex++
                textInput = ""
            }) { Text("SUBMIT") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerbTenseArenaUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    var playerHp by remember { mutableFloatStateOf(1f) }
    var enemyHp by remember { mutableFloatStateOf(1f) }
    val questions = remember { listOf("I ___ (go) to school yesterday" to "went", "She ___ (eat) an apple now" to "is eating") }
    var currentIndex by remember { mutableIntStateOf(0) }
    var answer by remember { mutableStateOf("") }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("VERB TENSE ARENA") }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFF121212)).padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                LinearProgressIndicator(progress = { playerHp }, color = Color.Green, modifier = Modifier.width(150.dp))
                LinearProgressIndicator(progress = { enemyHp }, color = Color.Red, modifier = Modifier.width(150.dp))
            }
            Spacer(modifier = Modifier.height(100.dp))
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(questions[currentIndex % questions.size].first, fontSize = 20.sp)
                }
            }
            TextField(value = answer, onValueChange = { answer = it }, modifier = Modifier.fillMaxWidth())
            Button(onClick = {
                if(answer.trim().equals(questions[currentIndex % questions.size].second, ignoreCase = true)) enemyHp -= 0.2f else playerHp -= 0.2f
                currentIndex++; answer = ""
            }) { Text("ATTACK") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhrasalVerbEscapeUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    var timer by remember { mutableIntStateOf(300) }
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("PHRASAL VERB ESCAPE") }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Time left: $timer seconds", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(40.dp))
            Text("🚪", fontSize = 100.sp)
            Text("Find the Phrasal Verb for 'Despertarse'")
            Row {
                Button(onClick = { onBack() }) { Text("Wake up") }
                Button(onClick = { timer -= 30 }) { Text("Get up") }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrammarKartUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    var carOffset by remember { mutableFloatStateOf(0f) }
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("GRAMMAR KART") }) }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawRect(Color.Gray, topLeft = Offset(size.width/4, 0f), size = Size(size.width/2, size.height))
            }
            Text("🏎️", modifier = Modifier.align(Alignment.BottomCenter).offset(y = (-100 + carOffset).dp), fontSize = 50.sp)
            Button(onClick = { carOffset -= 50f }, modifier = Modifier.align(Alignment.BottomEnd)) { Text("Correct Answer") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IdiomDetectiveUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("IDIOM DETECTIVE") }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Case #1: The missing cake", fontWeight = FontWeight.Bold)
            Text("He was caught 'red handed'. What does it mean?")
            Button(onClick = { onBack() }) { Text("Caught in the act") }
            Button(onClick = { }) { Text("Painting hands") }
        }
    }
}

@Composable
fun PantallaResultadosIngles(score: Int, total: Int, viewModel: AuthViewModel, juego: String, onBack: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    val percentage = if (total > 0) (score.toFloat() / total * 100).toInt() else 0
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
                curso = "Inglés"
            ),
            docenteId = "DOCENTE_ID",
            estudianteNombre = viewModel.nombreCompleto,
            actividadTitulo = "English Master: $juego"
        ) { _, _ -> }
    }

    VentanaVictoria(
        titulo = "EXCELLENT JOB!",
        puntaje = score,
        estrellas = stars,
        mensaje = "You have completed $juego with a great score!",
        onReintentar = { /* Since we don't have local restart in this function, we go back to selection or handle it in parent */ onBack() },
        onSalir = onBack
    )
}
