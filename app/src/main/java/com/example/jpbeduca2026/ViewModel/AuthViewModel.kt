package com.example.jpbeduca2026.ViewModel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jpbeduca2026.AccesoDatos.ManejadorRT
import com.example.jpbeduca2026.Modelo.Asignacion
import com.example.jpbeduca2026.Modelo.NotificacionDocente
import com.example.jpbeduca2026.Modelo.Puntaje
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val manejador = ManejadorRT()

    var currentUid by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var nombreCompleto by mutableStateOf("")
    var nivel by mutableStateOf("")
    var grado by mutableStateOf("")
    var seccion by mutableStateOf("")
    var nivelActual by mutableStateOf("Básico")
    var nivelesPorCurso = mutableStateMapOf<String, String>()
    var esDocente by mutableStateOf(false)
    var asignaturaDocente by mutableStateOf("")

    // Datos adicionales para Docente
    var docenteNombres by mutableStateOf("")
    var docenteApellidos by mutableStateOf("")
    var docenteEmailInst by mutableStateOf("")
    var docentePin by mutableStateOf("")
    var docenteDni by mutableStateOf("")

    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf("")
    var loginEnabled by mutableStateOf(true)
    var attempts by mutableStateOf(0)
    var lockoutTimeRemaining by mutableIntStateOf(0)

    var puntajesEstudiante = mutableStateListOf<com.example.jpbeduca2026.Modelo.Puntaje>()
    var logrosEstudiante = mutableStateListOf<com.example.jpbeduca2026.Modelo.Logro>()
    var notificaciones = mutableStateListOf<com.example.jpbeduca2026.Modelo.NotificacionDocente>()
    var notificacionesEstudiante = mutableStateListOf<com.example.jpbeduca2026.Modelo.NotificacionEstudiante>()
    var estudiantesSeccion = mutableStateListOf<com.example.jpbeduca2026.Modelo.Estudiante>()
    var asistenciaHoy = mutableStateListOf<com.example.jpbeduca2026.Modelo.Asistencia>()
    var retosCalendario = mutableStateMapOf<String, String>()
    
    val countNotificacionesLeidas: Int
        get() = notificaciones.count { !it.leida }
        
    val countNotificacionesEstLeidas: Int
        get() = notificacionesEstudiante.count { !it.leida }

    val totalEstrellas: Int
        get() = puntajesEstudiante.sumOf { it.estrellas }
        
    val totalPuntos: Int
        get() = puntajesEstudiante.sumOf { it.puntaje }

    var avisosGenerales = mutableStateListOf<com.example.jpbeduca2026.Modelo.Aviso>()
    val statsAlumnosCurso = mutableStateMapOf<String, Pair<Int, Int>>() // uid -> (puntos, estrellas)
    val logrosAlumnosCurso = mutableStateListOf<com.example.jpbeduca2026.Modelo.Logro>()

    fun loginEstudiante(onLoginSuccess: () -> Unit) {
        if (!validateFields(conPassword = false)) return
        isLoading = true
        manejador.loginEstudiante(email) { estudiante, error ->
            isLoading = false
            if (estudiante != null) {
                currentUid = estudiante.uid
                nombreCompleto = "${estudiante.nombres} ${estudiante.apellidos}"
                nivel = estudiante.nivelEducativo
                grado = estudiante.grado
                seccion = estudiante.seccion
                nivelActual = estudiante.nivelActual
                nivelesPorCurso.clear()
                nivelesPorCurso.putAll(estudiante.nivelesPorCurso)
                esDocente = false
                errorMessage = ""
                attempts = 0
                cargarDatosAdicionales()
                onLoginSuccess()
            } else {
                manejarErrorLogin(error ?: "Error desconocido")
            }
        }
    }

    fun loginDocente(onLoginSuccess: () -> Unit) {
        if (!validateFields(conPassword = true)) return
        isLoading = true
        manejador.loginDocente(email, password) { docente, error ->
            isLoading = false
            if (docente != null) {
                currentUid = docente.uid
                docenteNombres = docente.nombres
                docenteApellidos = docente.apellidos
                docenteEmailInst = docente.correo
                docentePin = docente.pin
                docenteDni = docente.dni
                asignaturaDocente = docente.asignatura
                
                nombreCompleto = "${docente.nombres} ${docente.apellidos}"
                nivel = docente.nivelEducativo
                grado = docente.grado
                seccion = docente.seccion
                esDocente = true
                errorMessage = ""
                attempts = 0
                cargarDatosAdicionales()
                onLoginSuccess()
            } else {
                manejarErrorLogin(error ?: "Error desconocido")
            }
        }
    }

    var misAsignacionesDocente = mutableStateListOf<com.example.jpbeduca2026.Modelo.Asignacion>()

    private fun cargarDatosAdicionales() {
        avisosGenerales.clear()
        avisosGenerales.add(com.example.jpbeduca2026.Modelo.Aviso("Bienvenidos al tercer trimestre en el JPB EDUCA.", com.example.jpbeduca2026.ui.theme.MainGreen))
        avisosGenerales.add(com.example.jpbeduca2026.Modelo.Aviso("Recordatorio: Concurso de Matemáticas este viernes.", com.example.jpbeduca2026.ui.theme.AccentYellow))

        if (!esDocente) {
            manejador.obtenerPuntajesEstudiante(currentUid) {
                puntajesEstudiante.clear()
                puntajesEstudiante.addAll(it)
                val cursos = it.map { p -> p.curso }.distinct()
                cursos.forEach { curso -> verificarProgresoNivel(curso) }
            }
            manejador.obtenerLogrosEstudiante(currentUid) {
                logrosEstudiante.clear()
                logrosEstudiante.addAll(it)
            }
            manejador.obtenerNotificacionesPorEstudiante(currentUid) {
                notificacionesEstudiante.clear()
                notificacionesEstudiante.addAll(it)
            }
            manejador.obtenerEstudiantesPorFiltro(nivel, grado, seccion) {
                estudiantesSeccion.clear()
                estudiantesSeccion.addAll(it.sortedBy { est -> est.apellidos })
            }
        } else {
            manejador.obtenerNotificacionesPorDocente(currentUid) {
                notificaciones.clear()
                notificaciones.addAll(it)
            }
            manejador.obtenerEstudiantesPorFiltro(nivel, grado, seccion) {
                estudiantesSeccion.clear()
                val ordenados = it.sortedBy { est -> est.apellidos }
                estudiantesSeccion.addAll(ordenados)
                statsAlumnosCurso.clear()
                logrosAlumnosCurso.clear()
                it.forEach { est ->
                    manejador.obtenerPuntajesEstudiante(est.uid) { puntajes ->
                        val filtrados = puntajes.filter { p -> p.curso == asignaturaDocente }
                        val puntos = filtrados.sumOf { p -> p.puntaje }
                        val estrellas = filtrados.sumOf { p -> p.estrellas }
                        statsAlumnosCurso[est.uid] = Pair(puntos, estrellas)
                    }
                    manejador.obtenerLogrosEstudiante(est.uid) { logros ->
                        val filtradosLogros = logros.filter { l -> l.curso == asignaturaDocente }
                        // Evitar duplicados si el listener se dispara varias veces
                        filtradosLogros.forEach { fl ->
                            if (!logrosAlumnosCurso.any { it.id == fl.id }) {
                                logrosAlumnosCurso.add(fl)
                            }
                        }
                    }
                }
            }
            manejador.obtenerAsignacionesPorDocente(currentUid) {
                misAsignacionesDocente.clear()
                misAsignacionesDocente.addAll(it)
            }
            manejador.obtenerRetosCalendario(currentUid) {
                retosCalendario.clear()
                retosCalendario.putAll(it)
            }
            cargarAsistenciaDocente()
        }
    }

    fun guardarRetoCalendario(fecha: String, actividad: String) {
        val reto = com.example.jpbeduca2026.Modelo.RetoCalendario(
            docenteId = currentUid,
            fecha = fecha,
            actividad = actividad
        )
        manejador.guardarRetoCalendario(reto) {
            // El listener en cargarDatosAdicionales se encargará de actualizar retosCalendario
        }
    }

    fun verificarProgresoNivel(curso: String) {
        if (esDocente) return

        val juegosBasicoTresEstrellas = puntajesEstudiante
            .filter { it.curso == curso && it.nivelJugado == "Básico" && it.estrellas == 3 }
            .map { it.juegoTipo }
            .distinct()
            .size

        val juegosIntermedioTresEstrellas = puntajesEstudiante
            .filter { it.curso == curso && it.nivelJugado == "Intermedio" && it.estrellas == 3 }
            .map { it.juegoTipo }
            .distinct()
            .size

        val nivelActualCurso = nivelesPorCurso[curso] ?: "Básico"

        when (nivelActualCurso) {
            "Básico" -> {
                if (juegosBasicoTresEstrellas >= 1) {
                    subirNivel(curso, "Intermedio")
                }
            }
            "Intermedio" -> {
                if (juegosIntermedioTresEstrellas >= 2) {
                    subirNivel(curso, "Avanzado")
                }
            }
        }
    }

    fun registrarAsistencia(onResult: (Boolean) -> Unit) {
        val asis = com.example.jpbeduca2026.Modelo.Asistencia(
            estudianteUid = currentUid,
            estudianteNombre = nombreCompleto,
            grado = grado,
            seccion = seccion,
            fecha = System.currentTimeMillis()
        )
        manejador.marcarAsistencia(asis) { success ->
            if (success) {
                // Opcional: cargar asistencia localmente si es necesario
            }
            onResult(success)
        }
    }

    fun cargarAsistenciaDocente() {
        manejador.obtenerAsistencia(grado, seccion) {
            asistenciaHoy.clear()
            asistenciaHoy.addAll(it)
        }
    }

    fun crearAsignacionPro(asignacion: Asignacion, paraTodos: Boolean, onResult: (Boolean) -> Unit) {
        if (paraTodos) {
            var fallos = 0
            val total = estudiantesSeccion.size
            if (total == 0) { onResult(false); return }
            estudiantesSeccion.forEach { est ->
                val individual = asignacion.copy(estudianteUid = est.uid, estudianteNombre = "${est.nombres} ${est.apellidos}")
                manejador.asignarActividad(individual) { success, _ ->
                    if (success) {
                        enviarNotificacionEstudiante(est.uid, "¡Nuevo Reto Asignado!", "Tu docente de $asignaturaDocente ha dejado una tarea: ${asignacion.juegoTipo}.")
                    } else fallos++
                }
            }
            onResult(fallos == 0)
        } else {
            val objetivo = estudiantesSeccion.find { "${it.nombres} ${it.apellidos}".equals(asignacion.estudianteNombre, ignoreCase = true) }
            if (objetivo != null) {
                val finalAsig = asignacion.copy(estudianteUid = objetivo.uid)
                manejador.asignarActividad(finalAsig) { success, _ ->
                    if (success) enviarNotificacionEstudiante(objetivo.uid, "¡Reto Personal!", "El profesor ha asignado ${asignacion.juegoTipo} para ti.")
                    onResult(success)
                }
            } else onResult(false)
        }
    }

    private fun enviarNotificacionEstudiante(uid: String, titulo: String, mensaje: String) {
        val noti = com.example.jpbeduca2026.Modelo.NotificacionEstudiante(
            estudianteUid = uid,
            titulo = titulo,
            mensaje = mensaje,
            tipo = "Actividad",
            colorHex = 0xFF1976D2
        )
        manejador.enviarNotificacionEstudiante(noti)
    }

    fun editarPerfil(nuevosNombres: String, nuevosApellidos: String, onSuccess: () -> Unit) {
        val primerNombre = nuevosNombres.trim().split(" ").firstOrNull()?.lowercase() ?: ""
        val primerApellido = nuevosApellidos.trim().split(" ").firstOrNull()?.lowercase() ?: ""
        val nuevoCorreo = if (primerNombre.isNotEmpty() && primerApellido.isNotEmpty()) "$primerNombre.$primerApellido@jpb.edu.com" else email
        val updates = mapOf("nombres" to nuevosNombres, "apellidos" to nuevosApellidos, "correo" to nuevoCorreo)
        manejador.database.getReference("Estudiantes").child(currentUid).updateChildren(updates).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                nombreCompleto = "$nuevosNombres $nuevosApellidos"; email = nuevoCorreo; onSuccess()
            }
        }
    }

    fun editarPerfilDocente(nombres: String, apellidos: String, correo: String, onSuccess: () -> Unit) {
        manejador.actualizarPerfilDocente(currentUid, nombres, apellidos, correo) { success ->
            if (success) {
                docenteNombres = nombres; docenteApellidos = apellidos; docenteEmailInst = correo; nombreCompleto = "$nombres $apellidos"; onSuccess()
            }
        }
    }

    fun actualizarPassword(nuevoPass: String, onSuccess: () -> Unit) {
        manejador.actualizarPasswordDocente(currentUid, nuevoPass) { if(it) onSuccess() }
    }

    fun actualizarPin(nuevoPin: String, onSuccess: () -> Unit) {
        manejador.actualizarPinDocente(currentUid, nuevoPin) { if(it) { docentePin = nuevoPin; onSuccess() } }
    }

    fun marcarNotificacionesLeidas() {
        if (esDocente) manejador.marcarNotificacionesDocenteComoLeidas(currentUid)
        else manejador.marcarNotificacionesEstudianteComoLeidas(currentUid)
    }

    fun enviarPreguntaFAQ(pregunta: String, calificacion: Int, onSuccess: () -> Unit) {
        val faq = com.example.jpbeduca2026.Modelo.PreguntaFrecuente(usuarioId = currentUid, usuarioNombre = nombreCompleto, pregunta = pregunta, calificacionApp = calificacion)
        manejador.crearPreguntaFrecuente(faq) { if(it) onSuccess() }
    }

    fun subirNivel(curso: String, nuevoNivel: String) {
        nivelesPorCurso[curso] = nuevoNivel
        manejador.actualizarNivelEstudiante(currentUid, curso, nuevoNivel)
    }

    private fun manejarErrorLogin(error: String) {
        attempts++
        if (attempts >= 3) startLockout()
        else errorMessage = "$error. Intento $attempts de 3."
    }

    private fun validateFields(conPassword: Boolean): Boolean {
        val emailTrim = email.trim().lowercase()
        if (emailTrim.isEmpty()) { errorMessage = "El correo es obligatorio."; return false }
        if (!emailTrim.endsWith("@jpb.edu.com")) { errorMessage = "Solo se permite el correo institucional @jpb.edu.com"; return false }
        if (conPassword && password.isEmpty()) { errorMessage = "La contraseña es obligatoria."; return false }
        return true
    }

    private fun startLockout() {
        loginEnabled = false
        lockoutTimeRemaining = 30
        viewModelScope.launch {
            while (lockoutTimeRemaining > 0) {
                errorMessage = "Demasiados intentos. Bloqueado por $lockoutTimeRemaining s."
                delay(1000)
                lockoutTimeRemaining--
            }
            loginEnabled = true
            attempts = 0
            errorMessage = ""
        }
    }

    fun resetState() {
        email = ""; password = ""; errorMessage = ""; isLoading = false
    }
}
