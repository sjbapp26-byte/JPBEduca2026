package com.example.jpbeduca2026.Componentes

import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.SentimentVeryDissatisfied
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.AccentYellow
import com.example.jpbeduca2026.ui.theme.MainGreen
import com.example.jpbeduca2026.ui.theme.White

@Composable
fun VentanaVictoria(
    titulo: String,
    puntaje: Int,
    estrellas: Int,
    mensaje: String,
    onReintentar: () -> Unit,
    onSalir: () -> Unit,
    esVictoria: Boolean = true,
    copas: Int = 0
) {
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }
    
    LaunchedEffect(Unit) {
        if (esVictoria) {
            toneGenerator.startTone(ToneGenerator.TONE_CDMA_CONFIRM, 500)
        } else {
            toneGenerator.startTone(ToneGenerator.TONE_SUP_ERROR, 500)
        }
    }

    val colorPrincipal = if (esVictoria) MainGreen else Color.Red
    val colorBorde = if (esVictoria) Brush.linearGradient(listOf(AccentYellow, MainGreen)) else Brush.linearGradient(listOf(Color.Red, Color.DarkGray))

    Dialog(onDismissRequest = {}) {
        Card(
            shape = RoundedCornerShape(35.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .border(
                    6.dp, 
                    colorBorde, 
                    RoundedCornerShape(35.dp)
                )
        ) {
            Column(
                modifier = Modifier.padding(24.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (esVictoria) titulo else "¡TIEMPO AGOTADO!", 
                    fontSize = 28.sp, 
                    fontWeight = FontWeight.Black, 
                    color = colorPrincipal, 
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(15.dp))
                
                Icon(
                    imageVector = if (esVictoria) Icons.Default.EmojiEvents else Icons.Default.SentimentVeryDissatisfied, 
                    contentDescription = null, 
                    tint = if (esVictoria) AccentYellow else Color.Red, 
                    modifier = Modifier.size(100.dp)
                )
                
                Spacer(modifier = Modifier.height(10.dp))
                
                if (esVictoria) {
                    Text(
                        text = "¡Ganaste $puntaje Puntos!", 
                        fontWeight = FontWeight.Black, 
                        fontSize = 22.sp, 
                        color = Color.Black
                    )
                    
                    if (copas > 0) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.EmojiEvents, null, tint = Color(0xFFFFD700), modifier = Modifier.size(30.dp))
                            Text(" x$copas Copitas", fontWeight = FontWeight.Bold, color = Color(0xFFDAA520))
                        }
                    }
                }
                
                Text(
                    text = mensaje, 
                    fontSize = 14.sp, 
                    color = Color.Gray, 
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                
                if (esVictoria) {
                    Row(modifier = Modifier.padding(vertical = 15.dp)) {
                        repeat(3) { i ->
                            Icon(
                                imageVector = Icons.Default.Star, 
                                contentDescription = null, 
                                tint = if (i < estrellas) AccentYellow else Color.LightGray, 
                                modifier = Modifier.size(45.dp)
                            )
                        }
                    }
                } else {
                    Spacer(modifier = Modifier.height(20.dp))
                }
                
                Button(
                    onClick = onReintentar,
                    modifier = Modifier.fillMaxWidth().height(55.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = if (esVictoria) MainGreen else Color.DarkGray)
                ) {
                    Icon(Icons.Default.Replay, null)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("INTENTAR OTRA VEZ", fontWeight = FontWeight.Black)
                }
                
                Spacer(modifier = Modifier.height(10.dp))
                
                OutlinedButton(
                    onClick = onSalir,
                    modifier = Modifier.fillMaxWidth().height(55.dp),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(2.dp, Color.Red)
                ) {
                    Text("SALIR AL MENÚ", fontWeight = FontWeight.Black, color = Color.Red)
                }
            }
        }
    }
}
