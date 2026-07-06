package com.example.jpbeduca2026.mapas

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.maplibre.spatialk.geojson.LineString
import org.maplibre.spatialk.geojson.Position

@Serializable
data class OsrmGeometria(val coordinates: List<List<Double>>)

@Serializable
data class OsrmRuta(val geometry: OsrmGeometria)

@Serializable
data class OsrmRespuesta(val routes: List<OsrmRuta> = emptyList())

private val httpClient = HttpClient {
    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true
            isLenient = true
        })
    }
}

suspend fun obtenerRutaPorCalle(
    origen: Position,
    destino: Position
): LineString? {
    return try {
        val url = "https://router.project-osrm.org/route/v1/driving/" +
                "${origen.longitude},${origen.latitude};" +
                "${destino.longitude},${destino.latitude}" +
                "?overview=full&geometries=geojson"
        val respuesta: OsrmRespuesta = httpClient.get(url).body()
        val coords = respuesta.routes.firstOrNull()?.geometry?.coordinates ?: return null
        LineString(coordinates = coords.map {
            Position(longitude = it[0], latitude = it[1])
        })
    } catch (e: Exception) {
        null
    }
}

@Serializable
data class FlickrPoint(val title: String, val position: Position)

suspend fun obtenerPuntosInteresFlickr(): List<FlickrPoint> {
    return try {
        val url = "https://api.flickr.com/services/feeds/geo/?g=322338@N20&lang=en-us&format=feed-georss"
        val response: String = httpClient.get(url).body()
        
        // Parsing manual simple del GeoRSS (XML) para evitar dependencias pesadas de XML
        val puntos = mutableListOf<FlickrPoint>()
        val regex = "<entry>.*?</entry>".toRegex(RegexOption.DOT_MATCHES_ALL)
        val entries = regex.findAll(response)
        
        entries.forEach { match ->
            val entry = match.value
            val title = "<title>(.*?)</title>".toRegex().find(entry)?.groupValues?.get(1) ?: "Foto"
            val geoPoint = "<georss:point>(.*?)</georss:point>".toRegex().find(entry)?.groupValues?.get(1)
            
            if (geoPoint != null) {
                val coords = geoPoint.trim().split(" ")
                if (coords.size == 2) {
                    val lat = coords[0].toDoubleOrNull()
                    val lon = coords[1].toDoubleOrNull()
                    if (lat != null && lon != null) {
                        puntos.add(FlickrPoint(title, Position(longitude = lon, latitude = lat)))
                    }
                }
            }
        }
        puntos
    } catch (e: Exception) {
        emptyList()
    }
}
