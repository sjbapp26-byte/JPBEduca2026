package com.example.jpbeduca2026.VistasUI.MenuUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Modelo.Docente
import com.example.jpbeduca2026.Modelo.Estudiante
import com.example.jpbeduca2026.Estilos.FondoGradiente
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroUI(
    viewModel: AuthViewModel,
    onBack: () -> Unit,
    onSuccess: () -> Unit
) {
    val manejador = remember { ManejadorRT() }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    var selectedRole by remember { mutableStateOf<String?>(null) }

    // Estados comunes
    var nombres by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var terminosAceptados by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var showTermsDialog by remember { mutableStateOf(false) }

    // Docente
    var password by remember { mutableStateOf("") }
    var dni by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    // Selectores
    var nivelEducativo by remember { mutableStateOf("Inicial") }
    var nivelExpanded by remember { mutableStateOf(false) }
    val niveles = listOf("Inicial", "Primaria")

    val gradosMap = mapOf(
        "Inicial" to listOf("3 años", "4 años", "5 años"),
        "Primaria" to listOf("1°", "2°", "3°", "4°", "5°", "6°")
    )
    var grado by remember(nivelEducativo) { mutableStateOf(gradosMap[nivelEducativo]?.first() ?: "") }
    var gradoExpanded by remember { mutableStateOf(false) }
    val grados = gradosMap[nivelEducativo] ?: emptyList()

    val seccionesMap = mapOf(
        "Inicial" to listOf("A", "B", "C", "D"),
        "Primaria" to listOf("A", "B", "C", "D", "E", "F", "G")
    )
    var seccion by remember(nivelEducativo) { mutableStateOf("A") }
    var seccionExpanded by remember { mutableStateOf(false) }
    val secciones = seccionesMap[nivelEducativo] ?: listOf("A")

    val asignaturasMap = mapOf(
        "Inicial" to listOf("Matemática", "Comunicación", "Arte", "Ciencia y Ambiente"),
        "Primaria" to listOf("Matemática", "Comunicación", "Arte", "Ciencia y Ambiente", "Inglés", "Religión")
    )
    var asignatura by remember(nivelEducativo) { mutableStateOf(asignaturasMap[nivelEducativo]?.first() ?: "") }
    var asignaturaExpanded by remember { mutableStateOf(false) }
    val asignaturas = asignaturasMap[nivelEducativo] ?: emptyList()

    fun actualizarCorreo(n: String, a: String) {
        val primerNombre = n.trim().split(" ").firstOrNull()?.lowercase() ?: ""
        val primerApellido = a.trim().split(" ").firstOrNull()?.lowercase() ?: ""
        if (primerNombre.isNotEmpty() && primerApellido.isNotEmpty()) {
            correo = "$primerNombre.$primerApellido@jpb.edu.com"
        }
    }

    FondoGradiente {
        Scaffold(
            containerColor = Color.Transparent,
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(20.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { if (selectedRole == null) onBack() else selectedRole = null },
                        modifier = Modifier.background(White.copy(alpha = 0.2f), CircleShape)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = White)
                    }
                    Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("REGISTRO DE USUARIO", color = White, fontWeight = FontWeight.Black, fontSize = 20.sp)
                        Text(if (selectedRole == null) "Únete a nuestra comunidad" else "FORMULARIO DE ${selectedRole?.uppercase()}", color = White.copy(alpha = 0.9f), fontSize = 13.sp)
                    }
                    Spacer(modifier = Modifier.width(48.dp))
                }

                Spacer(modifier = Modifier.height(30.dp))

                if (selectedRole == null) {
                    Text("¿QUIÉN ERES?", color = AccentYellow, fontSize = 44.sp, fontWeight = FontWeight.Black)
                    Text("Selecciona tu rol para crear una cuenta", color = White, fontSize = 16.sp, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(50.dp))

                    RoleCard(title = "ESTUDIANTE", subtitle = "Quiero aprender jugando", icon = Icons.Default.School, color = MainGreen, onClick = { selectedRole = "Estudiante" })
                    Spacer(modifier = Modifier.height(25.dp))
                    RoleCard(title = "DOCENTE", subtitle = "Quiero gestionar mis clases", icon = Icons.AutoMirrored.Filled.MenuBook, color = Color(0xFF1976D2), onClick = { selectedRole = "Docente" })
                } else {
                    Card(
                        modifier = Modifier.fillMaxWidth().shadow(25.dp, RoundedCornerShape(35.dp)),
                        shape = RoundedCornerShape(35.dp),
                        colors = CardDefaults.cardColors(containerColor = White),
                        border = BorderStroke(2.dp, if (selectedRole == "Estudiante") MainGreen.copy(alpha = 0.8f) else Color(0xFF1976D2).copy(alpha = 0.8f))
                    ) {
                        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            
                            // Cabecera con Icono Circular Dinámico
                            Surface(
                                modifier = Modifier.size(90.dp),
                                shape = CircleShape,
                                color = if (selectedRole == "Estudiante") MainGreen.copy(alpha = 0.1f) else Color(0xFF1976D2).copy(alpha = 0.1f),
                                border = BorderStroke(3.dp, if (selectedRole == "Estudiante") MainGreen else Color(0xFF1976D2))
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (selectedRole == "Estudiante") Icons.Default.School else Icons.AutoMirrored.Filled.MenuBook,
                                        contentDescription = null,
                                        modifier = Modifier.size(45.dp),
                                        tint = if (selectedRole == "Estudiante") MainGreen else Color(0xFF1976D2)
                                    )
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(15.dp))
                            Text("DATOS DEL ${selectedRole?.uppercase()}", fontWeight = FontWeight.Black, fontSize = 22.sp, color = Color.Black, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
                            Spacer(modifier = Modifier.height(25.dp))

                            CustomField(value = nombres, onValueChange = { nombres = it; actualizarCorreo(it, apellidos) }, label = "Nombres Completos", icon = Icons.Default.Person)
                            Spacer(modifier = Modifier.height(12.dp))
                            CustomField(value = apellidos, onValueChange = { apellidos = it; actualizarCorreo(nombres, it) }, label = "Apellidos Completos", icon = Icons.Default.Person)
                            Spacer(modifier = Modifier.height(12.dp))
                            CustomField(value = correo, onValueChange = {}, label = "Correo Sugerido", icon = Icons.Default.Email, readOnly = true, enabled = false, iconColor = Color.Gray)

                            if (selectedRole == "Docente") {
                                Spacer(modifier = Modifier.height(12.dp))
                                CustomField(
                                    value = password, 
                                    onValueChange = { password = it }, 
                                    label = "Contraseña de Acceso", 
                                    icon = Icons.Default.Lock,
                                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                                    trailingIcon = {
                                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                            Icon(if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff, null, tint = Color.Black)
                                        }
                                    }
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                CustomField(
                                    value = dni, 
                                    onValueChange = { if(it.length <= 8 && it.all { c -> c.isDigit() }) dni = it }, 
                                    label = "DNI (8 dígitos)", 
                                    icon = Icons.Default.Badge, 
                                    keyboardType = KeyboardType.Number,
                                    iconColor = if (dni.length == 8) MainGreen else Color.Red
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            DropdownFieldMaster("Nivel", nivelEducativo, nivelExpanded, { nivelExpanded = it }, niveles) { nivelEducativo = it; nivelExpanded = false }
                            Spacer(modifier = Modifier.height(12.dp))
                            DropdownFieldMaster("Grado", grado, gradoExpanded, { gradoExpanded = it }, grados) { grado = it; gradoExpanded = false }
                            Spacer(modifier = Modifier.height(12.dp))
                            DropdownFieldMaster("Sección", seccion, seccionExpanded, { seccionExpanded = it }, secciones) { seccion = it; seccionExpanded = false }

                            if (selectedRole == "Docente") {
                                Spacer(modifier = Modifier.height(12.dp))
                                DropdownFieldMaster("Asignatura", asignatura, asignaturaExpanded, { asignaturaExpanded = it }, asignaturas) { asignatura = it; asignaturaExpanded = false }
                            }

                            Spacer(modifier = Modifier.height(20.dp))
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                Checkbox(checked = terminosAceptados, onCheckedChange = { terminosAceptados = it }, colors = CheckboxDefaults.colors(checkedColor = if (selectedRole == "Estudiante") MainGreen else Color(0xFF1976D2)))
                                Text(
                                    text = "Acepto los términos y condiciones", 
                                    fontSize = 13.sp, 
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black,
                                    modifier = Modifier.clickable { showTermsDialog = true }
                                )
                            }

                            Spacer(modifier = Modifier.height(30.dp))

                            if (isLoading) {
                                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally), color = if (selectedRole == "Estudiante") MainGreen else Color(0xFF1976D2))
                            } else {
                                Button(
                                    onClick = {
                                        if (nombres.isEmpty() || apellidos.isEmpty() || !terminosAceptados) {
                                            scope.launch { snackbarHostState.showSnackbar("⚠️ Completa todos los campos y acepta los términos") }
                                            return@Button
                                        }
                                        
                                        if (selectedRole == "Docente") {
                                            if (password.isEmpty()) {
                                                scope.launch { snackbarHostState.showSnackbar("❌ La contraseña es obligatoria para docentes") }
                                                return@Button
                                            }
                                            if (dni.length != 8) {
                                                scope.launch { snackbarHostState.showSnackbar("❌ El DNI debe tener exactamente 8 dígitos") }
                                                return@Button
                                            }
                                        }

                                        isLoading = true
                                        if (selectedRole == "Estudiante") {
                                            val est = Estudiante(nombres = nombres, apellidos = apellidos, correo = correo, nivelEducativo = nivelEducativo, grado = grado, seccion = seccion)
                                            manejador.registrarEstudiante(est) { exito, err ->
                                                isLoading = false
                                                if (exito) {
                                                    viewModel.nombreCompleto = "$nombres $apellidos"
                                                    viewModel.nivel = nivelEducativo
                                                    viewModel.grado = grado
                                                    viewModel.seccion = seccion
                                                    viewModel.docenteDni = dni
                                                    scope.launch {
                                                        snackbarHostState.showSnackbar("¡ESTUDIANTE REGISTRADO CON ÉXITO!")
                                                        onSuccess()
                                                    }
                                                } else scope.launch { snackbarHostState.showSnackbar(err ?: "Error") }
                                            }
                                        } else {
                                            val doc = Docente(nombres = nombres, apellidos = apellidos, correo = correo, password = password, dni = dni, nivelEducativo = nivelEducativo, grado = grado, seccion = seccion, asignatura = asignatura)
                                            manejador.registrarDocente(doc) { exito, err ->
                                                isLoading = false
                                                if (exito) {
                                                    viewModel.nombreCompleto = "$nombres $apellidos"
                                                    viewModel.nivel = nivelEducativo
                                                    viewModel.grado = grado
                                                    viewModel.seccion = seccion
                                                    viewModel.docenteDni = dni
                                                    scope.launch {
                                                        snackbarHostState.showSnackbar("¡DOCENTE REGISTRADO CON ÉXITO!")
                                                        onSuccess()
                                                    }
                                                } else scope.launch { snackbarHostState.showSnackbar(err ?: "Error") }
                                            }
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth().height(65.dp).shadow(12.dp, RoundedCornerShape(20.dp)),
                                    shape = RoundedCornerShape(20.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = if (selectedRole == "Estudiante") MainGreen else Color(0xFF1976D2)),
                                    border = BorderStroke(2.dp, White.copy(alpha = 0.3f))
                                ) {
                                    Text("FINALIZAR REGISTRO", fontWeight = FontWeight.Black, color = White, fontSize = 18.sp, letterSpacing = 1.sp)
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }

    if (showTermsDialog) {
        TermsDialog(role = selectedRole ?: "Usuario", onDismiss = { showTermsDialog = false })
    }
}

@Composable
fun CustomField(
    value: String, 
    onValueChange: (String) -> Unit, 
    label: String, 
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    readOnly: Boolean = false,
    enabled: Boolean = true,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    trailingIcon: @Composable (() -> Unit)? = null,
    iconColor: Color = MainGreen
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = Color.Black, fontWeight = FontWeight.Bold) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        readOnly = readOnly,
        enabled = enabled,
        singleLine = true,
        visualTransformation = visualTransformation,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        leadingIcon = { Icon(icon, null, tint = iconColor) },
        trailingIcon = trailingIcon,
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black,
            focusedBorderColor = Color.Black,
            unfocusedBorderColor = Color.Black,
            focusedLabelColor = Color.Black,
            unfocusedLabelColor = Color.Black,
            cursorColor = Color.Black,
            disabledTextColor = Color.Black,
            disabledBorderColor = Color.LightGray,
            disabledLabelColor = Color.Gray,
            focusedContainerColor = Color(0xFFF9F9F9),
            unfocusedContainerColor = Color(0xFFF9F9F9)
        )
    )
}

@Composable
fun RoleCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(115.dp).shadow(15.dp, RoundedCornerShape(25.dp)).clickable { onClick() },
        shape = RoundedCornerShape(25.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(modifier = Modifier.padding(20.dp).fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = color.copy(alpha = 0.15f), shape = RoundedCornerShape(18.dp), modifier = Modifier.size(70.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(icon, null, tint = color, modifier = Modifier.size(38.dp)) }
            }
            Spacer(modifier = Modifier.width(20.dp))
            Column {
                Text(text = title, fontWeight = FontWeight.Black, fontSize = 24.sp, color = Color.Black)
                Text(text = subtitle, fontSize = 14.sp, color = Color.Gray)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownFieldMaster(label: String, value: String, expanded: Boolean, onExpandedChange: (Boolean) -> Unit, items: List<String>, onSelect: (String) -> Unit) {
    Box(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            label = { Text(label, color = Color.Black, fontWeight = FontWeight.Bold) },
            trailingIcon = { 
                IconButton(onClick = { onExpandedChange(!expanded) }) {
                    Icon(if (expanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown, null, tint = Color.Black)
                }
            },
            modifier = Modifier.fillMaxWidth().clickable { onExpandedChange(!expanded) },
            shape = RoundedCornerShape(18.dp),
            enabled = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Black,
                focusedContainerColor = Color(0xFFF9F9F9),
                unfocusedContainerColor = Color(0xFFF9F9F9)
            )
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandedChange(false) },
            modifier = Modifier.fillMaxWidth(0.8f).background(White)
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item, color = Color.Black, fontWeight = FontWeight.Bold) },
                    onClick = { onSelect(item) }
                )
            }
        }
    }
}

@Composable
fun TermsDialog(role: String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { 
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Icon(
                    imageVector = Icons.Default.VerifiedUser, 
                    contentDescription = null, 
                    tint = if (role == "Estudiante") MainGreen else Color(0xFF1976D2),
                    modifier = Modifier.size(40.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Políticas y Condiciones JPB", 
                    fontWeight = FontWeight.Black, 
                    fontSize = 20.sp,
                    color = Color.Black,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Perfil: $role",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState()).padding(vertical = 10.dp)) {
                if (role == "Estudiante") {
                    TermsItem(Icons.Default.Lock, "Privacidad", "Tus datos solo se usan para fines pedagógicos y progreso en clase.")
                    TermsItem(Icons.Default.AutoGraph, "Tu Avance", "Los docentes verán tus puntajes para ayudarte a mejorar.")
                    TermsItem(Icons.Default.Shield, "Seguridad", "No compartiremos tu información con terceros externos.")
                    TermsItem(Icons.Default.Gavel, "Reglas", "Uso respetuoso y honesto de la plataforma y sus juegos.")
                } else {
                    TermsItem(Icons.Default.WorkspacePremium, "Responsabilidad", "Manejo ético y profesional de los datos de tus alumnos.")
                    TermsItem(Icons.Default.SettingsSuggest, "Gestión", "Supervisión de actividades alineadas al currículo escolar.")
                    TermsItem(Icons.Default.AdminPanelSettings, "Acceso", "Tus credenciales son personales e intransferibles.")
                    TermsItem(Icons.Default.AccountBalance, "Políticas", "Uso exclusivo dentro de la I.E.E. José Pardo y Barreda.")
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss, 
                colors = ButtonDefaults.buttonColors(containerColor = if (role == "Estudiante") MainGreen else Color(0xFF1976D2)),
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(15.dp)
            ) {
                Text("HE LEÍDO Y ACEPTO", color = White, fontWeight = FontWeight.Black)
            }
        },
        shape = RoundedCornerShape(30.dp),
        containerColor = White
    )
}

@Composable
fun TermsItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, text: String) {
    Row(modifier = Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.Top) {
        Icon(icon, null, tint = Color.DarkGray, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(title, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = Color.Black)
            Text(text, fontSize = 13.sp, color = Color.DarkGray, lineHeight = 18.sp)
        }
    }
}
