package com.example.jpbeduca2026.mapas

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.camera.rememberCameraState
import org.maplibre.compose.map.GestureOptions
import org.maplibre.compose.map.MapOptions
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.map.OrnamentOptions
import org.maplibre.compose.style.rememberStyleState
import org.maplibre.compose.util.ClickResult
import org.maplibre.spatialk.geojson.Position
import org.maplibre.spatialk.geojson.LineString

@Composable
fun MapaRegistroUI(
    modifier: Modifier = Modifier,
    onLocationSelected: (Position?, Position?) -> Unit
) {
    val auditorioJPB = Position(longitude = -76.131454, latitude = -13.410658)
    
    val estadoCamara = rememberCameraState(
        firstPosition = CameraPosition(
            target = auditorioJPB,
            zoom = 15.0
        )
    )
    val rutina = rememberCoroutineScope()
    var puntoOrigen by remember { mutableStateOf<Position?>(null) }
    var puntoDestino by remember { mutableStateOf<Position?>(null) }
    var rutaCalculada by remember { mutableStateOf<LineString?>(null) }

    LaunchedEffect(puntoOrigen, puntoDestino) {
        rutaCalculada = if (puntoOrigen != null && puntoDestino != null) {
            obtenerRutaPorCalle(puntoOrigen!!, puntoDestino!!)
        } else {
            null
        }
    }

    Box(modifier = modifier.fillMaxWidth().height(300.dp)) {
        MaplibreMap(
            modifier = Modifier.fillMaxSize(),
            cameraState = estadoCamara,
            styleState = rememberStyleState(),
            onMapClick = { punto, _ ->
                when {
                    puntoOrigen == null -> puntoOrigen = punto
                    puntoDestino == null -> puntoDestino = punto
                    else -> {
                        puntoOrigen = punto
                        puntoDestino = null
                    }
                }
                onLocationSelected(puntoOrigen, puntoDestino)
                ClickResult.Consume
            },
            options = MapOptions(
                ornamentOptions = OrnamentOptions.AllDisabled,
                gestureOptions = GestureOptions(
                    isTiltEnabled = true,
                    isZoomEnabled = true,
                    isRotateEnabled = true,
                    isScrollEnabled = true,
                )
            )
        ) {
            val origenSource = puntoSource(puntoOrigen, "Origen")
            val destinoSource = puntoSource(puntoDestino, "Destino")
            val rSource = rutaSource(rutaCalculada)
            
            DibujarRutaLinea("ruta", rSource, Color(0xFF673AB7))
            DibujarPunto("Punto-origen", origenSource, Color(0xFF006837))
            DibujarPunto("Punto-destino", destinoSource, Color(0xFFC9383D))
        }
        
        BotonesMapa(
            rutina = rutina,
            estadoCamara = estadoCamara,
            modifier = Modifier.align(Alignment.BottomEnd),
            evento = {
            }
        )
    }
}
