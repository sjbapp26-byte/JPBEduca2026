package com.example.jpbeduca2026.VistasUI.LoginUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.Estilos.FondoGradiente
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginDocenteUI(
    viewModel: AuthViewModel,
    onBack: () -> Unit,
    onLoginSuccess: () -> Unit
) {
    var passwordVisible by remember { mutableStateOf(false) }
    var mostrarDialogoPin by remember { mutableStateOf(false) }
    var pinIngresado by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf(false) }

    val primaryBlue = Color(0xFF1976D2)

    FondoGradiente {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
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
                    "ACCESO DOCENTE",
                    modifier = Modifier.weight(1f),
                    color = White,
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.width(48.dp))
            }

            Spacer(modifier = Modifier.height(110.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 30.dp)
                    .shadow(15.dp, RoundedCornerShape(40.dp)),
                shape = RoundedCornerShape(40.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.2f))
            ) {
                Column(
                    modifier = Modifier
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        color = primaryBlue,
                        shape = CircleShape,
                        modifier = Modifier.size(90.dp).shadow(8.dp, CircleShape)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.School, contentDescription = null, tint = White, modifier = Modifier.size(45.dp))
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(20.dp))
                    
                    Text("¡BIENVENIDO DOCENTE!", fontSize = 24.sp, fontWeight = FontWeight.Black, color = primaryBlue)
                    Text("Panel de Gestión Académica", fontSize = 14.sp, color = Color.Black, textAlign = TextAlign.Center)

                    Spacer(modifier = Modifier.height(35.dp))

                    OutlinedTextField(
                        value = viewModel.email,
                        onValueChange = { viewModel.email = it },
                        label = { Text("Correo Institucional", color = Color.Gray) },
                        leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = Color.Black) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        enabled = viewModel.loginEnabled,
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedBorderColor = primaryBlue,
                            unfocusedBorderColor = Color.LightGray,
                            focusedLabelColor = primaryBlue,
                            unfocusedLabelColor = Color.Gray,
                            focusedContainerColor = Color(0xFFF5F5F5),
                            unfocusedContainerColor = Color(0xFFF5F5F5)
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = viewModel.password,
                        onValueChange = { viewModel.password = it },
                        label = { Text("Contraseña", color = Color.Gray) },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = Color.Black) },
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff, null, tint = Color.Gray)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        enabled = viewModel.loginEnabled,
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedBorderColor = primaryBlue,
                            unfocusedBorderColor = Color.LightGray,
                            focusedLabelColor = primaryBlue,
                            unfocusedLabelColor = Color.Gray,
                            focusedContainerColor = Color(0xFFF5F5F5),
                            unfocusedContainerColor = Color(0xFFF5F5F5)
                        )
                    )

                    if (viewModel.errorMessage.isNotEmpty()) {
                        Text(
                            text = viewModel.errorMessage,
                            color = Color.Red,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(top = 10.dp),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(45.dp))

                    if (viewModel.isLoading) {
                        CircularProgressIndicator(color = primaryBlue, modifier = Modifier.size(50.dp))
                    } else {
                        Button(
                            onClick = { 
                                viewModel.loginDocente {
                                    if (viewModel.docentePin.isNotEmpty()) {
                                        mostrarDialogoPin = true
                                    } else {
                                        onLoginSuccess()
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(65.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .shadow(10.dp, RoundedCornerShape(20.dp)),
                            contentPadding = PaddingValues(0.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            enabled = viewModel.loginEnabled
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        brush = Brush.horizontalGradient(
                                            colors = listOf(primaryBlue, Color(0xFF1E88E5))
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("INICIAR SESIÓN", color = White, fontWeight = FontWeight.Black, fontSize = 18.sp)
                            }
                        }
                    }
                }
            }
        }
    }

    if (mostrarDialogoPin) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoPin = false },
            containerColor = White,
            title = { Text("Seguridad", fontWeight = FontWeight.Black, color = Color.Black) },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Ingresa tu PIN de hasta 6 dígitos", color = Color.DarkGray)
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = pinIngresado,
                        onValueChange = { 
                            if(it.length <= 6 && it.all { c -> c.isDigit() }) {
                                pinIngresado = it
                                if (it == viewModel.docentePin) {
                                    onLoginSuccess()
                                    mostrarDialogoPin = false
                                }
                            }
                        },
                        modifier = Modifier.width(220.dp),
                        textStyle = LocalTextStyle.current.copy(
                            textAlign = TextAlign.Center, 
                            letterSpacing = 4.sp, 
                            fontSize = 24.sp, 
                            fontWeight = FontWeight.Black,
                            color = Color.Black
                        ),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        visualTransformation = PasswordVisualTransformation(),
                        isError = pinError,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MainGreen,
                            unfocusedBorderColor = Color.Black
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { 
                        if(pinIngresado == viewModel.docentePin) {
                            onLoginSuccess()
                            mostrarDialogoPin = false
                        } else pinError = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MainGreen)
                ) { Text("ENTRAR", color = White) }
            }
        )
    }
}
