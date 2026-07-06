package com.example.jpbeduca2026.VistasUI.MapaUI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpbeduca2026.ui.theme.*
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.camera.rememberCameraState
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.map.MapOptions
import org.maplibre.compose.style.rememberStyleState
import org.maplibre.spatialk.geojson.Position
import com.example.jpbeduca2026.mapas.puntoSource
import com.example.jpbeduca2026.mapas.DibujarPunto

@Composable
fun MapaColegioUI() {
    // Ubicación del Colegio: I.E.E. José Pardo y Barreda
    val jpbPos = Position(longitude = -76.131454, latitude = -13.410658)
    
    val state = rememberCameraState(
        firstPosition = CameraPosition(
            target = jpbPos,
            zoom = 16.0
        )
    )
    
    val style = rememberStyleState()

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MainGreen)
                .padding(top = 45.dp, start = 24.dp, end = 24.dp, bottom = 20.dp)
        ) {
            Column {
                Text("📍 UBICACIÓN I.E.E.", color = White, fontSize = 20.sp, fontWeight = FontWeight.Black)
                Text("Ruta al colegio en tiempo real", color = White.copy(alpha = 0.8f), fontSize = 12.sp)
            }
        }

        Box(modifier = Modifier.weight(1f)) {
            MaplibreMap(
                modifier = Modifier.fillMaxSize(),
                cameraState = state,
                styleState = style,
                options = MapOptions()
            ) {
                val source = puntoSource(jpbPos, "I.E.E. José Pardo")
                DibujarPunto("jpb-marker", source, Color.Red)
            }

            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(20.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = MainGreen.copy(alpha = 0.1f), shape = RoundedCornerShape(12.dp), modifier = Modifier.size(48.dp)) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Navigation, null, tint = MainGreen)
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Ruta Activa", fontWeight = FontWeight.Black, fontSize = 14.sp, color = DarkGreen)
                        Text("Servicio MapLibre OSRM", fontSize = 11.sp, color = GrayText)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Text("12 min", fontWeight = FontWeight.Black, color = MainGreen, fontSize = 16.sp)
                }
            }
        }
    }
}
