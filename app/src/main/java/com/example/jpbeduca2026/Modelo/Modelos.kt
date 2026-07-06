package com.example.jpbeduca2026.Modelo

data class Docente(
    val uid: String = "",
    val nombres: String = "",
    val apellidos: String = "",
    val correo: String = "",
    val password: String = "",
    val pin: String = "", // PIN de hasta 6 dígitos
    val dni: String = "",
    val nivelEducativo: String = "",
    val grado: String = "",
    val seccion: String = "",
    val asignatura: String = ""
)

data class Estudiante(
    val uid: String = "",
    val nombres: String = "",
    val apellidos: String = "",
    val correo: String = "",
    val nivelEducativo: String = "",
    val grado: String = "",
    val seccion: String = "",
    val nivelActual: String = "Básico", // Básico, Intermedio, Avanzado
    val nivelesPorCurso: Map<String, String> = emptyMap()
)

data class Actividad(
    val id: String = "",
    val docenteId: String = "",
    val titulo: String = "",
    val descripcion: String = "",
    val tipoJuego: String = "", // Quiz, Memoria, Sudoku, Pupiletras, Adivinanza, Ajedrez
    val asignatura: String = "",
    val grado: String = "",
    val seccion: String = "",
    val nivelDificultad: String = "Básico",
    val estrellasRequeridas: Int = 0,
    val fechaCreacion: Long = System.currentTimeMillis()
)

data class Puntaje(
    val id: String = "",
    val estudianteUid: String = "",
    val juegoTipo: String = "",
    val puntaje: Int = 0,
    val estrellas: Int = 0,
    val fecha: Long = System.currentTimeMillis(),
    val nivelJugado: String = "",
    val curso: String = "Matemáticas"
)

data class Asignacion(
    val id: String = "",
    val docenteId: String = "",
    val estudianteUid: String = "",
    val estudianteNombre: String = "",
    val curso: String = "",
    val puntajeObjetivo: Int = 0,
    val estrellasObjetivo: Int = 0,
    val juegoTipo: String = "Cualquiera",
    val nivelRequerido: String = "",
    val completado: Boolean = false
)

data class Challenge3Anios(
    val id: String = "",
    val consigna: String = "",
    val imagenBase: String = "",
    val opciones: List<String> = emptyList(),
    val respuestaCorrecta: Int = 0,
    val feedback: String = ""
)

data class PreguntaQuiz(
    val id: String = "",
    val pregunta: String = "",
    val opciones: List<String> = emptyList(),
    val respuestaCorrecta: Int = 0,
    val asignatura: String = "",
    val dificultad: String = "",
    val grado: String = "",
    val guiaAudio: String = ""
)

data class Logro(
    val id: String = "",
    val estudianteUid: String = "",
    val tipoLogro: String = "", // Medalla, Estrella, Trofeo, Copa
    val nombreLogro: String = "",
    val curso: String = "",
    val copa: String = "", // Oro, Plata, Bronce
    val estrellas: Int = 0,
    val fecha: Long = System.currentTimeMillis()
)

data class NotificacionDocente(
    val id: String = "",
    val docenteId: String = "",
    val estudianteNombre: String = "",
    val actividadTitulo: String = "",
    val juegoNombre: String = "",
    val puntajeLogrado: Int = 0,
    val estrellasLogradas: Int = 0,
    val tipo: String = "Actividad", // Actividad, Perfil, Seguridad
    val mensaje: String = "",
    val leida: Boolean = false,
    val fecha: Long = System.currentTimeMillis()
)

data class NotificacionEstudiante(
    val id: String = "",
    val estudianteUid: String = "",
    val titulo: String = "",
    val mensaje: String = "",
    val tipo: String = "Actividad", // Actividad, Nivel, Logro, Perfil
    val colorHex: Long = 0xFF00A859,
    val leida: Boolean = false,
    val fecha: Long = System.currentTimeMillis()
)

data class PreguntaFrecuente(
    val id: String = "",
    val usuarioId: String = "",
    val usuarioNombre: String = "",
    val pregunta: String = "",
    val respuesta: String = "",
    val calificacionApp: Int = 0,
    val fecha: Long = System.currentTimeMillis()
)

data class Asistencia(
    val id: String = "",
    val estudianteUid: String = "",
    val estudianteNombre: String = "",
    val grado: String = "",
    val seccion: String = "",
    val fecha: Long = System.currentTimeMillis()
)

data class CrosswordWord(
    val word: String,
    val clue: String,
    val row: Int,
    val col: Int,
    val isHorizontal: Boolean
)

data class ConfiguracionEsfera(
    val id: Int = 0,
    val nivel: String = "",
    val min: Int = 0,
    val max: Int = 0,
    val numeroSecreto: Int = 0,
    val textoEsfera: String = "",
    val recursoVisual: String = "",
    val mensajeExito: String = ""
)

data class DesafioOperacion(
    val id: Int = 0,
    val nivel: String = "",
    val historiaAudio: String = "",
    val elementoIzq: String = "",
    val operador: String = "",
    val elementoMedio: String = "",
    val resultadoDerecha: String = "",
    val opciones: List<String> = emptyList(),
    val respuestaCorrecta: String = "",
    val vacioPos: Int = 0 // 0: Izq, 1: Medio, 2: Der
)

data class ParejaMemoria(
    val id: Int = 0,
    val a: String = "",
    val b: String = ""
)

data class PartidaMemoria(
    val id: Int = 0,
    val nivel: String = "",
    val textoGuia: String = "",
    val parejas: List<ParejaMemoria> = emptyList()
)

data class SopaLetrasConfig(
    val id: Int = 0,
    val nivel: String = "",
    val palabras: List<String> = emptyList(),
    val filas: Int = 0,
    val columnas: Int = 0,
    val matriz: List<List<String>> = emptyList(),
    val guiaAudio: String = ""
)

data class RetoCalendario(
    val id: String = "",
    val docenteId: String = "",
    val fecha: String = "", // Formato "d/M/yyyy"
    val actividad: String = ""
)
