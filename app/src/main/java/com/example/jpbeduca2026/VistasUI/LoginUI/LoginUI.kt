package com.example.jpbeduca2026.VistasUI.LoginUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Componentes.CardPerfil
import com.example.jpbeduca2026.Estilos.FondoGradiente
import com.example.jpbeduca2026.ui.theme.*

@Composable
fun LoginUI(
    onEstudianteClick: () -> Unit,
    onDocenteClick: () -> Unit,
    onRegistroClick: () -> Unit
) {
    FondoGradiente {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(50.dp))
            
            Surface(
                modifier = Modifier.size(200.dp),
                shape = CircleShape,
                color = White,
                border = BorderStroke(6.dp, AccentYellow),
                shadowElevation = 20.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    coil3.compose.AsyncImage(
                        model = "file:///android_asset/Logo JPB.png",
                        contentDescription = "Logo JPB",
                        modifier = Modifier
                            .size(200.dp)
                            .padding(6.dp),
                        contentScale = androidx.compose.ui.layout.ContentScale.Fit
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "¡Bienvenidos al Aplicativo!",
                color = White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                color = White.copy(alpha = 0.1f),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, AccentYellow)
            ) {
                Text(
                    text = "JPB EDUCA",
                    color = AccentYellow,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Black,
                    modifier = Modifier.padding(horizontal = 30.dp, vertical = 10.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "I.E.E. JOSÉ PARDO Y BARREDA",
                color = White,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                letterSpacing = 2.sp
            )
            Text(
                text = "CHINCHA - PERÚ",
                color = AccentYellow,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = White.copy(alpha = 0.05f)),
                shape = RoundedCornerShape(15.dp),
                border = BorderStroke(1.dp, White.copy(alpha = 0.2f))
            ) {
                Text(
                    text = "\"Educación de Calidad con Valores,\nFormando Líderes del Mañana\"",
                    color = White,
                    fontSize = 14.sp,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "INICIAR SESIÓN",
                color = White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp
            )
            Text(
                text = "Elige tu perfil para comenzar",
                color = White.copy(alpha = 0.8f),
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            CardPerfil(
                icon = Icons.Default.MenuBook,
                iconBgColor = MainGreen,
                title = "ESTUDIANTE",
                subtitle = "Entra a jugar y aprender",
                onClick = onEstudianteClick
            )

            CardPerfil(
                icon = Icons.Default.School,
                iconBgColor = Color(0xFF1976D2),
                title = "DOCENTE",
                subtitle = "Gestión y seguimiento",
                onClick = onDocenteClick
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onRegistroClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .shadow(10.dp, RoundedCornerShape(20.dp)),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AccentYellow),
                border = BorderStroke(2.dp, White)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.PersonAdd, contentDescription = null, tint = DarkGreen, modifier = Modifier.size(30.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("¿No tienes cuenta?", color = DarkGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("¡REGÍSTRATE AQUÍ!", color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Black)
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}
