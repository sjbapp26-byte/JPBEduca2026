package com.example.jpbeduca2026.VistasUI.MenuUI

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Componentes.PIAChatBot
import com.example.jpbeduca2026.Modelo.Logro
import com.example.jpbeduca2026.Modelo.PreguntaFrecuente
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*
import com.example.jpbeduca2026.mapas.MapasUI

@Composable
fun MenuEstudianteUI(viewModel: AuthViewModel, onLogout: () -> Unit, onAreaClick: (String) -> Unit) {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = Color(0xFFF0F5F2),
        bottomBar = {
            BarraNavegacionEstudiante(
                selectedTab = selectedTab,
                onTabSelected = { 
                    selectedTab = it
                    if (it == 2) viewModel.marcarNotificacionesLeidas()
                },
                notifCount = viewModel.countNotificacionesEstLeidas
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .background(Color(0xFFF0F5F2))) {
            Column(modifier = Modifier.fillMaxSize()) {
                if (selectedTab != 1) {
                    HeaderEstudianteMejorado(viewModel, onSettingsClick = { selectedTab = 3 })
                }
                
                Box(modifier = Modifier.weight(1f)) {
                    AnimatedContent(
                        targetState = selectedTab,
                        transitionSpec = { fadeIn() togetherWith fadeOut() }, 
                        label = ""
                    ) { tab ->
                        when (tab) {
                            0 -> PantallaInicioMejorada(viewModel, onAreaClick)
                            1 -> MapasUI(onBack = { selectedTab = 0 }, bottomPadding = paddingValues.calculateBottomPadding())
                            2 -> PantallaAvisosEstudiante(viewModel)
                            3 -> PantallaPerfilEstudiante(viewModel, onLogout, onVerMapa = { selectedTab = 1 })
                        }
                    }
                }
            }
            
            Box(modifier = Modifier.align(Alignment.BottomEnd).padding(bottom = 16.dp, end = 16.dp)) {
                PIAChatBot()
            }
        }
    }
}

@Composable
fun HeaderEstudianteMejorado(viewModel: AuthViewModel, onSettingsClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(listOf(DarkGreen, MainGreen)),
                shape = RoundedCornerShape(bottomStart = 35.dp, bottomEnd = 35.dp)
            )
            .padding(top = 45.dp, start = 24.dp, end = 24.dp, bottom = 30.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .border(3.dp, AccentYellow, CircleShape)
                    .padding(3.dp)
                    .clip(CircleShape)
                    .background(White),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, null, tint = MainGreen, modifier = Modifier.size(50.dp))
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column {
                Text(
                    text = viewModel.nombreCompleto.split(" ").joinToString(" ") { it.lowercase().replaceFirstChar { c -> c.uppercase() } },
                    color = White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "${viewModel.grado} \"${viewModel.seccion}\" • ${viewModel.nivel}",
                    color = White.copy(alpha = 0.9f), fontSize = 14.sp, fontWeight = FontWeight.Medium
                )
                Surface(color = AccentYellow, shape = RoundedCornerShape(12.dp), modifier = Modifier.padding(top = 6.dp)) {
                    Row(modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Filled.TrendingUp, null, tint = DarkGreen, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "RANGO: EXPLORADOR", color = DarkGreen, fontSize = 10.sp, fontWeight = FontWeight.Black)
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            IconButton(
                onClick = onSettingsClick,
                modifier = Modifier
                    .size(54.dp)
                    .background(White.copy(alpha = 0.25f), CircleShape)
                    .border(1.dp, White.copy(alpha = 0.3f), CircleShape)
            ) {
                Icon(Icons.Default.Settings, null, tint = White, modifier = Modifier.size(28.dp))
            }
        }
    }
}

@Composable
fun PantallaInicioMejorada(viewModel: AuthViewModel, onAreaClick: (String) -> Unit) {
    var mostrarAsistencia by remember { mutableStateOf(false) }
    var mostrarListaCompaneros by remember { mutableStateOf(false) }

    val areas = if (viewModel.nivel.contains("Inicial")) {
        listOf("Matemática", "Comunicación", "Ciencia y Ambiente", "Arte")
    } else {
        listOf("Matemática", "Comunicación", "Ciencia y Ambiente", "Inglés", "Religión", "Arte")
    }

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        BannerBienvenidaMejorado(viewModel.nombreCompleto.split(" ").first())
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                onClick = { mostrarAsistencia = true },
                modifier = Modifier.weight(1f).height(55.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MainGreen),
                elevation = ButtonDefaults.buttonElevation(4.dp)
            ) {
                Icon(Icons.Default.CheckCircle, null, tint = White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("MARCAR ASISTENCIA", fontWeight = FontWeight.Black, fontSize = 11.sp, color = White)
            }
            
            Button(
                onClick = { mostrarListaCompaneros = true },
                modifier = Modifier.weight(1f).height(55.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = White, contentColor = DarkGreen),
                border = BorderStroke(2.dp, MainGreen)
            ) {
                Icon(Icons.Default.Groups, null, tint = MainGreen)
                Spacer(modifier = Modifier.width(8.dp))
                Text("MIS COMPAÑEROS", fontWeight = FontWeight.Black, fontSize = 11.sp, color = DarkGreen)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        MiProgresoAutomatico(viewModel)
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(text = "Mis Áreas de Aprendizaje", fontSize = 20.sp, fontWeight = FontWeight.Black, color = DarkGreen)
        Text(text = "¡Todas las áreas están listas para explorar!", fontSize = 12.sp, color = GrayText)
        Spacer(modifier = Modifier.height(16.dp))
        
        areas.chunked(2).forEach { chunk ->
            Row(modifier = Modifier.fillMaxWidth()) {
                chunk.forEach { area ->
                    TarjetaAreaMejorada(
                        titulo = area, 
                        icono = when(area) {
                            "Matemática" -> Icons.Default.Calculate
                            "Comunicación" -> Icons.AutoMirrored.Filled.MenuBook
                            "Ciencia y Ambiente" -> Icons.Default.Science
                            "Arte" -> Icons.Default.Palette
                            "Inglés" -> Icons.Default.RecordVoiceOver
                            "Religión" -> Icons.Default.Church
                            else -> Icons.Default.Book
                        },
                        color = when(area) {
                            "Matemática" -> Color(0xFF2E7D32)
                            "Comunicación" -> Color(0xFF1565C0)
                            "Ciencia y Ambiente" -> Color(0xFF00897B)
                            "Religión" -> Color(0xFF795548)
                            "Inglés" -> Color(0xFFC62828)
                            "Arte" -> Color(0xFF9C27B0)
                            else -> Color(0xFFC62828)
                        },
                        viewModel = viewModel, 
                        habilitado = true, 
                        modifier = Modifier.weight(1f),
                        onClick = { onAreaClick(area) }
                    )
                    if (chunk.size > 1 && area == chunk[0]) Spacer(modifier = Modifier.width(16.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        LogrosRecientesMejorado(viewModel)
        
        Spacer(modifier = Modifier.height(100.dp)) // Espacio extra para scroll total
    }

    if (mostrarAsistencia) DialogoAsistenciaEstudiante(viewModel) { mostrarAsistencia = false }
    if (mostrarListaCompaneros) DialogoListaCompaneros(viewModel) { mostrarListaCompaneros = false }
}

@Composable
fun DialogoAsistenciaEstudiante(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    var isLoading by remember { mutableStateOf(false) }
    var exito by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Text(if (exito) "¡Bienvenido al Aula!" else "Marcar Asistencia", fontWeight = FontWeight.Black, color = DarkGreen) },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                if (exito) {
                    Icon(Icons.Default.Verified, null, tint = MainGreen, modifier = Modifier.size(80.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(viewModel.nombreCompleto, fontWeight = FontWeight.ExtraBold, color = Color.Black, fontSize = 20.sp, textAlign = TextAlign.Center)
                    Text("Nivel: ${viewModel.nivel}", color = MainGreen, fontWeight = FontWeight.Bold)
                    Text("${viewModel.grado} \"${viewModel.seccion}\"", color = Color.Gray, fontWeight = FontWeight.Medium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Asistencia registrada correctamente", fontSize = 12.sp, color = Color.Gray)
                    Text(java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(java.util.Date()), fontSize = 11.sp, fontWeight = FontWeight.Black, color = DarkGreen)
                } else {
                    Icon(Icons.Default.CoPresent, null, tint = MainGreen.copy(alpha = 0.3f), modifier = Modifier.size(60.dp))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Hola, ¿listo para las clases de hoy?", color = Color.DarkGray, textAlign = TextAlign.Center)
                    Text("${viewModel.grado} \"${viewModel.seccion}\"", fontWeight = FontWeight.Black, color = MainGreen, fontSize = 22.sp)
                    if (isLoading) CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp), color = MainGreen)
                }
            }
        },
        confirmButton = {
            if (!exito) {
                Button(
                    onClick = {
                        isLoading = true
                        viewModel.registrarAsistencia { isLoading = false; exito = it }
                    }, 
                    colors = ButtonDefaults.buttonColors(containerColor = MainGreen),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(50.dp)
                ) { Text("CONFIRMAR ASISTENCIA", color = White, fontWeight = FontWeight.Black) }
            } else { 
                Button(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(50.dp)
                ) { Text("EMPEZAR", fontWeight = FontWeight.Black) } 
            }
        }
    )
}

@Composable
fun DialogoListaCompaneros(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Text("Mi Aula: ${viewModel.grado} \"${viewModel.seccion}\"", fontWeight = FontWeight.Black, color = DarkGreen) },
        text = {
            Column(modifier = Modifier.height(400.dp)) {
                if (viewModel.estudiantesSeccion.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No hay compañeros registrados aún.", color = Color.Gray, textAlign = TextAlign.Center)
                    }
                } else {
                    LazyColumn {
                        items(viewModel.estudiantesSeccion) { est ->
                            Row(modifier = Modifier.padding(12.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Surface(shape = CircleShape, color = MainGreen.copy(0.1f), modifier = Modifier.size(40.dp)) {
                                    Box(contentAlignment = Alignment.Center) { 
                                        Text(est.apellidos.take(1).uppercase(), color = MainGreen, fontWeight = FontWeight.Black, fontSize = 18.sp) 
                                    }
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text("${est.apellidos}, ${est.nombres}", fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 15.sp)
                                    Text("Nivel: ${est.nivelActual}", fontSize = 11.sp, color = MainGreen)
                                }
                            }
                            HorizontalDivider(color = Color.LightGray.copy(0.3f))
                        }
                    }
                }
            }
        },
        confirmButton = { Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) { Text("ENTENDIDO", color = White) } }
    )
}

@Composable
fun MiProgresoAutomatico(viewModel: AuthViewModel) {
    val meta = 10000f
    val progreso = (viewModel.totalPuntos.toFloat() / meta).coerceIn(0f, 1f)
    Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(28.dp), elevation = CardDefaults.cardElevation(4.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.QueryStats, null, tint = MainGreen, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("PROGRESO SEMANAL", fontWeight = FontWeight.Black, fontSize = 14.sp, color = DarkGreen)
                Spacer(modifier = Modifier.weight(1f))
                Text("${(progreso * 100).toInt()}%", color = MainGreen, fontWeight = FontWeight.Black, fontSize = 18.sp)
            }
            LinearProgressIndicator(progress = { progreso }, modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp).height(12.dp).clip(CircleShape), color = MainGreen, trackColor = Color(0xFFE8F5E9))
            HorizontalDivider(color = Color(0xFFF0F0F0), modifier = Modifier.padding(bottom = 16.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                StatsMiniItem("${viewModel.totalEstrellas}", "Estrellas", Icons.Default.Star, AccentYellow)
                StatsMiniItem("${viewModel.totalPuntos}", "Puntos", Icons.Default.EmojiEvents, Color(0xFFFF9800))
                StatsMiniItem("EXPLORADOR", "Rango", Icons.Default.MilitaryTech, MainGreen)
            }
        }
    }
}

@Composable
fun StatsMiniItem(valor: String, etiqueta: String, icono: ImageVector, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(color = color.copy(alpha = 0.12f), shape = CircleShape, modifier = Modifier.size(48.dp)) {
            Box(contentAlignment = Alignment.Center) { Icon(icono, null, tint = color, modifier = Modifier.size(24.dp)) }
        }
        Text(valor, fontWeight = FontWeight.Black, fontSize = 16.sp, color = DarkGreen, modifier = Modifier.padding(top = 6.dp))
        Text(etiqueta.uppercase(), fontSize = 8.sp, color = GrayText, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun TarjetaAreaMejorada(titulo: String, icono: ImageVector, color: Color, viewModel: AuthViewModel, habilitado: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val puntosArea = viewModel.puntajesEstudiante.filter { it.curso == titulo }.sumOf { it.puntaje }
    val estrellasArea = viewModel.puntajesEstudiante.filter { it.curso == titulo }.sumOf { it.estrellas }
    val copasArea = viewModel.logrosEstudiante.count { it.curso == titulo }
    Card(
        modifier = modifier.height(200.dp).clickable(enabled = habilitado) { onClick() }.shadow(12.dp, RoundedCornerShape(30.dp)),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = if (habilitado) White else Color(0xFFECEFF1)),
        border = if (habilitado) BorderStroke(1.dp, color.copy(0.2f)) else null
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Surface(
                    color = if(habilitado) color.copy(alpha = 0.12f) else Color.Gray.copy(0.1f), 
                    shape = RoundedCornerShape(20.dp), 
                    modifier = Modifier.size(60.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) { Icon(icono, null, tint = if(habilitado) color else Color.Gray, modifier = Modifier.size(32.dp)) }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(titulo, color = if(habilitado) DarkGreen else Color.Gray, fontWeight = FontWeight.Black, fontSize = 15.sp, textAlign = TextAlign.Center)
                if (habilitado) {
                    val nivelArea = viewModel.nivelesPorCurso[titulo] ?: "Básico"
                    Text("Nivel: $nivelArea", fontSize = 10.sp, color = MainGreen, fontWeight = FontWeight.ExtraBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(modifier = Modifier.padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Badge(containerColor = AccentYellow.copy(0.2f)) {
                            Row(modifier = Modifier.padding(4.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Star, null, tint = AccentYellow, modifier = Modifier.size(14.dp))
                                Text(" $estrellasArea", fontWeight = FontWeight.Black, fontSize = 11.sp, color = DarkGreen)
                            }
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Badge(containerColor = MainGreen.copy(0.1f)) {
                            Row(modifier = Modifier.padding(4.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.EmojiEvents, null, tint = MainGreen, modifier = Modifier.size(14.dp))
                                Text(" $copasArea", fontWeight = FontWeight.Black, fontSize = 11.sp, color = DarkGreen)
                            }
                        }
                    }
                    Text("$puntosArea PTS", color = color, fontSize = 12.sp, fontWeight = FontWeight.Black, modifier = Modifier.padding(top = 8.dp))
                }
            }
        }
    }
}

@Composable
fun LogrosRecientesMejorado(viewModel: AuthViewModel) {
    var mostrarGaleria by remember { mutableStateOf(false) }
    val logros3Estrellas = viewModel.logrosEstudiante.filter { it.estrellas == 3 }
    
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Text("🏆 Mis Logros (3 ⭐)", fontSize = 20.sp, fontWeight = FontWeight.Black, color = DarkGreen)
        Spacer(modifier = Modifier.weight(1f))
        if (logros3Estrellas.size > 3) {
            TextButton(onClick = { mostrarGaleria = true }) {
                Text("Ver todos", color = MainGreen, fontWeight = FontWeight.Bold)
            }
        }
    }
    
    Spacer(modifier = Modifier.height(8.dp))
    
    if (logros3Estrellas.isEmpty()) {
        Card(
            modifier = Modifier.fillMaxWidth().height(120.dp), 
            shape = RoundedCornerShape(24.dp), 
            colors = CardDefaults.cardColors(containerColor = White),
            border = BorderStroke(1.dp, Color.LightGray.copy(0.2f))
        ) {
            Column(
                modifier = Modifier.fillMaxSize(), 
                horizontalAlignment = Alignment.CenterHorizontally, 
                verticalArrangement = Arrangement.Center
            ) {
                Text("🏅", fontSize = 40.sp)
                Text("¡Completa retos con 3 estrellas para ganar copas!", fontSize = 11.sp, fontWeight = FontWeight.Medium, color = Color.Gray, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 20.dp))
            }
        }
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            logros3Estrellas.take(3).forEach { ItemLogro(it) }
            
            if (logros3Estrellas.size > 3) {
                OutlinedButton(
                    onClick = { mostrarGaleria = true },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, MainGreen)
                ) {
                    Text("MOSTRAR TODOS LOS LOGROS (${logros3Estrellas.size})", color = MainGreen, fontWeight = FontWeight.Black, fontSize = 12.sp)
                }
            }
        }
    }
    if (mostrarGaleria) DialogoGaleriaLogros(viewModel) { mostrarGaleria = false }
}

@Composable
fun DialogoGaleriaLogros(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    val todos = viewModel.logrosEstudiante.filter { it.estrellas == 3 }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Text("Mi Galería de Copas", fontWeight = FontWeight.Black, color = DarkGreen) },
        text = {
            Column(modifier = Modifier.height(450.dp)) {
                LazyColumn { items(todos) { ItemLogro(it); Spacer(modifier = Modifier.height(8.dp)) } }
            }
        },
        confirmButton = { Button(onClick = onDismiss) { Text("CERRAR") } }
    )
}

@Composable
fun ItemLogro(logro: com.example.jpbeduca2026.Modelo.Logro) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), 
        shape = RoundedCornerShape(12.dp), 
        colors = CardDefaults.cardColors(containerColor = White), 
        border = BorderStroke(1.dp, when(logro.copa) { "Oro" -> Color(0xFFFFD700) "Plata" -> Color(0xFFC0C0C0) else -> Color(0xFFCD7F32) }.copy(alpha = 0.15f))
    ) {
        Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(36.dp)) {
                Surface(
                    color = when(logro.copa) { "Oro" -> Color(0xFFFFD700) "Plata" -> Color(0xFFC0C0C0) else -> Color(0xFFCD7F32) }.copy(0.08f),
                    shape = CircleShape,
                    modifier = Modifier.fillMaxSize()
                ) {}
                Text(if(logro.copa == "Oro") "🏆" else if(logro.copa == "Plata") "🥈" else "🥉", fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(logro.nombreLogro, fontWeight = FontWeight.Black, fontSize = 13.sp, color = Color.Black)
                Text(logro.curso, fontSize = 10.sp, color = GrayText, fontWeight = FontWeight.Bold)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                repeat(3) { Icon(Icons.Default.Star, null, tint = AccentYellow, modifier = Modifier.size(12.dp)) }
                Spacer(modifier = Modifier.width(4.dp))
                Text(logro.copa.uppercase(), fontSize = 8.sp, fontWeight = FontWeight.Black, color = DarkGreen)
            }
        }
    }
}

@Composable
fun PantallaAvisosEstudiante(viewModel: AuthViewModel) {
    val notis = viewModel.notificacionesEstudiante
    val avisosGen = viewModel.avisosGenerales
    Column(modifier = Modifier.fillMaxSize().padding(20.dp).verticalScroll(rememberScrollState())) {
        Box(modifier = Modifier.fillMaxWidth().background(Brush.horizontalGradient(listOf(DarkGreen, MainGreen)), RoundedCornerShape(20.dp)).padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.NotificationsActive, null, tint = White, modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Centro de Avisos", color = White, fontSize = 22.sp, fontWeight = FontWeight.Black)
                    Text("Mensajes directos y avisos del colegio", color = White.copy(alpha = 0.8f), fontSize = 13.sp)
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        if (avisosGen.isNotEmpty()) {
            Text("📢 INSTITUCIONALES", fontWeight = FontWeight.Black, color = DarkGreen, fontSize = 14.sp)
            avisosGen.forEach { aviso ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), colors = CardDefaults.cardColors(containerColor = White), border = BorderStroke(2.dp, aviso.color.copy(0.5f))) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Campaign, null, tint = aviso.color)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(aviso.mensaje, color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("🔔 RECIENTES", fontWeight = FontWeight.Black, color = DarkGreen, fontSize = 14.sp)
        if (notis.isEmpty()) {
            Text("No hay notificaciones", color = GrayText, modifier = Modifier.padding(top = 20.dp))
        } else {
            notis.forEach { noti ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), colors = CardDefaults.cardColors(containerColor = White), elevation = CardDefaults.cardElevation(2.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(noti.titulo, fontWeight = FontWeight.Black, color = Color.Black)
                        Text(noti.mensaje, fontSize = 13.sp, color = Color.DarkGray)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
fun MiniStatProfile(valor: String, etiqueta: String, icono: ImageVector, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icono, null, tint = color, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Column {
            Text(valor, fontWeight = FontWeight.Black, fontSize = 16.sp, color = DarkGreen)
            Text(etiqueta.uppercase(), fontSize = 8.sp, color = GrayText, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PantallaPerfilEstudiante(viewModel: AuthViewModel, onLogout: () -> Unit, onVerMapa: () -> Unit) {
    var showEditProfile by remember { mutableStateOf(false) }
    var showAchievements by remember { mutableStateOf(false) }
    var showFAQ by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState())) {
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(32.dp), colors = CardDefaults.cardColors(containerColor = White), elevation = CardDefaults.cardElevation(2.dp)) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(modifier = Modifier.size(90.dp), shape = CircleShape, color = MainGreen.copy(0.1f), border = BorderStroke(2.dp, MainGreen)) {
                    Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.Person, null, tint = MainGreen, modifier = Modifier.size(50.dp)) }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(viewModel.nombreCompleto, fontWeight = FontWeight.Black, fontSize = 22.sp, color = Color.Black)
                Text(viewModel.email, fontSize = 14.sp, color = MainGreen, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(20.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    MiniStatProfile("${viewModel.totalEstrellas}", "Estrellas", Icons.Default.Star, AccentYellow)
                    MiniStatProfile("${viewModel.totalPuntos}", "Puntos", Icons.Default.EmojiEvents, MainGreen)
                }
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
        Text("⚙️ CONFIGURACIÓN", fontSize = 13.sp, fontWeight = FontWeight.Black, color = GrayText)
        ProfileMenuItem("Información Personal", "Ver y actualizar tus datos", Icons.Default.Badge, Color(0xFF1976D2)) { showEditProfile = true }
        ProfileMenuItem("Ubicación del Colegio", "Ver mapa", Icons.Default.LocationOn, Color(0xFF4CAF50)) { onVerMapa() }
        ProfileMenuItem("Logros Académicos", "Ver copas", Icons.Default.EmojiEvents, Color(0xFFFFD600)) { showAchievements = true }
        ProfileMenuItem("Ayuda y Soporte", "Cómo jugar y feedback", Icons.AutoMirrored.Filled.LiveHelp, Color(0xFF673AB7)) { showFAQ = true }
        Spacer(modifier = Modifier.height(30.dp))
        Button(onClick = onLogout, modifier = Modifier.fillMaxWidth().height(60.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)), shape = RoundedCornerShape(20.dp)) {
            Text("CERRAR SESIÓN", fontWeight = FontWeight.Black, color = White)
        }
        Spacer(modifier = Modifier.height(100.dp))
    }
    if (showEditProfile) ModalEditarPerfil(viewModel) { showEditProfile = false }
    if (showAchievements) ModalLogros(viewModel) { showAchievements = false }
    if (showFAQ) ModalFAQ(viewModel) { showFAQ = false }
}

@Composable
fun ModalLogros(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    val copasOro = viewModel.logrosEstudiante.count { it.copa == "Oro" }
    val copasPlata = viewModel.logrosEstudiante.count { it.copa == "Plata" }
    val copasBronce = viewModel.logrosEstudiante.count { it.copa == "Bronce" }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Text("Mis Logros", fontWeight = FontWeight.Black, color = DarkGreen) },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    CopaItem("Oro", copasOro.toString(), Color(0xFFFFD700))
                    CopaItem("Plata", copasPlata.toString(), Color(0xFFC0C0C0))
                    CopaItem("Bronce", copasBronce.toString(), Color(0xFFCD7F32))
                }
                Spacer(modifier = Modifier.height(20.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FBF9)), shape = RoundedCornerShape(16.dp), border = BorderStroke(1.dp, MainGreen)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Estrellas Totales: ${viewModel.totalEstrellas} ⭐", fontWeight = FontWeight.Bold)
                        Text("Puntos Totales: ${viewModel.totalPuntos} 🏆", fontWeight = FontWeight.Bold)
                    }
                }
            }
        },
        confirmButton = { Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) { Text("OK", color = White) } }
    )
}

@Composable
fun CopaItem(tipo: String, cantidad: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(color = color.copy(0.1f), shape = CircleShape, modifier = Modifier.size(60.dp)) {
            Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.EmojiEvents, null, tint = color, modifier = Modifier.size(35.dp)) }
        }
        Text(tipo, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        Text(cantidad, fontWeight = FontWeight.Black, fontSize = 18.sp, color = DarkGreen)
    }
}

@Composable
fun ModalFAQ(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    var satisfaction by remember { mutableFloatStateOf(10f) }
    var question by remember { mutableStateOf("") }
    var showHelp by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Row(verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.LiveHelp, null, tint = MainGreen); Spacer(modifier = Modifier.width(10.dp)); Text("Ayuda y Soporte", fontWeight = FontWeight.Black, color = DarkGreen) } },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Button(onClick = { showHelp = true }, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2)), shape = RoundedCornerShape(12.dp)) {
                    Icon(Icons.Default.Lightbulb, null, tint = White); Spacer(modifier = Modifier.width(10.dp)); Text("MANUAL DE JUEGO", fontWeight = FontWeight.Black)
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text("Califica la Aplicación:", fontWeight = FontWeight.Bold, color = Color.Black)
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp), horizontalArrangement = Arrangement.Center) {
                    repeat(10) { i ->
                        Icon(if (i < satisfaction.toInt()) Icons.Default.Star else Icons.Default.StarBorder, null, tint = if (i < satisfaction.toInt()) AccentYellow else Color.Gray, modifier = Modifier.size(24.dp).clickable { satisfaction = (i+1).toFloat() })
                    }
                }
                Text("Puntaje: ${satisfaction.toInt()}/10", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth(), fontWeight = FontWeight.Black, color = MainGreen)
                Spacer(modifier = Modifier.height(15.dp))
                OutlinedTextField(
                    value = question, 
                    onValueChange = { question = it }, 
                    placeholder = { Text("¿Tienes alguna consulta?") }, 
                    modifier = Modifier.fillMaxWidth(), 
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black),
                    shape = RoundedCornerShape(16.dp)
                )
                Button(onClick = { if(question.isNotBlank()) { viewModel.enviarPreguntaFAQ(question, satisfaction.toInt()) {}; question = "" } }, modifier = Modifier.padding(top = 10.dp).fillMaxWidth().height(50.dp), shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) {
                    Text("ENVIAR COMENTARIO", fontWeight = FontWeight.Black, color = White)
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("CERRAR", color = Color.Gray, fontWeight = FontWeight.Bold) } }
    )
    if (showHelp) DialogoInstrucciones { showHelp = false }
}

@Composable
fun DialogoInstrucciones(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Text("Manual del Estudiante", fontWeight = FontWeight.Black, color = Color(0xFF1976D2)) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                InstruccionItemEst("🎯 Selección", "Elige un curso y el nivel de dificultad.")
                InstruccionItemEst("⭐ Estrellas", "Responde correctamente para ganar hasta 3 estrellas.")
                InstruccionItemEst("🏆 Copas", "Al completar niveles con éxito, obtendrás copas en tu perfil.")
                InstruccionItemEst("📋 Asistencia", "No olvides marcar tu asistencia diaria.")
            }
        },
        confirmButton = { Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) { Text("¡ENTENDIDO!", color = White) } }
    )
}

@Composable
fun InstruccionItemEst(titulo: String, desc: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(titulo, fontWeight = FontWeight.Black, color = Color.Black, fontSize = 15.sp)
        Text(desc, color = Color.DarkGray, fontSize = 13.sp)
    }
}

@Composable
fun ModalEditarPerfil(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    var nombres by remember { mutableStateOf(viewModel.nombreCompleto.split(" ").getOrNull(0) ?: "") }
    var apellidos by remember { mutableStateOf(viewModel.nombreCompleto.split(" ").getOrNull(1) ?: "") }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Text("Información Personal", fontWeight = FontWeight.Black) },
        text = {
            Column {
                Text("Correo Institucional:", fontSize = 12.sp, color = GrayText)
                Text(viewModel.email, fontWeight = FontWeight.Bold, color = MainGreen)
                Spacer(modifier = Modifier.height(15.dp))
                OutlinedTextField(value = nombres, onValueChange = { nombres = it }, label = { Text("Nombres") }, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(value = apellidos, onValueChange = { apellidos = it }, label = { Text("Apellidos") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = { Button(onClick = { viewModel.editarPerfil(nombres, apellidos) { onDismiss() } }) { Text("GUARDAR") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("CANCELAR", color = Color.Red) } }
    )
}

@Composable
fun ProfileMenuItem(titulo: String, subtitulo: String, icono: ImageVector, color: Color, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { onClick() }, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = White), border = BorderStroke(1.dp, Color.LightGray.copy(0.3f))) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = color.copy(0.1f), shape = RoundedCornerShape(12.dp), modifier = Modifier.size(48.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(icono, null, tint = color, modifier = Modifier.size(24.dp)) }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(titulo, fontWeight = FontWeight.Black, color = Color.Black, fontSize = 15.sp)
                Text(subtitulo, color = GrayText, fontSize = 11.sp)
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, null, tint = Color.LightGray, modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
fun BannerBienvenidaMejorado(nombre: String) {
    Card(shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
        Box(modifier = Modifier.background(Brush.horizontalGradient(listOf(MainGreen, DarkGreen))).padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("¡Hola, $nombre! 🎓", color = White, fontSize = 24.sp, fontWeight = FontWeight.Black)
                    Text("¡Supera tus retos de hoy!", color = White.copy(0.85f), fontSize = 14.sp)
                }
                Text("🚀", fontSize = 35.sp)
            }
        }
    }
}

@Composable
fun BarraNavegacionEstudiante(selectedTab: Int, onTabSelected: (Int) -> Unit, notifCount: Int) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .shadow(15.dp, RoundedCornerShape(28.dp)), 
        shape = RoundedCornerShape(28.dp), 
        color = Color(0xFFF0F5F2),
        border = BorderStroke(1.dp, MainGreen.copy(0.1f))
    ) {
        NavigationBar(
            containerColor = Color.Transparent, 
            tonalElevation = 0.dp, 
            modifier = Modifier.height(65.dp), 
            windowInsets = WindowInsets(0, 0, 0, 0)
        ) {
            val items = listOf("Inicio" to Icons.Default.Home, "Mapa" to Icons.Default.Map, "Avisos" to Icons.Default.Notifications, "Perfil" to Icons.Default.Person)
            items.forEachIndexed { index, (label, icon) ->
                NavigationBarItem(
                    selected = selectedTab == index,
                    onClick = { onTabSelected(index) },
                    icon = {
                        Box(contentAlignment = Alignment.Center) {
                            if (index == 2 && notifCount > 0) {
                                BadgedBox(badge = { Badge(containerColor = Color.Red, modifier = Modifier.offset(x = (-2).dp, y = 2.dp)) { Text(notifCount.toString(), color = White, fontSize = 8.sp) } }) { 
                                    Icon(icon, null, modifier = Modifier.size(22.dp)) 
                                }
                            } else {
                                Icon(icon, null, modifier = Modifier.size(22.dp))
                            }
                        }
                    },
                    label = { Text(text = label, fontWeight = if(selectedTab == index) FontWeight.Black else FontWeight.Medium, fontSize = 9.sp) },
                    alwaysShowLabel = true,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MainGreen, 
                        selectedTextColor = MainGreen, 
                        unselectedIconColor = MainGreen.copy(0.35f), 
                        unselectedTextColor = MainGreen.copy(0.35f), 
                        indicatorColor = MainGreen.copy(0.12f)
                    )
                )
            }
        }
    }
}
