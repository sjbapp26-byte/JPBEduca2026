package com.example.jpbeduca2026.VistasUI.JuegosUI.Seleccion

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*

@Composable
fun SeleccionJuegoUI(
    viewModel: AuthViewModel,
    curso: String,
    nivel: String,
    onBack: () -> Unit,
    onGameClick: (String) -> Unit
) {
    val gradoStr = viewModel.grado
    val esInicial = viewModel.nivel.contains("Inicial")
    val esPrimariaBaja = !esInicial && (gradoStr.contains("1") || gradoStr.contains("2") || gradoStr.contains("3"))
    val esPrimariaAlta = !esInicial && (gradoStr.contains("4") || gradoStr.contains("5") || gradoStr.contains("6"))
    
    val courseColor = when (curso) {
        "Matemática" -> MainGreen
        "Comunicación" -> Color(0xFF1565C0)
        "Ciencia y Ambiente" -> Color(0xFF00796B)
        "Inglés" -> Color(0xFFC62828)
        "Religión" -> Color(0xFF795548)
        "Arte" -> Color(0xFF9C27B0)
        else -> DarkGreen
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4F2))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(listOf(DarkGreen, MainGreen)),
                    shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                )
                .padding(top = 45.dp, start = 20.dp, end = 20.dp, bottom = 25.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.background(White.copy(alpha = 0.2f), CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver", tint = White)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(curso.uppercase(), color = White, fontSize = 22.sp, fontWeight = FontWeight.Black)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = AccentYellow, shape = RoundedCornerShape(4.dp)) {
                            Text(" $nivel ", color = DarkGreen, fontSize = 10.sp, fontWeight = FontWeight.Black, modifier = Modifier.padding(horizontal = 4.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Retos para $gradoStr", color = White.copy(alpha = 0.8f), fontSize = 12.sp)
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "¡ELIGE TU RETO!",
                color = DarkGreen,
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier.padding(vertical = 12.dp)
            )
            
            when(curso) {
                "Matemática" -> {
                    // Juegos básicos para todos los niveles (Inicial, Primaria Baja, Primaria Alta)
                    CardJuegoPro("QUIZ MATEMÁTICO", "Responde rápido y suma puntos", Icons.Default.Quiz, Color(0xFF4A90E2)) { onGameClick("Quiz") }
                    CardJuegoPro("ESFERA VIDENTE", "Adivina el número secreto", Icons.Default.AutoAwesome, AccentYellow) { onGameClick("Adivina") }
                    CardJuegoPro("OPERACIÓN FALTANTE", "Completa la ecuación", Icons.Default.AddModerator, Color(0xFFD35400)) { onGameClick("Completar") }
                    CardJuegoPro("LABERINTO CÓSMICO", "Encuentra la salida", Icons.Default.Extension, Color(0xFFE91E63)) { onGameClick("Laberinto") }
                    CardJuegoPro("PAREJAS MATEMÁTICAS", "Encuentra los pares", Icons.Default.Psychology, Color(0xFF9C27B0)) { onGameClick("Memoria") }
                    CardJuegoPro("SOPA DE NÚMEROS", "Busca términos matemáticos", Icons.Default.Search, Color(0xFF4CAF50)) { onGameClick("Pupiletras") }
                    
                    // Buscaminas: Solo para Primaria
                    if (!esInicial) {
                        CardJuegoPro("BUSCAMINAS LÓGICO", "Evita las bombas con números", Icons.Default.Dangerous, Color(0xFF455A64)) { onGameClick("Buscaminas") }
                    }

                    // Crucigrama: Para Primaria Baja y Alta. No para Inicial.
                    if (!esInicial) {
                        CardJuegoPro("CRUCIGRAMA MATH", "Encuentra términos numéricos", Icons.Default.GridOn, Color(0xFF16A085)) { onGameClick("Crucigrama") }
                    }

                    // Sudoku y Ajedrez: Solo Primaria Alta (4to a 6to)
                    if (esPrimariaAlta) {
                        CardJuegoPro("SUDOKU MÁXIMO", "Lógica 9x9", Icons.Default.GridView, Color(0xFFF39C12)) { onGameClick("Sudoku") }
                        CardJuegoPro("DUELO DE AJEDREZ", "Estrategia para maestros", Icons.Default.Casino, Color(0xFF3E2723)) { onGameClick("Ajedrez") }
                    }
                }
                "Comunicación" -> {
                    if (esInicial) {
                        CardJuegoPro("RIMAS DIVERTIDAS", "Busca palabras que suenen igual", Icons.Default.MusicNote, Color(0xFFE91E63)) { onGameClick("Rimas") }
                        CardJuegoPro("VEO VEO DE COLORES", "Encuentra objetos por su color", Icons.Default.ColorLens, Color(0xFFFF9800)) { onGameClick("VeoVeo") }
                        CardJuegoPro("SONIDOS DEL ENTORNO", "Asocia sonidos con objetos", Icons.Default.VolumeUp, Color(0xFF2196F3)) { onGameClick("Sonidos") }
                        CardJuegoPro("ALISTANDO LA MOCHILA", "Categoriza útiles escolares", Icons.Default.Backpack, Color(0xFF4CAF50)) { onGameClick("Mochila") }
                        CardJuegoPro("SOPA DE LETRAS", "Busca letras básicas", Icons.Default.Search, Color(0xFF00BCD4)) { onGameClick("Pupiletras") }
                    } else {
                        CardJuegoPro("QUIZ DE COMUNICACIÓN", "Ortografía y gramática", Icons.Default.Quiz, Color(0xFF9C27B0)) { onGameClick("Quiz") }
                        CardJuegoPro("CRUCIGRAMA LETRADO", "Literatura y conceptos", Icons.Default.GridOn, Color(0xFF1565C0)) { onGameClick("Crucigrama") }
                        CardJuegoPro("COMPRENSIÓN LECTORA", "Lee y analiza textos", Icons.Default.MenuBook, Color(0xFF4A90E2)) { onGameClick("Quiz") }
                        CardJuegoPro("SINÓNIMOS Y ANTÓNIMOS", "Relaciona significados", Icons.Default.Translate, Color(0xFFE91E63)) { onGameClick("Sinonimos") }
                        CardJuegoPro("SOPA DE LETRAS", "Busca palabras ocultas", Icons.Default.Search, Color(0xFF4CAF50)) { onGameClick("Pupiletras") }
                        CardJuegoPro("MEMORIA DE PALABRAS", "Parejas de lenguaje", Icons.Default.Psychology, Color(0xFF00BCD4)) { onGameClick("Memoria") }
                        if (esPrimariaAlta) {
                            CardJuegoPro("ORDENA LA FRASE", "Construcción gramatical", Icons.Default.SortByAlpha, Color(0xFF607D8B)) { onGameClick("Unscramble") }
                        }
                    }
                }
                "Ciencia y Ambiente" -> {
                    if (esInicial) {
                        CardJuegoPro("CLASIFICA RESIDUOS", "Reciclaje y ecología", Icons.Default.DeleteSweep, Color(0xFF388E3C)) { onGameClick("Clasifica") }
                        CardJuegoPro("ANIMALES EN SU CASA", "Hábitat y Naturaleza", Icons.Default.Pets, Color(0xFFFF9800)) { onGameClick("AnimalesCasa") }
                        CardJuegoPro("COMIDA SANA", "Nutrición y Autocuidado", Icons.Default.Restaurant, Color(0xFFE91E63)) { onGameClick("ComidaSana") }
                    } else {
                        CardJuegoPro("QUIZ CIENCIA", "Aprende sobre la naturaleza", Icons.Default.Quiz, Color(0xFF1A237E)) { onGameClick("Quiz") }
                        CardJuegoPro("EL UNIVERSO", "Estrellas y planetas", Icons.Default.Public, Color(0xFF1A237E)) { onGameClick("Quiz") }
                        CardJuegoPro("CUERPO HUMANO", "Órganos y sistemas", Icons.Default.AccessibilityNew, Color(0xFFD32F2F)) { onGameClick("Explorador") }
                        CardJuegoPro("SOPA AMBIENTAL", "Palabras de la naturaleza", Icons.Default.Search, Color(0xFF4CAF50)) { onGameClick("Pupiletras") }
                        CardJuegoPro("SALVA EL PLANETA", "Decisiones verdes", Icons.Default.Eco, Color(0xFF4CAF50)) { onGameClick("Salva") }
                        if (esPrimariaAlta) {
                            CardJuegoPro("CRUCIGRAMA CIENTÍFICO", "Términos ambientales", Icons.Default.GridOn, Color(0xFF00796B)) { onGameClick("Crucigrama") }
                        }
                    }
                }
                "Arte" -> {
                    if (esInicial) {
                        CardJuegoPro("LABORATORIO DE COLOR", "Mezcla de colores", Icons.Default.InvertColors, Color(0xFF2196F3)) { onGameClick("Mixer") }
                        CardJuegoPro("DIGITAL CANVAS", "Lienzo para pintar", Icons.Default.Brush, Color(0xFF9C27B0)) { onGameClick("Canvas") }
                        CardJuegoPro("ESCULTOR DE SOMBRAS", "Formas y siluetas", Icons.Default.BrightnessLow, Color(0xFF795548)) { onGameClick("EscultorSombras") }
                        CardJuegoPro("ESPEJO MÁGICO", "Simetría visual", Icons.Default.Flip, Color(0xFF009688)) { onGameClick("EspejoMagico") }
                        CardJuegoPro("PINTORES FAMOSOS", "Obras maestras", Icons.Default.Image, Color(0xFF673AB7)) { onGameClick("PintoresFamosos") }
                    } else {
                        CardJuegoPro("COLOR MIXER LAB", "Mezcla de colores", Icons.Default.InvertColors, Color(0xFF2196F3)) { onGameClick("Mixer") }
                        CardJuegoPro("DIGITAL CANVAS", "Lienzo para pintar", Icons.Default.Brush, Color(0xFF9C27B0)) { onGameClick("Canvas") }
                        CardJuegoPro("QUIZ DE ARTE", "Teoría del color y arte", Icons.Default.Quiz, Color(0xFFE91E63)) { onGameClick("Quiz") }
                        CardJuegoPro("PINTORES FAMOSOS", "Obras maestras del arte", Icons.Default.Image, Color(0xFF607D8B)) { onGameClick("Quiz") }
                    }
                }
                "Religión" -> {
                    CardJuegoPro("QUIZ BÍBLICO", "Historias de la Biblia", Icons.Default.AutoStories, Color(0xFF795548)) { onGameClick("Quiz") }
                    CardJuegoPro("MEMORIA DE APÓSTOLES", "Discípulos de Jesús", Icons.Default.Groups, Color(0xFF8D6E63)) { onGameClick("Memoria") }
                    CardJuegoPro("SOPA DE LETRAS BÍBLICA", "Busca términos sagrados", Icons.Default.Search, Color(0xFF4E342E)) { onGameClick("Pupiletras") }
                    CardJuegoPro("LA VIDA DE JESÚS", "Momentos sagrados", Icons.Default.Timeline, Color(0xFF5D4037)) { onGameClick("JesusTimeline") }
                }
                "Inglés" -> {
                    CardJuegoPro("PICTURE MATCH", "Match image with word", Icons.Default.Image, Color(0xFF00BCD4)) { onGameClick("Memoria") }
                    CardJuegoPro("WORD SEARCH", "English vocabulary search", Icons.Default.Search, Color(0xFF607D8B)) { onGameClick("Pupiletras") }
                    CardJuegoPro("VOCABULARY QUIZ", "Word definitions challenge", Icons.Default.Quiz, Color(0xFFC62828)) { onGameClick("Quiz") }
                    if (esPrimariaAlta) {
                        CardJuegoPro("UNSCRAMBLE WORDS", "Order the correct sentence", Icons.Default.SortByAlpha, Color(0xFFFF9800)) { onGameClick("Unscramble") }
                        CardJuegoPro("PRONUNCIATION JUDGE", "Practice speaking English", Icons.Default.Mic, Color(0xFFE91E63)) { onGameClick("Pronunciation") }
                    }
                }
            }

            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}

@Composable
fun CardJuegoPro(titulo: String, descripcion: String, icono: ImageVector, color: Color, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).clickable { onClick() }.shadow(8.dp, RoundedCornerShape(22.dp)),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        border = BorderStroke(2.dp, color.copy(0.3f))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = color.copy(0.12f), shape = RoundedCornerShape(14.dp), modifier = Modifier.size(56.dp)) {
                Box(contentAlignment = Alignment.Center) { 
                    Icon(icono, null, tint = color, modifier = Modifier.size(32.dp)) 
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(titulo, color = DarkGreen, fontWeight = FontWeight.Black, fontSize = 15.sp)
                Text(descripcion, color = GrayText, fontSize = 11.sp, lineHeight = 14.sp)
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = color, modifier = Modifier.size(20.dp))
        }
    }
}
