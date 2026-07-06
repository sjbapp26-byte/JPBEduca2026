package com.example.jpbeduca2026.mapas

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.jpbeduca2026.ui.theme.*
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.camera.rememberCameraState
import org.maplibre.compose.map.*
import org.maplibre.compose.style.rememberStyleState
import org.maplibre.compose.style.BaseStyle
import org.maplibre.compose.util.ClickResult
import org.maplibre.spatialk.geojson.Position
import org.maplibre.spatialk.geojson.LineString
import kotlinx.coroutines.launch
import kotlin.math.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapasUI(
    onBack: () -> Unit,
    bottomPadding: androidx.compose.ui.unit.Dp = 0.dp
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val auditorioJPB = Position(longitude = -76.131454, latitude = -13.410658)
    
    val cameraState = rememberCameraState(
        firstPosition = CameraPosition(
            target = auditorioJPB,
            zoom = 15.5
        )
    )
    
    var puntoOrigen by remember { mutableStateOf<Position?>(null) }
    var puntoDestino by remember { mutableStateOf<Position?>(auditorioJPB) } 
    var rutaCalculada by remember { mutableStateOf<LineString?>(null) }
    var distanciaKm by remember { mutableDoubleStateOf(0.0) }
    
    var permissionGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        )
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        permissionGranted = isGranted
    }

    val fusedLocationClient: FusedLocationProviderClient = remember { 
        LocationServices.getFusedLocationProviderClient(context) 
    }

    fun isGpsEnabled(): Boolean {
        val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
    }

    fun obtenerMiUbicacion() {
        if (!isGpsEnabled()) return
        if (permissionGranted) {
            try {
                fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
                    location?.let {
                        val pos = Position(longitude = it.longitude, latitude = it.latitude)
                        puntoOrigen = pos
                        scope.launch {
                            cameraState.animateTo(CameraPosition(target = pos, zoom = 15.0))
                        }
                    }
                }
            } catch (e: SecurityException) {
            }
        } else {
            launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        if (!permissionGranted) {
            launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    LaunchedEffect(puntoOrigen, puntoDestino) {
        if (puntoOrigen != null && puntoDestino != null) {
            val ruta = obtenerRutaPorCalle(puntoOrigen!!, puntoDestino!!)
            rutaCalculada = ruta
            distanciaKm = if (ruta != null) {
                calcularDistanciaRuta(ruta)
            } else {
                calcularDistanciaHaversine(puntoOrigen!!, puntoDestino!!)
            }
        }
    }

    // Cargar puntos de Flickr
    var flickrPoints by remember { mutableStateOf<List<FlickrPoint>>(emptyList()) }
    LaunchedEffect(Unit) {
        flickrPoints = obtenerPuntosInteresFlickr()
    }

    val styleState = rememberStyleState()

    Scaffold(
        containerColor = Color.White,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            // Header estilizado con curvas y degradado
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MainGreen,
                shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp),
                shadowElevation = 10.dp
            ) {
                Box(
                    modifier = Modifier
                        .background(Brush.verticalGradient(listOf(DarkGreen, MainGreen)))
                        .padding(top = 45.dp, bottom = 25.dp, start = 20.dp, end = 20.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.background(White.copy(alpha = 0.25f), CircleShape)
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = White)
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Column {
                            Text(
                                "Ruta Académica",
                                color = White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Black
                            )
                            Text(
                                "I.E.E. JOSÉ PARDO Y BARREDA",
                                color = AccentYellow,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            MaplibreMap(
                modifier = Modifier.fillMaxSize(),
                baseStyle = BaseStyle.Uri("https://tiles.openfreemap.org/styles/liberty"),
                cameraState = cameraState,
                styleState = styleState,
                onMapClick = { punto, _ ->
                    puntoOrigen = punto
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
                val origenSource = puntoSource(puntoOrigen, "Inicio")
                val destinoSource = puntoSource(puntoDestino, "I.E.E. José Pardo")
                val rSource = rutaSource(rutaCalculada)
                val flickrSource = puntosFlickrSource(flickrPoints)
                
                DibujarRutaLinea("ruta-linea", rSource, Color(0xFF1976D2))
                DibujarPunto("origen-punto", origenSource, Color(0xFF00C853))
                DibujarPunto("destino-punto", destinoSource, Color(0xFFD50000))
                DibujarPunto("flickr-puntos", flickrSource, AccentYellow)
            }
            
            Column(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 16.dp, bottom = bottomPadding + 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FloatingActionButton(
                    onClick = { obtenerMiUbicacion() },
                    containerColor = White,
                    contentColor = MainGreen,
                    shape = CircleShape,
                    modifier = Modifier.size(54.dp)
                ) { Icon(Icons.Default.MyLocation, null) }

                FloatingActionButton(
                    onClick = { puntoOrigen = null; rutaCalculada = null },
                    containerColor = White,
                    contentColor = Color.Red,
                    shape = CircleShape,
                    modifier = Modifier.size(54.dp)
                ) { Icon(Icons.Default.Delete, null) }
                
                BotonesMapa(
                    rutina = scope,
                    estadoCamara = cameraState,
                    evento = { }
                )
            }

            if (puntoOrigen != null) {
                Card(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(start = 20.dp, end = 20.dp, bottom = bottomPadding + 24.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = White.copy(alpha = 0.95f)),
                    elevation = CardDefaults.cardElevation(12.dp),
                    border = BorderStroke(2.dp, MainGreen.copy(alpha = 0.3f))
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp), 
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = MainGreen.copy(alpha = 0.1f), 
                            shape = RoundedCornerShape(14.dp), 
                            modifier = Modifier.size(48.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Navigation, null, tint = MainGreen, modifier = Modifier.size(26.dp))
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Trayecto al Pardo", fontWeight = FontWeight.Black, fontSize = 16.sp, color = DarkGreen)
                            Text("Distancia: %.2f km".format(distanciaKm), fontSize = 12.sp, color = GrayText, fontWeight = FontWeight.Bold)
                        }
                        
                        IconButton(
                            onClick = { },
                            modifier = Modifier.background(MainGreen.copy(alpha = 0.1f), CircleShape)
                        ) {
                            Icon(Icons.Default.Navigation, null, tint = MainGreen)
                        }
                    }
                }
            }
        }
    }
}

// Helpers Geográficos
fun calcularDistanciaHaversine(p1: Position, p2: Position): Double {
    val r = 6371.0
    val dLat = Math.toRadians(p2.latitude - p1.latitude)
    val dLon = Math.toRadians(p2.longitude - p1.longitude)
    val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(Math.toRadians(p1.latitude)) * cos(Math.toRadians(p2.latitude)) *
            sin(dLon / 2) * sin(dLon / 2)
    val c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))
    return r * c
}

fun calcularDistanciaRuta(ruta: LineString): Double {
    var total = 0.0
    val coords = ruta.coordinates
    for (i in 0 until coords.size - 1) {
        total += calcularDistanciaHaversine(coords[i], coords[i + 1])
    }
    return total
}
