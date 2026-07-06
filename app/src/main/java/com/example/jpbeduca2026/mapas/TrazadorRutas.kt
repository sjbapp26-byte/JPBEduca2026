package com.example.jpbeduca2026.mapas

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.jpbeduca2026.mapas.FlickrPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.maplibre.compose.camera.CameraState
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.layers.CircleLayer
import org.maplibre.compose.sources.GeoJsonSource
import org.maplibre.spatialk.geojson.Feature
import org.maplibre.spatialk.geojson.FeatureCollection
import org.maplibre.spatialk.geojson.Point
import org.maplibre.spatialk.geojson.Position
import org.maplibre.compose.sources.GeoJsonData
import org.maplibre.compose.sources.rememberGeoJsonSource
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import org.maplibre.compose.expressions.value.LineCap
import org.maplibre.compose.expressions.value.LineJoin
import org.maplibre.compose.layers.LineLayer
import org.maplibre.spatialk.geojson.Geometry
import org.maplibre.spatialk.geojson.LineString

@Composable
fun BotonesMapa(
    rutina: CoroutineScope,
    estadoCamara: CameraState,
    evento: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(16.dp),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FloatingActionButton(
            onClick = evento,
            containerColor = Color(0xFF006837),
            contentColor = Color.White
        ) {
            Icon(Icons.Default.Save, contentDescription = "Guardar")
        }
        
        FloatingActionButton(
            onClick = {
                rutina.launch {
                    val pos = estadoCamara.position
                    estadoCamara.animateTo(
                        finalPosition = pos.copy(
                            zoom = pos.zoom + 1.0
                        )
                    )
                }
            },
            containerColor = Color(0xFF006837),
            contentColor = Color.White
        ) {
            Icon(Icons.Default.Add, contentDescription = "Zoom In")
        }
        
        FloatingActionButton(
            onClick = {
                rutina.launch {
                    val pos = estadoCamara.position
                    estadoCamara.animateTo(
                        finalPosition = pos.copy(
                            zoom = pos.zoom - 1.0
                        )
                    )
                }
            },
            containerColor = Color(0xFF9C27B0),
            contentColor = Color.White
        ) {
            Icon(Icons.Default.Remove, contentDescription = "Zoom Out")
        }
    }
}

@Composable
fun rutaSource(puntoGN: LineString?): GeoJsonSource {
    return rememberGeoJsonSource(
        data = GeoJsonData.Features(
            geoJson = FeatureCollection<Geometry, JsonObject>(
                features = puntoGN?.let {
                    listOf(
                        Feature<Geometry, JsonObject>(
                            geometry = it,
                            properties = JsonObject(emptyMap())
                        )
                    )
                } ?: emptyList()
            )
        )
    )
}

fun propiedadaEtiqueta(titulo: String, posicion: Position): JsonObject {
    val texto = "$titulo\n%.5f , %.5f"
        .format(posicion.latitude, posicion.longitude)
    return JsonObject(mapOf("Label" to JsonPrimitive(texto)))
}

@Composable
fun puntoSource(puntoGN: Position?, titulo: String): GeoJsonSource {
    return rememberGeoJsonSource(
        data = GeoJsonData.Features(
            geoJson = FeatureCollection<Point, JsonObject>(
                features = puntoGN?.let {
                    listOf(
                        Feature<Point, JsonObject>(
                            geometry = Point(it),
                            properties = propiedadaEtiqueta(titulo, it)
                        )
                    )
                } ?: emptyList()
            )
        )
    )
}

@Composable
fun puntosFlickrSource(puntos: List<FlickrPoint>): GeoJsonSource {
    return rememberGeoJsonSource(
        data = GeoJsonData.Features(
            geoJson = FeatureCollection<Point, JsonObject>(
                features = puntos.map {
                    Feature<Point, JsonObject>(
                        geometry = Point(it.position),
                        properties = JsonObject(mapOf("Label" to JsonPrimitive(it.title)))
                    )
                }
            )
        )
    )
}

@Composable
fun DibujarPunto(texto: String, origen: GeoJsonSource, color: Color) {
    CircleLayer(
        id = "$texto-circle",
        source = origen,
        radius = const(9.dp),
        color = const(color),
        strokeColor = const(Color.White),
        strokeWidth = const(3.dp),
    )
}

@Composable
fun DibujarRutaLinea(texto: String, origen: GeoJsonSource, color: Color) {
    LineLayer(
        id = texto,
        source = origen,
        color = const(color),
        width = const(4.dp),
        cap = const(LineCap.Round),
        join = const(LineJoin.Round)
    )
}
