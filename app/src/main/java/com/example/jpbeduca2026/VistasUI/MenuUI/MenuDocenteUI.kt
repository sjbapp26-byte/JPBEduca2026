package com.example.jpbeduca2026.VistasUI.MenuUI

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Modelo.*
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun MenuDocenteUI(viewModel: AuthViewModel, onLogout: () -> Unit) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var mostrarDialogoAsignacion by remember { mutableStateOf(false) }
    var mostrarPerfilEdit by remember { mutableStateOf(false) }
    var mostrarSeguridad by remember { mutableStateOf(false) }
    var mostrarReportes by remember { mutableStateOf(false) }
    var mostrarCalendario by remember { mutableStateOf(false) }
    var mostrarListaAlumnos by remember { mutableStateOf(false) }
    var mostrarAsistencia by remember { mutableStateOf(false) }
    var mostrarMisRetos by remember { mutableStateOf(false) }
    var mostrarCopas by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            BarraNavegacionDocente(
                selectedTab = selectedTab,
                onTabSelected = { 
                    selectedTab = it
                    if (it == 2) viewModel.marcarNotificacionesLeidas()
                },
                notifCount = viewModel.countNotificacionesLeidas
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(top = paddingValues.calculateTopPadding()).background(Color(0xFFF1F4F2))) {
            Column(modifier = Modifier.fillMaxSize()) {
                if (selectedTab != 1) HeaderDocenteMejorado(viewModel, onSettingsClick = { selectedTab = 3 })
                AnimatedContent(targetState = selectedTab, transitionSpec = { fadeIn() togetherWith fadeOut() }, label = "") { tab ->
                    when (tab) {
                        0 -> PantallaInicioDocente(
                            viewModel = viewModel, 
                            onCrearActividad = { mostrarDialogoAsignacion = true }, 
                            onVerAsistencia = { mostrarAsistencia = true },
                            onVerAlumnos = { mostrarListaAlumnos = true },
                            onVerMisRetos = { mostrarMisRetos = true },
                            onVerCopas = { mostrarCopas = true }
                        )
                        1 -> com.example.jpbeduca2026.mapas.MapasUI(onBack = { selectedTab = 0 }, bottomPadding = paddingValues.calculateBottomPadding())
                        2 -> PantallaAvisosDocente(viewModel)
                        3 -> PantallaPerfilDocente(
                            viewModel = viewModel, 
                            onLogout = onLogout, 
                            onEditarPerfil = { mostrarPerfilEdit = true }, 
                            onSeguridad = { mostrarSeguridad = true }, 
                            onReportes = { mostrarReportes = true }, 
                            onCalendario = { mostrarCalendario = true }, 
                            onListaAlumnos = { mostrarListaAlumnos = true }, 
                            onVerMapa = { selectedTab = 1 }
                        )
                    }
                }
            }
        }
        if (mostrarDialogoAsignacion) DialogoAsignarActividad(viewModel) { mostrarDialogoAsignacion = false }
        if (mostrarPerfilEdit) DialogoEditarPerfilDocente(viewModel) { mostrarPerfilEdit = false }
        if (mostrarSeguridad) DialogoSeguridadDocente(viewModel) { mostrarSeguridad = false }
        if (mostrarListaAlumnos) DialogoListaAlumnos(viewModel) { mostrarListaAlumnos = false }
        if (mostrarReportes) DialogoReportesAvance(viewModel) { mostrarReportes = false }
        if (mostrarCalendario) DialogoCalendarioRetos2026(viewModel) { mostrarCalendario = false }
        if (mostrarAsistencia) DialogoListaAsistencia(viewModel) { mostrarAsistencia = false }
        if (mostrarMisRetos) DialogoMisRetosDejados(viewModel) { mostrarMisRetos = false }
        if (mostrarCopas) DialogoDetalleCopasDocente(viewModel) { mostrarCopas = false }
    }
}

@Composable
fun HeaderDocenteMejorado(viewModel: AuthViewModel, onSettingsClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth().background(brush = Brush.verticalGradient(listOf(DarkGreen, MainGreen)), shape = RoundedCornerShape(bottomStart = 35.dp, bottomEnd = 35.dp)).padding(top = 45.dp, start = 24.dp, end = 24.dp, bottom = 30.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(75.dp).border(3.dp, AccentYellow, CircleShape).clip(CircleShape).background(White), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.School, null, tint = MainGreen, modifier = Modifier.size(45.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.padding(top = 10.dp)) { // "Mas abajito"
                Text(text = "DOCENTE:", color = White.copy(alpha = 0.8f), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text(text = viewModel.nombreCompleto.uppercase(), color = White, fontSize = 18.sp, fontWeight = FontWeight.Black)
                Text(text = "I.E.E JOSÉ PARDO Y BARREDA • ${viewModel.grado} \"${viewModel.seccion}\"", color = White.copy(alpha = 0.9f), fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.weight(1f))
            // Boton de ajustes rediseñado con mas aire
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(White.copy(alpha = 0.2f))
                    .border(2.dp, White.copy(alpha = 0.4f), CircleShape)
                    .clickable { onSettingsClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Settings, 
                    contentDescription = null, 
                    tint = White, 
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    }
}

@Composable
fun PantallaInicioDocente(viewModel: AuthViewModel, onCrearActividad: () -> Unit, onVerAsistencia: () -> Unit, onVerAlumnos: () -> Unit, onVerMisRetos: () -> Unit, onVerCopas: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("📊 Dashboard Académico", fontWeight = FontWeight.Black, fontSize = 24.sp, color = Color.Black)
        Text("Curso a Cargo: ${viewModel.asignaturaDocente}", fontSize = 15.sp, color = MainGreen, fontWeight = FontWeight.ExtraBold)
        
        Spacer(modifier = Modifier.height(25.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            BotonInicioPro("VER ASISTENCIA", Icons.Default.FactCheck, Color.White, DarkGreen, true, modifier = Modifier.weight(1f)) { viewModel.cargarAsistenciaDocente(); onVerAsistencia() }
            BotonInicioPro("CREAR RETO", Icons.Default.AddCircle, Color(0xFFFF9800), Color.White, false, modifier = Modifier.weight(1.2f)) { onCrearActividad() }
        }

        Spacer(modifier = Modifier.height(15.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CardEstadisticaMini("Total Alumnos", "${viewModel.estudiantesSeccion.size}", Icons.Default.Groups, MainGreen, Modifier.weight(1f), onClick = onVerAlumnos)
            CardEstadisticaMini("Rendimiento Aula", "Copas 🏆", Icons.Default.EmojiEvents, AccentYellow, Modifier.weight(1f), onClick = onVerCopas)
            CardEstadisticaMini("Retos Dejados", "${viewModel.misAsignacionesDocente.size}", Icons.Default.Assignment, DarkGreen, Modifier.weight(1f), onClick = onVerMisRetos)
        }

        Spacer(modifier = Modifier.height(24.dp))
        
        // Tabla de Frecuencia Desempeño
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = White), elevation = CardDefaults.cardElevation(6.dp), border = BorderStroke(1.dp, MainGreen.copy(0.1f))) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("📈 Desempeño por Niveles (%)", fontWeight = FontWeight.Black, color = Color.Black, fontSize = 17.sp)
                Spacer(modifier = Modifier.height(15.dp))
                val total = viewModel.estudiantesSeccion.size.coerceAtLeast(1)
                val b = viewModel.estudiantesSeccion.count { it.nivelActual == "Básico" }
                val i = viewModel.estudiantesSeccion.count { it.nivelActual == "Intermedio" }
                val a = viewModel.estudiantesSeccion.count { it.nivelActual == "Avanzado" }
                
                FilaTablaFrecuencia("Básico", b, (b*100/total), AccentYellow)
                FilaTablaFrecuencia("Intermedio", i, (i*100/total), MainGreen)
                FilaTablaFrecuencia("Avanzado", a, (a*100/total), DarkGreen)
                
                Spacer(modifier = Modifier.height(15.dp))
                LinearProgressIndicator(progress = { (a+i).toFloat()/total }, modifier = Modifier.fillMaxWidth().height(10.dp).clip(CircleShape), color = MainGreen, trackColor = AccentYellow.copy(0.2f))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        
        Text("🏆 Ranking de Alumnos (Top 5)", fontWeight = FontWeight.Black, color = Color.Black, fontSize = 19.sp)
        Spacer(modifier = Modifier.height(12.dp))
        
        val destacados = viewModel.estudiantesSeccion.sortedByDescending { viewModel.statsAlumnosCurso[it.uid]?.first ?: 0 }.take(5)
        
        destacados.forEachIndexed { index, est ->
            val pts = viewModel.statsAlumnosCurso[est.uid]?.first ?: 0
            val estrs = viewModel.statsAlumnosCurso[est.uid]?.second ?: 0
            ItemRankingDocente(index + 1, est, pts, estrs)
            Spacer(modifier = Modifier.height(10.dp))
        }
        
        Spacer(modifier = Modifier.height(100.dp)) // Espacio extra para scroll total
    }
}

@Composable
fun CardEstadisticaMini(title: String, value: String, icon: ImageVector, color: Color, modifier: Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.height(110.dp).clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(3.dp),
        border = BorderStroke(1.dp, color.copy(0.3f))
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Icon(icon, null, tint = color, modifier = Modifier.size(28.dp))
            Text(value, fontWeight = FontWeight.Black, fontSize = 20.sp, color = Color.Black)
            Text(title, fontSize = 9.sp, fontWeight = FontWeight.Black, color = Color.Gray, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun FilaTablaFrecuencia(label: String, cant: Int, perc: Int, color: Color) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(14.dp).clip(CircleShape).background(color))
        Spacer(modifier = Modifier.width(12.dp))
        Text(label, modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 14.sp)
        Text("$cant alumnos", modifier = Modifier.width(90.dp), textAlign = TextAlign.End, fontWeight = FontWeight.Medium, color = Color.DarkGray)
        Text("$perc%", modifier = Modifier.width(60.dp), textAlign = TextAlign.End, fontWeight = FontWeight.Black, color = color, fontSize = 15.sp)
    }
}

@Composable
fun ItemRankingDocente(pos: Int, est: Estudiante, pts: Int, stars: Int) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = White), elevation = CardDefaults.cardElevation(2.dp), border = BorderStroke(1.dp, if(pos==1) MainGreen else Color.LightGray.copy(0.3f))) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(shape = CircleShape, color = if(pos==1) MainGreen else Color(0xFFF5F5F5), modifier = Modifier.size(40.dp)) {
                Box(contentAlignment = Alignment.Center) { Text("#$pos", fontWeight = FontWeight.Black, color = if(pos==1) White else Color.Black) }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("${est.apellidos}, ${est.nombres}", fontWeight = FontWeight.Black, color = Color.Black, fontSize = 15.sp)
                Text("Nivel: ${est.nivelActual}", fontSize = 12.sp, color = MainGreen, fontWeight = FontWeight.Bold)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("$pts Pts", fontWeight = FontWeight.Black, color = Color.Black, fontSize = 16.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, null, tint = AccentYellow, modifier = Modifier.size(14.dp))
                    Text("$stars Estrellas", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
fun BotonInicioPro(text: String, icon: ImageVector, bgColor: Color, contentColor: Color, border: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.height(65.dp).shadow(8.dp, RoundedCornerShape(22.dp)),
        shape = RoundedCornerShape(22.dp),
        colors = ButtonDefaults.buttonColors(containerColor = bgColor),
        border = if(border) BorderStroke(2.dp, DarkGreen) else null,
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        Icon(icon, null, tint = contentColor, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text(text, color = contentColor, fontWeight = FontWeight.Black, fontSize = 12.sp, textAlign = TextAlign.Center)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialogoAsignarActividad(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    var objetivo by remember { mutableStateOf("") }
    var paraTodos by remember { mutableStateOf(true) }
    var puntaje by remember { mutableStateOf("100") }
    var estrellas by remember { mutableStateOf("3") }
    var juego by remember { mutableStateOf("Quiz") }
    var dificultad by remember { mutableStateOf("Básico") }
    var isLoading by remember { mutableStateOf(false) }

    val curso = viewModel.asignaturaDocente.lowercase()
    val juegos = when {
        curso.contains("comunicación") || curso.contains("comunicacion") -> listOf("Quiz Lectura", "Pupiletras", "Sopa de Letras", "Crucigrama", "Comprensión")
        curso.contains("ciencia") -> listOf("Quiz Científico", "Clasificación", "Ciclos de Vida", "Experimentos", "Memoria Ciencia")
        curso.contains("arte") -> listOf("Dibujo Libre", "Quiz de Arte", "Colores y Formas", "Creatividad", "Pintura Digital")
        curso.contains("religión") || curso.contains("religion") -> listOf("Quiz Bíblico", "Valores", "Historias", "Sopa de Letras", "Reflexión")
        curso.contains("inglés") || curso.contains("ingles") -> listOf("Vocabulary Quiz", "Spelling", "Word Memory", "Grammar", "Listening")
        curso.contains("matemática") || curso.contains("matematica") -> listOf("Quiz Matemático", "Sudoku", "Ajedrez", "Operaciones Rápidas", "Lógica")
        else -> listOf("Quiz General", "Memoria", "Sudoku", "Ajedrez", "Laberinto", "Pupiletras")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { 
            Column {
                Text("Diseñar Nuevo Reto", fontWeight = FontWeight.Black, color = Color.Black, fontSize = 22.sp)
                Text("Curso: ${viewModel.asignaturaDocente}", fontSize = 14.sp, color = MainGreen, fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = MainGreen.copy(alpha = 0.05f)),
                    shape = RoundedCornerShape(15.dp),
                    border = BorderStroke(1.dp, MainGreen.copy(0.2f))
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(8.dp)) {
                        Checkbox(checked = paraTodos, onCheckedChange = { paraTodos = it }, colors = CheckboxDefaults.colors(checkedColor = MainGreen))
                        Text("Asignar a toda la sección", fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 14.sp)
                    }
                }

                if (!paraTodos) {
                    var expandedEst by remember { mutableStateOf(false) }
                    Box {
                        OutlinedTextField(
                            value = if(objetivo.isEmpty()) "Seleccionar Estudiante" else objetivo, 
                            onValueChange = {}, 
                            label = { Text("Para quién es el reto?") }, 
                            modifier = Modifier.fillMaxWidth(), 
                            readOnly = true, 
                            trailingIcon = { Icon(Icons.Default.ArrowDropDown, null, Modifier.clickable { expandedEst = true }) }, 
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Gray)
                        )
                        DropdownMenu(expanded = expandedEst, onDismissRequest = { expandedEst = false }, modifier = Modifier.background(White).fillMaxWidth(0.8f)) {
                            viewModel.estudiantesSeccion.forEach { e ->
                                DropdownMenuItem(text = { Text("${e.apellidos}, ${e.nombres}", color = Color.Black, fontWeight = FontWeight.Medium) }, onClick = { objetivo = "${e.nombres} ${e.apellidos}"; expandedEst = false })
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(15.dp))
                Text("Configuración de la Actividad:", fontWeight = FontWeight.Black, color = DarkGreen, fontSize = 15.sp)
                
                var expandedJuego by remember { mutableStateOf(false) }
                Box(modifier = Modifier.padding(top = 8.dp)) {
                    OutlinedTextField(
                        value = juego, 
                        onValueChange = {}, 
                        label = { Text("Tipo de Juego / Actividad") }, 
                        modifier = Modifier.fillMaxWidth(), 
                        readOnly = true, 
                        trailingIcon = { Icon(Icons.Default.ArrowDropDown, null, modifier = Modifier.clickable { expandedJuego = true }) }, 
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Gray)
                    )
                    DropdownMenu(expanded = expandedJuego, onDismissRequest = { expandedJuego = false }, modifier = Modifier.background(White).fillMaxWidth(0.8f)) {
                        juegos.forEach { j -> DropdownMenuItem(text = { Text(j, color = Color.Black) }, onClick = { juego = j; expandedJuego = false }) }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth().padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = puntaje, 
                        onValueChange = { if(it.all { c -> c.isDigit() }) puntaje = it }, 
                        label = { Text("Meta Puntos") }, 
                        modifier = Modifier.weight(1f), 
                        leadingIcon = { Icon(Icons.Default.EmojiEvents, null, tint = AccentYellow, modifier = Modifier.size(18.dp)) },
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Gray)
                    )
                    OutlinedTextField(
                        value = estrellas, 
                        onValueChange = { if(it.all { c -> c.isDigit() }) estrellas = it }, 
                        label = { Text("Estrellas") }, 
                        modifier = Modifier.weight(1f), 
                        leadingIcon = { Icon(Icons.Default.Star, null, tint = AccentYellow, modifier = Modifier.size(18.dp)) },
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Gray)
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))
                Text("Nivel de Dificultad:", fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 14.sp)
                Row(modifier = Modifier.fillMaxWidth().padding(top = 5.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Básico", "Intermedio", "Avanzado").forEach { d ->
                        FilterChip(
                            selected = dificultad == d, 
                            onClick = { dificultad = d }, 
                            label = { Text(d, fontSize = 11.sp) },
                            modifier = Modifier.weight(1f),
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = MainGreen, selectedLabelColor = White, containerColor = Color.Transparent, labelColor = Color.Gray)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    isLoading = true
                    val asig = Asignacion(docenteId = viewModel.currentUid, estudianteNombre = if(paraTodos) "Todos" else objetivo, curso = viewModel.asignaturaDocente, puntajeObjetivo = puntaje.toIntOrNull() ?: 0, estrellasObjetivo = estrellas.toIntOrNull() ?: 0, juegoTipo = juego, nivelRequerido = dificultad)
                    viewModel.crearAsignacionPro(asig, paraTodos) { isLoading = false; onDismiss() }
                }, 
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MainGreen)
            ) {
                if (isLoading) CircularProgressIndicator(modifier = Modifier.size(24.dp), color = White) 
                else {
                    Icon(Icons.AutoMirrored.Filled.Send, null, tint = White, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("PUBLICAR RETO AHORA", color = White, fontWeight = FontWeight.Black, fontSize = 14.sp)
                }
            }
        }
    )
}

@Composable
fun DialogoCalendarioRetos2026(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    var mesActual by remember { mutableIntStateOf(Calendar.getInstance().get(Calendar.MONTH)) }
    val nombresMeses = listOf("Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre")
    var mostrarEvento by remember { mutableStateOf(false) }
    var fechaSeleccionada by remember { mutableStateOf("") }

    // Configuración para el año 2026
    val calendar = Calendar.getInstance()
    calendar.set(Calendar.YEAR, 2026)
    calendar.set(Calendar.MONTH, mesActual)
    calendar.set(Calendar.DAY_OF_MONTH, 1)
    
    val primerDiaSemana = calendar.get(Calendar.DAY_OF_WEEK) // 1=Dom, 2=Lun, ...
    val diasEnMes = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
    
    // Ajuste para que Lunes sea el primer día (opcional, pero común en muchos lugares)
    // El usuario pidió: "salga los dias de la semana", la imagen muestra Dom como primero.
    // Usaremos Dom como primero según la imagen.
    val offset = primerDiaSemana - 1

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { 
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { if(mesActual > 0) mesActual-- }) { Icon(Icons.Default.ChevronLeft, null, tint = MainGreen) }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(nombresMeses[mesActual], fontWeight = FontWeight.Black, color = Color.Black, fontSize = 22.sp)
                    Text("2026", fontWeight = FontWeight.Medium, color = MainGreen, fontSize = 14.sp)
                }
                IconButton(onClick = { if(mesActual < 11) mesActual++ }) { Icon(Icons.Default.ChevronRight, null, tint = MainGreen) }
            }
        },
        text = {
            Column(modifier = Modifier.fillMaxWidth().height(480.dp)) {
                // Cabecera días de la semana
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    listOf("Dom", "Lun", "Mar", "Mié", "Jue", "Vie", "Sáb").forEach { d -> 
                        Text(d, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = if(d == "Dom") Color.Red else MainGreen, modifier = Modifier.weight(1f), textAlign = TextAlign.Center) 
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                
                val diasAnteriores = if (offset > 0) (1..offset).map { -1 } else emptyList()
                val diasMes = (1..diasEnMes).toList()
                val diasPosteriores = (1..(42 - diasMes.size - offset)).map { -1 }
                val todasLasCeldas = diasAnteriores + diasMes + diasPosteriores

                Column {
                    todasLasCeldas.chunked(7).forEach { semana ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                            semana.forEach { dia ->
                                if (dia != -1) {
                                    val key = "$dia/${mesActual+1}/2026"
                                    val tieneAct = viewModel.retosCalendario.containsKey(key)
                                    Box(
                                        modifier = Modifier.weight(1f).aspectRatio(1f).padding(2.dp).clip(RoundedCornerShape(8.dp))
                                            .background(if(tieneAct) MainGreen.copy(0.15f) else Color.Transparent)
                                            .border(1.dp, if(tieneAct) MainGreen else Color.LightGray.copy(0.3f), RoundedCornerShape(8.dp))
                                            .clickable { fechaSeleccionada = key; mostrarEvento = true },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text("$dia", fontWeight = if(tieneAct) FontWeight.Black else FontWeight.Medium, color = Color.Black, fontSize = 14.sp)
                                            if(tieneAct) {
                                                Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(MainGreen))
                                            }
                                        }
                                    }
                                } else {
                                    Spacer(modifier = Modifier.weight(1f).aspectRatio(1f).padding(2.dp))
                                }
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(15.dp))
                if (viewModel.retosCalendario.any { it.key.endsWith("/${mesActual+1}/2026") }) {
                    Text("Actividades del mes:", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.DarkGray)
                    val retosDelMes = viewModel.retosCalendario.filter { it.key.endsWith("/${mesActual+1}/2026") }
                    LazyColumn(modifier = Modifier.height(100.dp)) {
                        items(retosDelMes.toList()) { (fecha, act) ->
                            Text("• $fecha: $act", fontSize = 11.sp, color = Color.Gray)
                        }
                    }
                } else {
                    Text("No hay retos programados para este mes.", fontSize = 12.sp, color = Color.Gray, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                }
            }
        },
        confirmButton = { Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = Color.Black), shape = RoundedCornerShape(10.dp)) { Text("CERRAR", color = White, fontWeight = FontWeight.Bold) } }
    )

    if (mostrarEvento) {
        var actDesc by remember { mutableStateOf(viewModel.retosCalendario[fechaSeleccionada] ?: "") }
        AlertDialog(
            onDismissRequest = { mostrarEvento = false },
            containerColor = White,
            title = { Text("Reto: $fechaSeleccionada", fontWeight = FontWeight.Black, color = Color.Black) },
            text = { 
                Column {
                    Text("Escribe el reto o actividad para este día:", color = Color.DarkGray, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = actDesc, 
                        onValueChange = { actDesc = it }, 
                        placeholder = { Text("Ej: Examen de Matemática", fontSize = 13.sp) }, 
                        modifier = Modifier.fillMaxWidth(), 
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Black)
                    ) 
                }
            },
            confirmButton = { 
                Button(onClick = { viewModel.guardarRetoCalendario(fechaSeleccionada, actDesc); mostrarEvento = false }, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) { 
                    Text("GUARDAR RETO", color = White) 
                } 
            },
            dismissButton = { 
                TextButton(onClick = { mostrarEvento = false }) { Text("CANCELAR", color = Color.Red) } 
            }
        )
    }
}

@Composable
fun DialogoDetalleCopasDocente(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.EmojiEvents, null, tint = AccentYellow, modifier = Modifier.size(30.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text("Logros y Trofeos", fontWeight = FontWeight.Black, color = Color.Black)
            }
        },
        text = {
            Column(modifier = Modifier.height(450.dp)) {
                Text("Trofeos obtenidos en ${viewModel.asignaturaDocente}", fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(10.dp))
                
                if (viewModel.logrosAlumnosCurso.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Aún no hay trofeos registrados para este curso.", color = Color.Gray, textAlign = TextAlign.Center)
                    }
                } else {
                    LazyColumn {
                        items(viewModel.logrosAlumnosCurso.sortedByDescending { it.fecha }) { logro ->
                            val estudiante = viewModel.estudiantesSeccion.find { it.uid == logro.estudianteUid }
                            val nombreEst = if (estudiante != null) "${estudiante.apellidos}, ${estudiante.nombres}" else "Estudiante Desconocido"
                            
                            val colorCopa = when(logro.copa) {
                                "Oro" -> Color(0xFFFFD700)
                                "Plata" -> Color(0xFFC0C0C0)
                                "Bronce" -> Color(0xFFCD7F32)
                                else -> AccentYellow
                            }

                            Card(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                                colors = CardDefaults.cardColors(containerColor = White),
                                border = BorderStroke(1.dp, colorCopa.copy(0.3f)),
                                elevation = CardDefaults.cardElevation(2.dp)
                            ) {
                                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.EmojiEvents, null, tint = colorCopa, modifier = Modifier.size(35.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(nombreEst, fontWeight = FontWeight.Black, fontSize = 14.sp, color = Color.Black)
                                        Text(logro.nombreLogro, fontSize = 12.sp, color = MainGreen, fontWeight = FontWeight.Bold)
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.Schedule, null, tint = Color.LightGray, modifier = Modifier.size(12.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(sdf.format(Date(logro.fecha)), fontSize = 10.sp, color = Color.Gray)
                                        }
                                    }
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(logro.copa.uppercase(), fontWeight = FontWeight.Black, color = colorCopa, fontSize = 12.sp)
                                        Text("${logro.estrellas} ⭐", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = AccentYellow)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = MainGreen), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                Text("CERRAR", color = White, fontWeight = FontWeight.Black)
            }
        }
    )
}

@Composable
fun DialogoListaAsistencia(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { 
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.FactCheck, null, tint = DarkGreen)
                Spacer(modifier = Modifier.width(10.dp))
                Text("Asistencia de Hoy", fontWeight = FontWeight.Black, color = DarkGreen) 
            }
        },
        text = {
            Column(modifier = Modifier.height(400.dp)) {
                Text("Lista de alumnos que marcaron ingreso hoy:", fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(bottom = 10.dp))
                if (viewModel.asistenciaHoy.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Nadie ha marcado asistencia aún.", color = Color.Gray, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                    }
                } else {
                    LazyColumn {
                        items(viewModel.asistenciaHoy) { asis ->
                            Row(modifier = Modifier.padding(vertical = 12.dp, horizontal = 4.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Surface(shape = CircleShape, color = MainGreen.copy(0.1f), modifier = Modifier.size(40.dp)) {
                                    Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.Check, null, tint = MainGreen, modifier = Modifier.size(24.dp)) }
                                }
                                Spacer(modifier = Modifier.width(15.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(asis.estudianteNombre, fontWeight = FontWeight.Black, color = Color.Black, fontSize = 15.sp)
                                    Text(sdf.format(Date(asis.fecha)), fontSize = 11.sp, color = MainGreen, fontWeight = FontWeight.Bold)
                                }
                                Icon(Icons.Default.AccessTime, null, tint = Color.LightGray, modifier = Modifier.size(16.dp))
                            }
                            HorizontalDivider(color = Color.LightGray.copy(0.3f))
                        }
                    }
                }
            }
        },
        confirmButton = { Button(onClick = onDismiss, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = MainGreen), shape = RoundedCornerShape(12.dp)) { Text("ENTENDIDO", color = White, fontWeight = FontWeight.Black) } }
    )
}

@Composable
fun DialogoMisRetosDejados(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Text("Mis Retos Asignados", fontWeight = FontWeight.Black, color = DarkGreen) },
        text = {
            Column(modifier = Modifier.height(420.dp)) {
                if (viewModel.misAsignacionesDocente.isEmpty()) Text("No has dejado retos aún.", color = Color.Gray, modifier = Modifier.padding(top = 20.dp).fillMaxWidth(), textAlign = TextAlign.Center)
                else {
                    LazyColumn {
                        items(viewModel.misAsignacionesDocente) { asig ->
                            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FBF9)), border = BorderStroke(1.dp, MainGreen.copy(0.2f))) {
                                Column(modifier = Modifier.padding(15.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Assignment, null, tint = MainGreen, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(asig.juegoTipo, fontWeight = FontWeight.Black, color = Color.Black, fontSize = 16.sp)
                                    }
                                    Text("Estudiante: ${asig.estudianteNombre}", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
                                    Row(modifier = Modifier.padding(top = 4.dp)) {
                                        Text("Puntos: ${asig.puntajeObjetivo}", fontSize = 11.sp, color = MainGreen, fontWeight = FontWeight.Black)
                                        Spacer(modifier = Modifier.width(15.dp))
                                        Text("Estrellas: ${asig.estrellasObjetivo} ⭐", fontSize = 11.sp, color = AccentYellow, fontWeight = FontWeight.Black)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = DarkGreen)) { Text("CERRAR LISTA", color = White) } }
    )
}

@Composable
fun PantallaPerfilDocente(viewModel: AuthViewModel, onLogout: () -> Unit, onEditarPerfil: () -> Unit, onSeguridad: () -> Unit, onReportes: () -> Unit, onCalendario: () -> Unit, onListaAlumnos: () -> Unit, onVerMapa: () -> Unit) { 
    var showHelp by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState())) { 
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(32.dp), colors = CardDefaults.cardColors(containerColor = White), elevation = CardDefaults.cardElevation(2.dp)) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(modifier = Modifier.size(95.dp), shape = CircleShape, color = MainGreen.copy(0.1f), border = BorderStroke(2.dp, MainGreen)) {
                    Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.School, null, tint = MainGreen, modifier = Modifier.size(55.dp)) }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(viewModel.nombreCompleto, fontWeight = FontWeight.Black, fontSize = 22.sp, color = Color.Black)
                Text(viewModel.email, fontSize = 14.sp, color = MainGreen, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(20.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    MiniStatPerfilDocente("${viewModel.estudiantesSeccion.size}", "Alumnos", Icons.Default.Groups, MainGreen)
                    MiniStatPerfilDocente("${viewModel.misAsignacionesDocente.size}", "Retos", Icons.Default.Task, DarkGreen)
                }
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
        Text("⚙️ CONFIGURACIÓN Y PRIVACIDAD", fontSize = 13.sp, fontWeight = FontWeight.Black, color = Color.Gray)
        ItemMenuPerfilDocente("Datos Personales", "Nombres, apellidos y correo", Icons.Default.Badge, Color(0xFF1976D2), onEditarPerfil)
        ItemMenuPerfilDocente("Seguridad de Cuenta", "PIN y Contraseña", Icons.Default.Security, Color(0xFFE91E63), onSeguridad)
        ItemMenuPerfilDocente("Gestión de Aula", "Relación de alumnos y retos", Icons.Default.AutoStories, MainGreen, onListaAlumnos)
        ItemMenuPerfilDocente("Calendario Anual 2026", "Programación de actividades", Icons.Default.CalendarMonth, Color(0xFFFF9800), onCalendario)
        ItemMenuPerfilDocente("Reportes de Avance", "Estadísticas de rendimiento", Icons.Default.Assessment, Color(0xFF673AB7), onReportes)
        ItemMenuPerfilDocente("Ayuda y Soporte", "Guía del docente y feedback", Icons.AutoMirrored.Filled.LiveHelp, Color.DarkGray, { showHelp = true })

        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = onLogout, modifier = Modifier.fillMaxWidth().height(65.dp).shadow(10.dp, RoundedCornerShape(22.dp)), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)), shape = RoundedCornerShape(22.dp)) {
            Text("CERRAR SESIÓN", fontWeight = FontWeight.Black, fontSize = 16.sp, color = White)
        }
        Spacer(modifier = Modifier.height(100.dp))
    } 
    if (showHelp) ModalFAQDocente(viewModel) { showHelp = false }
}

@Composable
fun MiniStatPerfilDocente(value: String, label: String, icon: ImageVector, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, null, tint = color, modifier = Modifier.size(24.dp))
        Text(value, fontWeight = FontWeight.Black, fontSize = 20.sp, color = Color.Black)
        Text(label.uppercase(), fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
    }
}

@Composable
fun ItemMenuPerfilDocente(title: String, subtitle: String, icon: ImageVector, color: Color, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { onClick() }, shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = White), border = BorderStroke(1.dp, Color.LightGray.copy(0.3f))) {
        Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = color.copy(0.1f), shape = RoundedCornerShape(14.dp), modifier = Modifier.size(52.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(icon, null, tint = color, modifier = Modifier.size(28.dp)) }
            }
            Spacer(modifier = Modifier.width(18.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Black, color = Color.Black, fontSize = 16.sp)
                Text(subtitle, color = Color.Gray, fontSize = 12.sp)
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, null, tint = Color.LightGray, modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
fun DialogoEditarPerfilDocente(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    var nombres by remember { mutableStateOf(viewModel.docenteNombres) }
    var apellidos by remember { mutableStateOf(viewModel.docenteApellidos) }
    var correo by remember { mutableStateOf(viewModel.docenteEmailInst) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Text("Información Personal", fontWeight = FontWeight.Black, color = Color.Black) },
        text = {
            Column {
                OutlinedTextField(value = nombres, onValueChange = { nombres = it }, label = { Text("Nombres") }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Black))
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(value = apellidos, onValueChange = { apellidos = it }, label = { Text("Apellidos") }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Black))
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(value = correo, onValueChange = { correo = it }, label = { Text("Correo Institucional") }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Black))
            }
        },
        confirmButton = { Button(onClick = { viewModel.editarPerfilDocente(nombres, apellidos, correo) { onDismiss() } }, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) { Text("GUARDAR DATOS", color = White) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("CANCELAR", color = Color.Red) } }
    )
}

@Composable
fun DialogoSeguridadDocente(viewModel: AuthViewModel, onDismiss: () -> Unit) { 
    var pass by remember { mutableStateOf("") }
    var confPass by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf(viewModel.docentePin) }
    AlertDialog(onDismissRequest = onDismiss, containerColor = White, title = {Text("Seguridad de la Cuenta", fontWeight = FontWeight.Black, color = Color.Black)}, text = {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            Text("Cambiar Contraseña", fontWeight = FontWeight.Bold, color = MainGreen)
            OutlinedTextField(value = pass, onValueChange = { pass = it }, label = {Text("Nueva Contraseña")}, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Black))
            OutlinedTextField(value = confPass, onValueChange = { confPass = it }, label = {Text("Confirmar Contraseña")}, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Black))
            Spacer(modifier = Modifier.height(20.dp))
            Text("PIN de Seguridad (hasta 6 dígitos)", fontWeight = FontWeight.Bold, color = MainGreen)
            OutlinedTextField(value = pin, onValueChange = { if(it.length <= 6 && it.all { it.isDigit() }) pin = it }, label = {Text("Nuevo PIN")}, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Black))
        }
    }, confirmButton = {Button(onClick = { 
        if(pass.isNotEmpty() && pass == confPass) viewModel.actualizarPassword(pass) {}
        viewModel.actualizarPin(pin) { onDismiss() }
    }, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)){Text("ACTUALIZAR", color = White)}}) 
}

@Composable
fun DialogoListaAlumnos(viewModel: AuthViewModel, onDismiss: () -> Unit) { 
    AlertDialog(onDismissRequest = onDismiss, containerColor = White, title = {Text("Nómina de Alumnos", fontWeight = FontWeight.Black, color = Color.Black)}, text = {
        Column(modifier = Modifier.height(450.dp)) {
            Row(modifier = Modifier.fillMaxWidth().background(Color(0xFFF5F5F5)).padding(10.dp)) {
                Text("Alumno", modifier = Modifier.weight(1f), fontWeight = FontWeight.Black, fontSize = 12.sp, color = DarkGreen)
                Text("Pts", modifier = Modifier.width(50.dp), fontWeight = FontWeight.Black, fontSize = 12.sp, textAlign = TextAlign.Center, color = DarkGreen)
                Text("⭐", modifier = Modifier.width(40.dp), fontWeight = FontWeight.Black, fontSize = 12.sp, textAlign = TextAlign.Center, color = DarkGreen)
            }
            LazyColumn { 
                items(viewModel.estudiantesSeccion) { e ->
                    val s = viewModel.statsAlumnosCurso[e.uid] ?: (0 to 0)
                    Row(modifier = Modifier.padding(12.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { 
                        Icon(Icons.Default.Person, null, tint = MainGreen, modifier = Modifier.size(22.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("${e.apellidos}, ${e.nombres}", modifier = Modifier.weight(1f), color = Color.Black, fontSize = 13.sp, fontWeight = FontWeight.Bold) 
                        Text("${s.first}", modifier = Modifier.width(50.dp), textAlign = TextAlign.Center, fontWeight = FontWeight.Black, color = MainGreen, fontSize = 14.sp)
                        Text("${s.second}", modifier = Modifier.width(40.dp), textAlign = TextAlign.Center, fontWeight = FontWeight.Black, color = AccentYellow, fontSize = 14.sp)
                    } 
                    HorizontalDivider(color = Color.LightGray.copy(0.2f))
                } 
            }
        }
    }, confirmButton = {Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)){Text("CERRAR LISTA", color = White)}}) 
}

@Composable
fun DialogoReportesAvance(viewModel: AuthViewModel, onDismiss: () -> Unit) { 
    AlertDialog(onDismissRequest = onDismiss, containerColor = White, title = {Text("Reportes Estadísticos", fontWeight = FontWeight.Black, color = Color.Black)}, text = {
        Column(modifier = Modifier.height(450.dp)) {
            Text("Relación de Rendimiento por Alumno:", fontSize = 13.sp, color = Color.DarkGray, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(15.dp))
            LazyColumn {
                items(viewModel.estudiantesSeccion.sortedByDescending { viewModel.statsAlumnosCurso[it.uid]?.first ?: 0 }) { e ->
                    val pts = (viewModel.statsAlumnosCurso[e.uid]?.first ?: 0)
                    val p = pts.toFloat() / 500f
                    Column(modifier = Modifier.padding(vertical = 8.dp)) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("${e.apellidos}", fontSize = 12.sp, fontWeight = FontWeight.Black, color = Color.Black)
                            Text("$pts pts (${(p*100).toInt()}%)", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = MainGreen)
                        }
                        Spacer(modifier = Modifier.height(5.dp))
                        LinearProgressIndicator(progress = { p.coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape), color = if(p>0.7) MainGreen else if(p>0.4) AccentYellow else Color.Red, trackColor = Color.LightGray.copy(0.2f))
                    }
                    HorizontalDivider(color = Color.LightGray.copy(0.1f))
                }
            }
        }
    }, confirmButton = {Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)){Text("ENTENDIDO", color = White)}}) 
}

@Composable
fun PantallaAvisosDocente(viewModel: AuthViewModel) { 
    Column(modifier = Modifier.fillMaxSize().padding(20.dp).verticalScroll(rememberScrollState())) {
        Text("Centro de Notificaciones", fontWeight = FontWeight.Black, fontSize = 24.sp, color = DarkGreen)
        Text("Avisos y actividad del sistema", fontSize = 13.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(24.dp))
        
        Text("📢 INSTITUCIONALES", fontWeight = FontWeight.Black, color = Color.Gray, fontSize = 12.sp)
        viewModel.avisosGenerales.forEach { aviso ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), colors = CardDefaults.cardColors(containerColor = White), border = BorderStroke(2.dp, aviso.color.copy(0.4f))) {
                Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Campaign, null, tint = aviso.color, modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.width(15.dp))
                    Text(aviso.mensaje, fontWeight = FontWeight.ExtraBold, color = Color.Black, fontSize = 15.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text("📝 ACTIVIDAD DE MIS RETOS", fontWeight = FontWeight.Black, color = Color.Gray, fontSize = 12.sp)
        if(viewModel.notificaciones.isEmpty()) {
            Box(modifier = Modifier.fillMaxWidth().height(150.dp), contentAlignment = Alignment.Center) {
                Text("No hay actividad reciente en tus retos.", color = Color.LightGray, fontWeight = FontWeight.Bold)
            }
        }
        viewModel.notificaciones.forEach { noti ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = White), elevation = CardDefaults.cardElevation(3.dp), border = BorderStroke(1.dp, MainGreen.copy(0.1f))) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(shape = CircleShape, color = MainGreen.copy(0.1f), modifier = Modifier.size(32.dp)) {
                            Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.Person, null, tint = MainGreen, modifier = Modifier.size(18.dp)) }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(noti.estudianteNombre, fontWeight = FontWeight.Black, color = Color.Black, fontSize = 15.sp)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(noti.mensaje, fontSize = 14.sp, color = Color.DarkGray, fontWeight = FontWeight.Medium)
                    Row(modifier = Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("Juego: ${noti.juegoNombre}", fontSize = 11.sp, color = MainGreen, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(15.dp))
                        Icon(Icons.Default.Star, null, tint = AccentYellow, modifier = Modifier.size(14.dp))
                        Text(" ${noti.puntajeLogrado} pts", fontSize = 11.sp, color = Color.Black, fontWeight = FontWeight.Black)
                    }
                }
            }
        }
    }
}

@Composable
fun ModalFAQDocente(viewModel: AuthViewModel, onDismiss: () -> Unit) {
    var satisfaction by remember { mutableFloatStateOf(10f) }
    var question by remember { mutableStateOf("") }
    var showHelp by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Row(verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.LiveHelp, null, tint = MainGreen); Spacer(modifier = Modifier.width(10.dp)); Text("Ayuda y Soporte Docente", fontWeight = FontWeight.Black, color = DarkGreen) } },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Button(onClick = { showHelp = true }, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2)), shape = RoundedCornerShape(12.dp)) {
                    Icon(Icons.Default.Lightbulb, null, tint = White); Spacer(modifier = Modifier.width(10.dp)); Text("GUÍA DE GESTIÓN", fontWeight = FontWeight.Black)
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text("Califica tu experiencia con el panel:", fontWeight = FontWeight.Bold, color = Color.Black)
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp), horizontalArrangement = Arrangement.Center) {
                    repeat(10) { i -> Icon(if (i < satisfaction.toInt()) Icons.Default.Star else Icons.Default.StarBorder, null, tint = if (i < satisfaction.toInt()) AccentYellow else Color.Gray, modifier = Modifier.size(24.dp).clickable { satisfaction = (i+1).toFloat() }) }
                }
                Text("Puntaje: ${satisfaction.toInt()}/10", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth(), fontWeight = FontWeight.Black, color = MainGreen)
                Spacer(modifier = Modifier.height(15.dp))
                OutlinedTextField(value = question, onValueChange = { question = it }, placeholder = { Text("Escribe tu consulta o sugerencia aquí...") }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MainGreen, unfocusedBorderColor = Color.Black), shape = RoundedCornerShape(16.dp))
                Button(onClick = { if(question.isNotBlank()) { viewModel.enviarPreguntaFAQ(question, satisfaction.toInt()) {}; question = "" } }, modifier = Modifier.padding(top = 12.dp).fillMaxWidth().height(50.dp), shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) {
                    Text("ENVIAR COMENTARIO", fontWeight = FontWeight.Black, color = White)
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("CERRAR", color = Color.Gray, fontWeight = FontWeight.Bold) } }
    )
    if (showHelp) DialogoGuiaDocente { showHelp = false }
}

@Composable
fun DialogoGuiaDocente(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = White,
        title = { Text("Manual de Gestión", fontWeight = FontWeight.Black, color = Color(0xFF1976D2)) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                InstruccionItem("🎯 Asignación de Retos", "Usa 'CREAR NUEVO RETO' para enviar tareas específicas a un alumno o a toda la sección.")
                InstruccionItem("📅 Calendario Anual", "Organiza tus actividades por fecha. Solo toca el día y nombra el reto.")
                InstruccionItem("📋 Asistencia", "Monitorea en tiempo real quiénes han ingresado al aplicativo hoy.")
                InstruccionItem("📈 Estadísticas", "Observa el progreso en porcentaje y el ranking de puntos de tus alumnos.")
            }
        },
        confirmButton = { Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) { Text("¡ENTENDIDO!", color = White) } }
    )
}

@Composable
fun InstruccionItem(titulo: String, desc: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(titulo, fontWeight = FontWeight.Black, color = Color.Black, fontSize = 15.sp)
        Text(desc, color = Color.DarkGray, fontSize = 13.sp)
    }
}

@Composable
fun BarraNavegacionDocente(selectedTab: Int, onTabSelected: (Int) -> Unit, notifCount: Int) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .shadow(15.dp, RoundedCornerShape(28.dp)), 
        shape = RoundedCornerShape(28.dp), 
        color = White, 
        border = BorderStroke(1.dp, MainGreen.copy(0.1f))
    ) {
        NavigationBar(
            containerColor = Color.Transparent, 
            tonalElevation = 0.dp, 
            modifier = Modifier.height(65.dp), 
            windowInsets = WindowInsets(0, 0, 0, 0)
        ) {
            val items = listOf("Inicio" to Icons.Default.GridView, "Mapa" to Icons.Default.Map, "Avisos" to Icons.Default.NotificationsActive, "Perfil" to Icons.Default.ManageAccounts)
            items.forEachIndexed { index, (label, icon) ->
                NavigationBarItem(
                    selected = selectedTab == index,
                    onClick = { onTabSelected(index) },
                    icon = {
                        if (index == 2 && notifCount > 0) {
                            BadgedBox(badge = { Badge(containerColor = Color.Red) { Text(notifCount.toString(), color = White, fontSize = 8.sp) } }) { 
                                Icon(icon, null, modifier = Modifier.size(22.dp)) 
                            }
                        } else Icon(icon, null, modifier = Modifier.size(22.dp))
                    },
                    label = { Text(text = label, fontWeight = if(selectedTab == index) FontWeight.Black else FontWeight.Bold, fontSize = 9.sp) },
                    alwaysShowLabel = true,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MainGreen, 
                        selectedTextColor = MainGreen, 
                        unselectedIconColor = MainGreen.copy(alpha = 0.35f), 
                        unselectedTextColor = MainGreen.copy(alpha = 0.35f), 
                        indicatorColor = MainGreen.copy(alpha = 0.12f)
                    )
                )
            }
        }
    }
}

@Composable fun LegendItemPro(t: String, c: Color) { Row(verticalAlignment = Alignment.CenterVertically) { Box(modifier = Modifier.size(10.dp).background(c, CircleShape)); Spacer(modifier = Modifier.width(5.dp)); Text(t, fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color.Black) } }
@Composable fun GraficoCircularReal(l: List<Estudiante>) { 
    val total = l.size.coerceAtLeast(1).toFloat()
    val b = l.count { it.nivelActual == "Básico" }.toFloat()
    val i = l.count { it.nivelActual == "Intermedio" }.toFloat()
    val a = l.count { it.nivelActual == "Avanzado" }.toFloat()
    Canvas(modifier = Modifier.size(135.dp)) { 
        var start = -90f
        val sweepB = (b/total) * 360f; val sweepI = (i/total) * 360f; val sweepA = (a/total) * 360f
        drawArc(color = AccentYellow, start, sweepB, true); start += sweepB
        drawArc(color = MainGreen, start, sweepI, true); start += sweepI
        drawArc(color = DarkGreen, start, sweepA, true)
    } 
}
