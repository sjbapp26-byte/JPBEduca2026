package com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaSegundo.matematica

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.jpbeduca2026.Modelo.Puntaje
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.delay
import java.util.Locale
import kotlin.math.abs
import android.media.ToneGenerator
import android.media.AudioManager
import android.media.MediaPlayer
import androidx.compose.ui.platform.LocalContext

data class ChessPiece(val type: String, val isWhite: Boolean)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AjedrezUI(viewModel: AuthViewModel, onBack: () -> Unit) {
    val context = LocalContext.current
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    
    val mediaPlayer = remember {
        try {
            MediaPlayer().apply {
                val assetFileDescriptor = context.resources.openRawResourceFd(
                    context.resources.getIdentifier("musica_ajedrez", "raw", context.packageName)
                )
                setDataSource(assetFileDescriptor.fileDescriptor, assetFileDescriptor.startOffset, assetFileDescriptor.length)
                assetFileDescriptor.close()
                prepare()
                isLooping = true
                setVolume(0.12f, 0.12f)
            }
        } catch (e: Exception) { null }
    }

    DisposableEffect(Unit) {
        onDispose { 
            mediaPlayer?.stop()
            mediaPlayer?.release()
            toneGenerator.release()
        }
    }

    fun playMoveSound() { toneGenerator.startTone(ToneGenerator.TONE_DTMF_S, 50) }
    fun playCheckSound() { 
        toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 400) 
    }
    fun playCaptureSound() { toneGenerator.startTone(ToneGenerator.TONE_CDMA_CONFIRM, 150) }

    val gradoStr = viewModel.grado
    val puedeJugar = gradoStr.contains("4") || gradoStr.contains("5") || gradoStr.contains("6")
    
    var gameMode by remember { mutableStateOf<String?>(null) }
    var selectedTimeLimit by remember { mutableIntStateOf(600) }

    LaunchedEffect(gameMode) {
        if (gameMode != null) mediaPlayer?.start() else mediaPlayer?.pause()
    }

    if (!puedeJugar) {
        Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(DarkGreen, MainGreen))), contentAlignment = Alignment.Center) {
            Card(modifier = Modifier.padding(24.dp), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = White)) {
                Column(modifier = Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Lock, null, tint = Color.Red, modifier = Modifier.size(64.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("¡ACCESO RESTRINGIDO!", fontWeight = FontWeight.Black, fontSize = 20.sp, color = Color.Red)
                    Text("Reto avanzado para 4to, 5to y 6to de Primaria.", textAlign = TextAlign.Center, color = GrayText)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) { Text("REGRESAR") }
                }
            }
        }
    } else if (gameMode == null) {
        Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF3E2723), Color(0xFF1B5E20)))), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(20.dp)) {
                Icon(Icons.Default.Casino, null, tint = AccentYellow, modifier = Modifier.size(80.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Text("AJEDREZ EDUCATIVO", fontSize = 36.sp, fontWeight = FontWeight.Black, color = White, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(40.dp))
                
                Text("SELECCIONA EL TIEMPO", color = White.copy(alpha = 0.8f), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.Center) {
                    listOf(600, 900, 1200).forEach { time ->
                        val isSelected = selectedTimeLimit == time
                        Button(
                            onClick = { selectedTimeLimit = time },
                            colors = ButtonDefaults.buttonColors(containerColor = if (isSelected) AccentYellow else White.copy(alpha = 0.1f)),
                            modifier = Modifier.padding(4.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("${time / 60} MIN", color = if (isSelected) Color.Black else White, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))
                
                Button(
                    onClick = { gameMode = "SOLO" },
                    modifier = Modifier.fillMaxWidth(0.85f).height(70.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentYellow),
                    shape = RoundedCornerShape(20.dp),
                    elevation = ButtonDefaults.buttonElevation(8.dp)
                ) {
                    Icon(Icons.Default.SmartToy, null, tint = Color.Black)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("RETO CONTRA IA", fontWeight = FontWeight.Black, fontSize = 20.sp, color = Color.Black)
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = { gameMode = "MULTIPLAYER" },
                    modifier = Modifier.fillMaxWidth(0.85f).height(70.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = White),
                    shape = RoundedCornerShape(20.dp),
                    elevation = ButtonDefaults.buttonElevation(8.dp)
                ) {
                    Icon(Icons.Default.People, null, tint = Color.Black)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("DUELO CON AMIGO", fontWeight = FontWeight.Black, fontSize = 20.sp, color = Color.Black)
                }
                
                Spacer(modifier = Modifier.height(50.dp))
                
                Button(
                    onClick = onBack,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    border = androidx.compose.foundation.BorderStroke(2.dp, White.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth(0.6f).height(50.dp),
                    shape = RoundedCornerShape(25.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ExitToApp, null, tint = White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("VOLVER AL MENÚ", color = White, fontWeight = FontWeight.Bold)
                }
            }
        }
    } else {
        var board by remember(gameMode) { mutableStateOf(initChessBoard()) }
        var selectedPos by remember(gameMode) { mutableStateOf<Pair<Int, Int>?>(null) }
        var whiteTurn by remember(gameMode) { mutableStateOf(true) }
        var winner by remember(gameMode) { mutableStateOf<String?>(null) }
        var timeLeft by remember(gameMode) { mutableIntStateOf(selectedTimeLimit) }
        
        var capturedByWhite by remember(gameMode) { mutableStateOf<List<ChessPiece>>(emptyList()) }
        var capturedByBlack by remember(gameMode) { mutableStateOf<List<ChessPiece>>(emptyList()) }
        
        var promotionPos by remember(gameMode) { mutableStateOf<Pair<Int, Int>?>(null) }

        val validMoves = remember(selectedPos, board) {
            selectedPos?.let { (r, c) -> getLegalMovesForPiece(r, c, board, whiteTurn) } ?: emptyList()
        }

        val inCheck = remember(board, whiteTurn) { isKingInCheck(board, whiteTurn) }
        
        LaunchedEffect(inCheck) {
            if (inCheck && winner == null) playCheckSound()
        }

        LaunchedEffect(timeLeft, winner) {
            if (winner == null && timeLeft > 0) {
                delay(1000)
                timeLeft--
            } else if (timeLeft == 0 && winner == null) {
                winner = if (whiteTurn) "Negras (Tiempo)" else "Blancas (Tiempo)"
            }
        }

        LaunchedEffect(whiteTurn, gameMode, winner) {
            if (gameMode == "SOLO" && !whiteTurn && winner == null) {
                delay(1000)
                val aiMove = getBestLegalMove(board, false)
                if (aiMove != null) {
                    val (src, dest) = aiMove
                    val (sr, sc) = src
                    val (dr, dc) = dest
                    val captured = board[dr][dc]
                    if (captured != null) {
                        capturedByBlack = capturedByBlack + captured
                        playCaptureSound()
                    } else {
                        playMoveSound()
                    }
                    val newBoard = simulateMove(sr, sc, dr, dc, board).toMutableList()
                    
                    val movingPiece = board[sr][sc]!!
                    if (movingPiece.type == "P" && dr == 7) {
                        newBoard[dr] = newBoard[dr].toMutableList().apply { set(dc, ChessPiece("Q", false)) }
                    }

                    board = newBoard
                    whiteTurn = true
                    
                    if (isCheckmate(board, true)) winner = "IA"
                } else {
                    winner = if (isKingInCheck(board, false)) "Blancas" else "Empate"
                }
            }
        }

        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("AJEDREZ: ${if(gameMode=="SOLO") "VS IA" else "LOCAL"}", fontWeight = FontWeight.Black)
                            Text(
                                text = String.format(Locale.getDefault(), "%02d:%02d", timeLeft / 60, timeLeft % 60),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (timeLeft < 30) Color.Red else White
                            )
                        }
                    },
                    navigationIcon = { IconButton(onClick = { gameMode = null }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = White) } },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF3E2723), titleContentColor = White)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).background(Brush.verticalGradient(listOf(Color(0xFF5D4037), Color(0xFF3E2723)))),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CapturedPiecesRow(capturedByBlack)
                Spacer(modifier = Modifier.height(16.dp))
                
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.96f)
                        .aspectRatio(1f)
                        .shadow(24.dp, RoundedCornerShape(8.dp))
                        .border(8.dp, Color(0xFF21130D), RoundedCornerShape(8.dp))
                        .clip(RoundedCornerShape(8.dp))
                ) {
                    Column {
                        for (r in 0 until 8) {
                            Row(modifier = Modifier.weight(1f)) {
                                for (c in 0 until 8) {
                                    val isDark = (r + c) % 2 != 0
                                    val piece = board[r][c]
                                    val isSelected = selectedPos == (r to c)
                                    val isValidTarget = validMoves.contains(r to c)
                                    val isKingInCheckPos = piece?.type == "K" && piece.isWhite == whiteTurn && inCheck
                                    
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxHeight()
                                            .background(
                                                when {
                                                    isKingInCheckPos -> Color.Red.copy(alpha = 0.8f)
                                                    isSelected -> Color(0xFFFFF176).copy(alpha = 0.8f)
                                                    isValidTarget -> if(piece != null) Color(0xFFFF5252).copy(alpha = 0.6f) else Color(0xFF81C784).copy(alpha = 0.6f)
                                                    isDark -> Color(0xFFB08968)
                                                    else -> Color(0xFFEDE0D4)
                                                }
                                            )
                                            .border(0.5.dp, Color.Black.copy(alpha = 0.05f))
                                            .clickable {
                                                if (winner != null || (gameMode == "SOLO" && !whiteTurn) || promotionPos != null) return@clickable
                                                if (selectedPos == null) {
                                                    if (piece != null && piece.isWhite == whiteTurn) selectedPos = r to c
                                                } else {
                                                    val (sr, sc) = selectedPos!!
                                                    if (isValidTarget) {
                                                        val captured = board[r][c]
                                                        if (captured != null) {
                                                            if (whiteTurn) capturedByWhite = capturedByWhite + captured
                                                            else capturedByBlack = capturedByBlack + captured
                                                            playCaptureSound()
                                                        } else {
                                                            playMoveSound()
                                                        }
                                                        val movingPiece = board[sr][sc]!!
                                                        val newBoard = simulateMove(sr, sc, r, c, board)
                                                        board = newBoard
                                                        
                                                        if (movingPiece.type == "P" && (r == 0 || r == 7)) {
                                                            promotionPos = r to c
                                                        } else {
                                                            selectedPos = null
                                                            whiteTurn = !whiteTurn
                                                            if (isCheckmate(board, whiteTurn)) {
                                                                winner = if (!whiteTurn) "Blancas" else "Negras"
                                                            }
                                                        }
                                                    } else {
                                                        selectedPos = if (piece != null && piece.isWhite == whiteTurn) r to c else null
                                                    }
                                                }
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (piece != null) {
                                            Text(
                                                text = getPieceIcon(piece),
                                                fontSize = 44.sp,
                                                color = if (piece.isWhite) Color.White else Color.Black,
                                                style = if (piece.isWhite) {
                                                    TextStyle(shadow = androidx.compose.ui.graphics.Shadow(color = Color.Black.copy(alpha = 0.7f), blurRadius = 6f))
                                                } else {
                                                    TextStyle.Default
                                                }
                                            )
                                        }
                                        if (isValidTarget && piece == null) {
                                            Box(modifier = Modifier.size(12.dp).background(Color.Black.copy(alpha = 0.2f), CircleShape))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                CapturedPiecesRow(capturedByWhite)
                
                Spacer(modifier = Modifier.height(30.dp))
                
                if (inCheck && winner == null) {
                    Text("⚠️ ¡JAQUE AL REY! ⚠️", color = Color.Red, fontWeight = FontWeight.Black, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                }

                Card(
                    shape = RoundedCornerShape(24.dp), 
                    elevation = CardDefaults.cardElevation(10.dp),
                    colors = CardDefaults.cardColors(containerColor = if (whiteTurn) White else Color.Black)
                ) {
                    Row(modifier = Modifier.padding(vertical = 12.dp, horizontal = 30.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(if(whiteTurn) Icons.Default.Person else Icons.Default.SmartToy, null, tint = if(whiteTurn) Color.Black else White)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = if (whiteTurn) "TU TURNO (BLANCAS)" else if (gameMode == "SOLO") "IA PENSANDO..." else "TURNO NEGRAS", 
                            fontWeight = FontWeight.Black, 
                            color = if (whiteTurn) Color.Black else White
                        )
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
        if (winner != null) {
            val isVictory = (gameMode == "SOLO" && winner == "Blancas") || (gameMode == "MULTIPLAYER" && (winner == "Blancas" || winner == "Negras"))
            ChessGameResultDialog(winner!!, isVictory, timeLeft, selectedTimeLimit, viewModel, onBack = { gameMode = null })
        }

        if (promotionPos != null) {
            PromotionDialog(isWhite = whiteTurn) { type ->
                val (r, c) = promotionPos!!
                val newBoard = board.map { it.toMutableList() }.toMutableList()
                newBoard[r][c] = ChessPiece(type, whiteTurn)
                board = newBoard
                promotionPos = null
                selectedPos = null
                whiteTurn = !whiteTurn
                if (isCheckmate(board, whiteTurn)) {
                    winner = if (!whiteTurn) "Blancas" else "Negras"
                }
            }
        }
    }
}

@Composable
fun PromotionDialog(isWhite: Boolean, onSelect: (String) -> Unit) {
    Dialog(onDismissRequest = {}) {
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = White)) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("CORONACIÓN DE PEÓN", fontWeight = FontWeight.Black, fontSize = 20.sp, color = Color(0xFF3E2723))
                Spacer(modifier = Modifier.height(20.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf("Q", "R", "B", "N").forEach { type ->
                        val piece = ChessPiece(type, isWhite)
                        Card(
                            onClick = { onSelect(type) },
                            modifier = Modifier.size(70.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE0D4))
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Text(
                                    text = getPieceIcon(piece), 
                                    fontSize = 40.sp, 
                                    color = if(isWhite) Color.White else Color.Black,
                                    style = if (isWhite) TextStyle(shadow = androidx.compose.ui.graphics.Shadow(color = Color.Black, blurRadius = 4f)) else TextStyle.Default
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CapturedPiecesRow(pieces: List<ChessPiece>) {
    Row(
        modifier = Modifier.fillMaxWidth().height(50.dp).padding(horizontal = 24.dp).background(Color.Black.copy(alpha = 0.2f), RoundedCornerShape(10.dp)), 
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        pieces.forEach { piece ->
            Text(
                text = getPieceIcon(piece),
                fontSize = 30.sp,
                color = if(piece.isWhite) Color.White else Color.Black,
                style = if (piece.isWhite) {
                    TextStyle(shadow = androidx.compose.ui.graphics.Shadow(color = Color.Black, blurRadius = 4f))
                } else {
                    TextStyle.Default
                }
            )
        }
    }
}

@Composable
fun ChessGameResultDialog(winner: String, isVictory: Boolean, timeLeft: Int, totalTime: Int, viewModel: AuthViewModel, onBack: () -> Unit) {
    val manejador = remember { ManejadorRT() }
    
    val timePercent = (timeLeft.toFloat() / totalTime) * 100
    val stars = when {
        !isVictory -> 0
        timePercent > 50 -> 3
        timePercent > 20 -> 2
        else -> 1
    }
    val points = if (isVictory) 50 * stars else 0

    LaunchedEffect(isVictory) {
        if (isVictory) {
            manejador.registrarPuntaje(
                Puntaje(
                    estudianteUid = viewModel.currentUid, 
                    juegoTipo = "Ajedrez", 
                    puntaje = points, 
                    estrellas = stars, 
                    nivelJugado = viewModel.grado
                ), 
                docenteId = "DOCENTE_ID", 
                estudianteNombre = viewModel.nombreCompleto, 
                actividadTitulo = "¡Maestro del Ajedrez!"
            ) { _, _ -> }
        }
    }

    Dialog(onDismissRequest = onBack) {
        Card(
            shape = RoundedCornerShape(32.dp), 
            colors = CardDefaults.cardColors(containerColor = White), 
            modifier = Modifier.fillMaxWidth().padding(16.dp).border(6.dp, if (isVictory) AccentYellow else Color.Red, RoundedCornerShape(32.dp))
        ) {
            Column(modifier = Modifier.padding(30.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (isVictory) "¡VICTORIA!" else "DERROTA", 
                    fontSize = 32.sp, 
                    fontWeight = FontWeight.Black, 
                    color = if (isVictory) Color(0xFF1B5E20) else Color.Red
                )
                Spacer(modifier = Modifier.height(20.dp))
                Icon(
                    imageVector = if (isVictory) Icons.Default.EmojiEvents else Icons.Default.SentimentVeryDissatisfied, 
                    contentDescription = null, 
                    tint = if (isVictory) AccentYellow else Color.Red, 
                    modifier = Modifier.size(110.dp)
                )
                Spacer(modifier = Modifier.height(20.dp))
                
                if (isVictory) {
                    Row {
                        repeat(3) { i ->
                            Icon(Icons.Default.Star, null, modifier = Modifier.size(45.dp), tint = if (i < stars) AccentYellow else Color.LightGray)
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("+$points PUNTOS", color = MainGreen, fontWeight = FontWeight.Black, fontSize = 26.sp)
                }

                Text(
                    text = if (winner == "IA") "La IA te ha ganado." else if (winner.contains("Tiempo")) "Se acabó el tiempo: Gana $winner" else if (winner == "Empate") "Tablas: Nadie gana." else "¡Ganador: $winner!", 
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(30.dp))
                Button(
                    onClick = onBack, 
                    modifier = Modifier.fillMaxWidth().height(60.dp), 
                    shape = RoundedCornerShape(25.dp), 
                    colors = ButtonDefaults.buttonColors(containerColor = if (isVictory) Color(0xFF1B5E20) else Color.Gray)
                ) { 
                    Text(if (isVictory) "¡CONTINUAR!" else "REINTENTAR", fontWeight = FontWeight.Bold, fontSize = 18.sp) 
                }
            }
        }
    }
}

fun getBestLegalMove(board: List<List<ChessPiece?>>, isWhite: Boolean): Pair<Pair<Int, Int>, Pair<Int, Int>>? {
    val legalMoves = mutableListOf<Pair<Pair<Int, Int>, Pair<Int, Int>>>()
    for (r in 0 until 8) {
        for (c in 0 until 8) {
            val p = board[r][c]
            if (p != null && p.isWhite == isWhite) {
                val moves = getLegalMovesForPiece(r, c, board, isWhite)
                moves.forEach { legalMoves.add((r to c) to it) }
            }
        }
    }
    if (legalMoves.isEmpty()) return null
    
    val pieceValues = mapOf("K" to 1000, "Q" to 90, "R" to 50, "B" to 30, "N" to 30, "P" to 10)
    val captureMoves = legalMoves.filter { board[it.second.first][it.second.second] != null }
    if (captureMoves.isNotEmpty()) {
        return captureMoves.maxByOrNull { pieceValues[board[it.second.first][it.second.second]?.type] ?: 0 }
    }
    return legalMoves.randomOrNull()
}

fun getLegalMovesForPiece(r: Int, c: Int, board: List<List<ChessPiece?>>, isWhite: Boolean): List<Pair<Int, Int>> {
    val moves = mutableListOf<Pair<Int, Int>>()
    val piece = board[r][c] ?: return emptyList()
    if (piece.isWhite != isWhite) return emptyList()

    for (tr in 0 until 8) {
        for (tc in 0 until 8) {
            if (isValidMovePro(r, c, tr, tc, board)) {
                val simulatedBoard = simulateMove(r, c, tr, tc, board)
                if (!isKingInCheck(simulatedBoard, isWhite)) {
                    moves.add(tr to tc)
                }
            }
        }
    }
    return moves
}

fun isKingInCheck(board: List<List<ChessPiece?>>, isWhite: Boolean): Boolean {
    var kingPos: Pair<Int, Int>? = null
    for (r in 0 until 8) {
        for (c in 0 until 8) {
            val p = board[r][c]
            if (p?.type == "K" && p.isWhite == isWhite) {
                kingPos = r to c
                break
            }
        }
    }
    if (kingPos == null) return false
    
    for (r in 0 until 8) {
        for (c in 0 until 8) {
            val p = board[r][c]
            if (p != null && p.isWhite != isWhite) {
                if (isValidMovePro(r, c, kingPos.first, kingPos.second, board)) return true
            }
        }
    }
    return false
}

fun isCheckmate(board: List<List<ChessPiece?>>, isWhite: Boolean): Boolean {
    if (!isKingInCheck(board, isWhite)) return false
    
    for (r in 0 until 8) {
        for (c in 0 until 8) {
            val p = board[r][c]
            if (p != null && p.isWhite == isWhite) {
                if (getLegalMovesForPiece(r, c, board, isWhite).isNotEmpty()) return false
            }
        }
    }
    return true
}

fun simulateMove(sr: Int, sc: Int, tr: Int, tc: Int, board: List<List<ChessPiece?>>): List<List<ChessPiece?>> {
    val newBoard = board.map { it.toMutableList() }.toMutableList()
    newBoard[tr][tc] = newBoard[sr][sc]
    newBoard[sr][sc] = null
    return newBoard
}

fun isValidMovePro(sr: Int, sc: Int, tr: Int, tc: Int, board: List<List<ChessPiece?>>): Boolean {
    val p = board[sr][sc] ?: return false
    val target = board[tr][tc]
    if (target != null && target.isWhite == p.isWhite) return false
    val dr = tr - sr
    val dc = tc - sc

    return when(p.type) {
        "P" -> {
            if (p.isWhite) {
                (dc == 0 && dr == -1 && target == null) || 
                (dc == 0 && dr == -2 && sr == 6 && target == null && board[5][sc] == null) || 
                (abs(dc) == 1 && dr == -1 && target != null)
            } else {
                (dc == 0 && dr == 1 && target == null) || 
                (dc == 0 && dr == 2 && sr == 1 && target == null && board[2][sc] == null) || 
                (abs(dc) == 1 && dr == 1 && target != null)
            }
        }
        "R" -> (dr == 0 || dc == 0) && isPathClear(sr, sc, tr, tc, board)
        "N" -> (abs(dr) == 2 && abs(dc) == 1) || (abs(dr) == 1 && abs(dc) == 2)
        "B" -> abs(dr) == abs(dc) && isPathClear(sr, sc, tr, tc, board)
        "Q" -> (dr == 0 || dc == 0 || abs(dr) == abs(dc)) && isPathClear(sr, sc, tr, tc, board)
        "K" -> abs(dr) <= 1 && abs(dc) <= 1 // Rey se mueve 1 cuadro a cualquier lado
        else -> false
    }
}

fun isPathClear(sr: Int, sc: Int, tr: Int, tc: Int, board: List<List<ChessPiece?>>): Boolean {
    val stepR = if (tr > sr) 1 else if (tr < sr) -1 else 0
    val stepC = if (tc > sc) 1 else if (tc < sc) -1 else 0
    var currR = sr + stepR
    var currC = sc + stepC
    if (stepR == 0 && stepC == 0) return true
    while (currR != tr || currC != tc) {
        if (board[currR][currC] != null) return false
        currR += stepR
        currC += stepC
    }
    return true
}

fun initChessBoard(): List<List<ChessPiece?>> {
    val board = MutableList(8) { MutableList<ChessPiece?>(8) { null } }
    val types = listOf("R", "N", "B", "Q", "K", "B", "N", "R")
    for (i in 0..7) {
        board[0][i] = ChessPiece(types[i], false)
        board[1][i] = ChessPiece("P", false)
        board[6][i] = ChessPiece("P", true)
        board[7][i] = ChessPiece(types[i], true)
    }
    return board
}

fun getPieceIcon(piece: ChessPiece): String {
    return when(piece.type) {
        "R" -> "♜"
        "N" -> "♞"
        "B" -> "♝"
        "Q" -> "♛"
        "K" -> "♚"
        "P" -> "♟"
        else -> ""
    }
}
