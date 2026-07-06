package com.example.jpbeduca2026.VistasUI.RegistrosUI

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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Modelo.Docente
import com.example.jpbeduca2026.Estilos.FondoGradiente
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroDocenteUI(
    viewModel: AuthViewModel,
    onBack: () -> Unit,
    onSuccess: () -> Unit
) {
    val manejador = remember { ManejadorRT() }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    
    var nombres by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var dni by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var terminosAceptados by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var mostrarTerminos by remember { mutableStateOf(false) }

    fun actualizarCorreo(n: String, a: String) {
        val primerNombre = n.trim().split(" ").firstOrNull()?.lowercase() ?: ""
        val primerApellido = a.trim().split(" ").firstOrNull()?.lowercase() ?: ""
        if (primerNombre.isNotEmpty() && primerApellido.isNotEmpty()) {
            correo = "$primerNombre.$primerApellido@jpb.edu.com"
        }
    }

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

    val primaryBlue = Color(0xFF1976D2)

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
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.background(White.copy(alpha = 0.2f), CircleShape)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = White)
                    }
                    Text(
                        "REGISTRO DE DOCENTE",
                        modifier = Modifier.weight(1f),
                        color = White,
                        fontWeight = FontWeight.Black,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.width(48.dp))
                }

                Spacer(modifier = Modifier.height(30.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(20.dp, RoundedCornerShape(35.dp)),
                    shape = RoundedCornerShape(35.dp),
                    colors = CardDefaults.cardColors(containerColor = White),
                    border = BorderStroke(2.dp, MainGreen.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            "DATOS DEL DOCENTE",
                            fontWeight = FontWeight.Black,
                            fontSize = 22.sp,
                            color = MainGreen,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(25.dp))

                        OutlinedTextField(
                            value = nombres,
                            onValueChange = { nombres = it; actualizarCorreo(it, apellidos) },
                            label = { Text("Nombres Completos", color = Color.Black) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            leadingIcon = { Icon(Icons.Default.Person, null, tint = MainGreen) },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Black,
                                focusedLabelColor = Color.Black
                            )
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedTextField(
                            value = apellidos,
                            onValueChange = { apellidos = it; actualizarCorreo(nombres, it) },
                            label = { Text("Apellidos Completos (Dos apellidos)", color = Color.Black) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            leadingIcon = { Icon(Icons.Default.Person, null, tint = MainGreen) },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Black,
                                focusedLabelColor = Color.Black
                            )
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedTextField(
                            value = correo,
                            onValueChange = {},
                            label = { Text("Correo Institucional (@jpb.edu.com)", color = Color.Black) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            readOnly = true,
                            enabled = true,
                            textStyle = LocalTextStyle.current.copy(fontWeight = FontWeight.Bold, color = Color.Black),
                            leadingIcon = { Icon(Icons.Default.Email, null, tint = MainGreen) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Black,
                                disabledBorderColor = Color.Black,
                                focusedLabelColor = Color.Black
                            )
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Contraseña de Acceso", color = Color.Black) },
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            leadingIcon = { Icon(Icons.Default.Lock, null, tint = MainGreen) },
                            trailingIcon = {
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff, null, tint = MainGreen)
                                }
                            },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Black,
                                focusedLabelColor = Color.Black
                            )
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedTextField(
                            value = dni,
                            onValueChange = { if(it.length <= 8 && it.all { c -> c.isDigit() }) dni = it },
                            label = { Text("DNI (8 dígitos)", color = Color.Black) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            leadingIcon = { Icon(Icons.Default.Badge, null, tint = MainGreen) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Black,
                                focusedLabelColor = Color.Black
                            )
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        DropdownFieldDocente("Nivel Educativo", nivelEducativo, nivelExpanded, { nivelExpanded = it }, niveles) {
                            nivelEducativo = it; nivelExpanded = false
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        DropdownFieldDocente("Grado", grado, gradoExpanded, { gradoExpanded = it }, grados) {
                            grado = it; gradoExpanded = false
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        DropdownFieldDocente("Sección", seccion, seccionExpanded, { seccionExpanded = it }, secciones) {
                            seccion = it; seccionExpanded = false
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        DropdownFieldDocente("Asignatura a Cargo", asignatura, asignaturaExpanded, { asignaturaExpanded = it }, asignaturas) {
                            asignatura = it; asignaturaExpanded = false
                        }

                        Spacer(modifier = Modifier.height(20.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = terminosAceptados, 
                                onCheckedChange = { terminosAceptados = it },
                                colors = CheckboxDefaults.colors(checkedColor = MainGreen)
                            )
                            Text(
                                "Acepto los términos y condiciones", 
                                fontSize = 12.sp, 
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable { mostrarTerminos = true }
                            )
                        }

                        Spacer(modifier = Modifier.height(30.dp))

                        if (isLoading) {
                            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally), color = MainGreen)
                        } else {
                            Button(
                                onClick = {
                                    val apellidosList = apellidos.trim().split("\\s+".toRegex())
                                    if (nombres.isBlank() || apellidosList.size < 2 || dni.length != 8 || password.isEmpty() || !terminosAceptados) {
                                        scope.launch { 
                                            val msg = if (apellidosList.size < 2) "Debes ingresar tus dos apellidos" 
                                                      else if (dni.length != 8) "El DNI debe tener 8 dígitos"
                                                      else "Completa todos los campos obligatorios"
                                            snackbarHostState.showSnackbar(msg) 
                                        }
                                        return@Button
                                    }
                                    isLoading = true
                                    val doc = Docente(nombres = nombres, apellidos = apellidos, correo = correo, password = password, dni = dni, nivelEducativo = nivelEducativo, grado = grado, seccion = seccion, asignatura = asignatura)
                                    manejador.registrarDocente(doc) { exito, err ->
                                        isLoading = false
                                        if (exito) {
                                            viewModel.nombreCompleto = "$nombres $apellidos"
                                            viewModel.nivel = nivelEducativo
                                            viewModel.grado = grado
                                            viewModel.seccion = seccion
                                            scope.launch { 
                                                snackbarHostState.showSnackbar("¡Docente registrado! Ya puedes iniciar sesión.")
                                                onSuccess() 
                                            }
                                        } else {
                                            scope.launch { snackbarHostState.showSnackbar(err ?: "Error") }
                                        }
                                    }
                                },
                                modifier = Modifier.fillMaxWidth().height(65.dp).shadow(8.dp, RoundedCornerShape(20.dp)),
                                shape = RoundedCornerShape(20.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MainGreen)
                            ) {
                                Text("FINALIZAR REGISTRO DOCENTE", fontWeight = FontWeight.Black, fontSize = 15.sp)
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }

    if (mostrarTerminos) {
        DialogoTerminosDocenteMejorado(onDismiss = { mostrarTerminos = false })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownFieldDocente(label: String, value: String, expanded: Boolean, onExpandedChange: (Boolean) -> Unit, items: List<String>, onSelect: (String) -> Unit) {
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = onExpandedChange) {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            label = { Text(label, color = Color.Black) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
            shape = RoundedCornerShape(15.dp),
            leadingIcon = { Icon(Icons.Default.Layers, null, tint = MainGreen) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Black,
                focusedLabelColor = Color.Black
            )
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { onExpandedChange(false) }, modifier = Modifier.background(White)) {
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
fun DialogoTerminosDocenteMejorado(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Términos y Condiciones Docente", fontWeight = FontWeight.Bold, color = Color.Black) },
        text = { Text("Al registrarte como docente, te comprometes a gestionar de forma ética el progreso de tus alumnos en JPB EDUCA.", color = Color.Black) },
        confirmButton = {
            Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = MainGreen)) {
                Text("Aceptar", color = White)
            }
        },
        shape = RoundedCornerShape(20.dp),
        containerColor = White
    )
}
