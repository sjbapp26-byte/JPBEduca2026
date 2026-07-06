package com.example.jpbeduca2026.AccesoDatos

import com.example.jpbeduca2026.Modelo.*
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class ManejadorRT {
    val database = FirebaseDatabase.getInstance("https://jpbeduca2026-default-rtdb.firebaseio.com/")
    private val refDocentes = database.getReference("Docentes")
    private val refEstudiantes = database.getReference("Estudiantes")
    private val refActividades = database.getReference("Actividades")
    private val refPuntajes = database.getReference("Puntajes")
    private val refAsignaciones = database.getReference("Asignaciones")
    private val refPreguntas = database.getReference("PreguntasQuiz")
    private val refLogros = database.getReference("Logros")
    private val refNotificaciones = database.getReference("NotificacionesDocente")
    private val refNotificacionesEst = database.getReference("NotificacionesEstudiante")
    private val refFAQ = database.getReference("PreguntasFrecuentes")
    private val refRetosCalendario = database.getReference("RetosCalendario")

    // --- MANEJO DE DOCENTES ---

    fun registrarDocente(docente: Docente, onResult: (Boolean, String?) -> Unit) {
        // Se elimina la restricción de correo único para permitir registros ilimitados
        val uid = refDocentes.push().key ?: ""
        val docenteConId = docente.copy(uid = uid)
        refDocentes.child(uid).setValue(docenteConId)
            .addOnSuccessListener { onResult(true, null) }
            .addOnFailureListener { onResult(false, it.message) }
    }

    fun loginDocente(correo: String, pass: String, onResult: (Docente?, String?) -> Unit) {
        refDocentes.orderByChild("correo").equalTo(correo).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                var encontrado = false
                for (data in snapshot.children) {
                    val docente = data.getValue(Docente::class.java)
                    if (docente != null && docente.password == pass) {
                        onResult(docente, null)
                        encontrado = true
                        break
                    }
                }
                if (!encontrado) onResult(null, "Correo o contraseña incorrectos")
            }
            override fun onCancelled(error: DatabaseError) {
                onResult(null, error.message)
            }
        })
    }

    fun actualizarPerfilDocente(uid: String, nombres: String, apellidos: String, correo: String, onResult: (Boolean) -> Unit) {
        val updates = mapOf("nombres" to nombres, "apellidos" to apellidos, "correo" to correo)
        refDocentes.child(uid).updateChildren(updates).addOnCompleteListener { onResult(it.isSuccessful) }
    }

    fun actualizarPasswordDocente(uid: String, nuevoPass: String, onResult: (Boolean) -> Unit) {
        refDocentes.child(uid).child("password").setValue(nuevoPass).addOnCompleteListener { onResult(it.isSuccessful) }
    }

    fun actualizarPinDocente(uid: String, nuevoPin: String, onResult: (Boolean) -> Unit) {
        refDocentes.child(uid).child("pin").setValue(nuevoPin).addOnCompleteListener { onResult(it.isSuccessful) }
    }

    // --- MANEJO DE ESTUDIANTES ---

    fun registrarEstudiante(estudiante: Estudiante, onResult: (Boolean, String?) -> Unit) {
        // Se elimina la restricción de correo único para permitir registros ilimitados
        val uid = refEstudiantes.push().key ?: ""
        val estudianteConId = estudiante.copy(uid = uid)
        refEstudiantes.child(uid).setValue(estudianteConId)
            .addOnSuccessListener { onResult(true, null) }
            .addOnFailureListener { onResult(false, it.message) }
    }

    fun obtenerEstudiantesPorFiltro(nivel: String, grado: String, seccion: String, onResult: (List<Estudiante>) -> Unit) {
        refEstudiantes.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lista = snapshot.children.mapNotNull { it.getValue(Estudiante::class.java) }
                    .filter { it.nivelEducativo == nivel && it.grado == grado && it.seccion == seccion }
                onResult(lista)
            }
            override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
        })
    }

    fun loginEstudiante(correo: String, onResult: (Estudiante?, String?) -> Unit) {
        refEstudiantes.orderByChild("correo").equalTo(correo).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val data = snapshot.children.firstOrNull()
                val estudiante = data?.getValue(Estudiante::class.java)
                if (estudiante != null) {
                    onResult(estudiante, null)
                } else {
                    onResult(null, "Estudiante no encontrado")
                }
            }
            override fun onCancelled(error: DatabaseError) {
                onResult(null, error.message)
            }
        })
    }

    fun obtenerPuntajesEstudiante(estudianteUid: String, onResult: (List<Puntaje>) -> Unit) {
        refPuntajes.orderByChild("estudianteUid").equalTo(estudianteUid)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val lista = snapshot.children.mapNotNull { it.getValue(Puntaje::class.java) }
                    onResult(lista)
                }
                override fun onCancelled(error: DatabaseError) {}
            })
    }

    fun obtenerLogrosEstudiante(estudianteUid: String, onResult: (List<Logro>) -> Unit) {
        refLogros.orderByChild("estudianteUid").equalTo(estudianteUid)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val lista = snapshot.children.mapNotNull { it.getValue(Logro::class.java) }
                    onResult(lista)
                }
                override fun onCancelled(error: DatabaseError) {}
            })
    }

    fun actualizarPerfilEstudiante(uid: String, nombres: String, apellidos: String, onResult: (Boolean) -> Unit) {
        val updates = mapOf("nombres" to nombres, "apellidos" to apellidos)
        refEstudiantes.child(uid).updateChildren(updates).addOnCompleteListener { onResult(it.isSuccessful) }
    }

    fun actualizarNivelEstudiante(uid: String, curso: String, nuevoNivel: String) {
        refEstudiantes.child(uid).child("nivelesPorCurso").child(curso).setValue(nuevoNivel)
        enviarNotificacionEstudiante(NotificacionEstudiante(
            estudianteUid = uid,
            titulo = "¡Subiste de Nivel en $curso!",
            mensaje = "Felicidades, ahora estás en el nivel $nuevoNivel en el área de $curso.",
            tipo = "Nivel",
            colorHex = 0xFF1976D2 // Azul
        ))
    }

    // --- MANEJO DE ACTIVIDADES Y ASIGNACIONES ---

    fun crearActividad(actividad: Actividad, onResult: (Boolean, String?) -> Unit) {
        val id = refActividades.push().key ?: ""
        refActividades.child(id).setValue(actividad.copy(id = id))
            .addOnSuccessListener { onResult(true, null) }
            .addOnFailureListener { onResult(false, it.message) }
    }

    fun asignarActividad(asignacion: Asignacion, onResult: (Boolean, String?) -> Unit) {
        val id = refAsignaciones.push().key ?: ""
        refAsignaciones.child(id).setValue(asignacion.copy(id = id))
            .addOnSuccessListener { 
                // Notificar al estudiante
                enviarNotificacionEstudiante(NotificacionEstudiante(
                    estudianteUid = asignacion.estudianteUid,
                    titulo = "Nueva Actividad Asignada",
                    mensaje = "Tu docente te ha asignado una actividad en ${asignacion.curso}.",
                    tipo = "Actividad",
                    colorHex = 0xFF00A859
                ))
                onResult(true, null) 
            }
            .addOnFailureListener { onResult(false, it.message) }
    }

    fun obtenerAsignacionesPorDocente(docenteId: String, onResult: (List<Asignacion>) -> Unit) {
        refAsignaciones.orderByChild("docenteId").equalTo(docenteId)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val lista = snapshot.children.mapNotNull { it.getValue(Asignacion::class.java) }
                    onResult(lista)
                }
                override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
            })
    }

    // --- MANEJO DE PUNTAJES Y LOGROS ---

    fun registrarPuntaje(puntaje: Puntaje, docenteId: String, estudianteNombre: String, actividadTitulo: String, onResult: (Boolean, String?) -> Unit) {
        val id = refPuntajes.push().key ?: ""
        val puntajeConId = puntaje.copy(id = id)
        refPuntajes.child(id).setValue(puntajeConId)
            .addOnSuccessListener { 
                // Al registrar puntaje, enviamos notificación al docente
                enviarNotificacionDocente(NotificacionDocente(
                    docenteId = docenteId,
                    estudianteNombre = estudianteNombre,
                    actividadTitulo = actividadTitulo,
                    juegoNombre = puntaje.juegoTipo,
                    puntajeLogrado = puntaje.puntaje,
                    estrellasLogradas = puntaje.estrellas,
                    mensaje = "$estudianteNombre completó $actividadTitulo en el juego ${puntaje.juegoTipo}"
                ))

                // También enviamos notificación al estudiante
                enviarNotificacionEstudiante(NotificacionEstudiante(
                    estudianteUid = puntaje.estudianteUid,
                    titulo = "¡Reto Completado!",
                    mensaje = "Has terminado el juego ${puntaje.juegoTipo} con ${puntaje.puntaje} puntos y ${puntaje.estrellas} estrellas.",
                    tipo = "Logro",
                    colorHex = 0xFFFBC02D // Color dorado/amarillo
                ))
                
                // Si obtuvo 3 estrellas, registrar un logro (copa)
                if (puntaje.estrellas == 3) {
                    val copaTipo = when(puntaje.nivelJugado) {
                        "Básico" -> "Bronce"
                        "Intermedio" -> "Plata"
                        "Avanzado" -> "Oro"
                        else -> "Bronce"
                    }
                    registrarLogro(Logro(
                        estudianteUid = puntaje.estudianteUid,
                        tipoLogro = "Copa",
                        nombreLogro = "Logro en ${puntaje.juegoTipo}",
                        curso = puntaje.curso,
                        copa = copaTipo,
                        estrellas = 3
                    ))
                }
                
                onResult(true, null) 
            }
            .addOnFailureListener { onResult(false, it.message) }
    }

    fun registrarLogro(logro: Logro) {
        val id = refLogros.push().key ?: ""
        refLogros.child(id).setValue(logro.copy(id = id))
    }

    // --- NOTIFICACIONES ---

    private fun enviarNotificacionDocente(notificacion: NotificacionDocente) {
        val id = refNotificaciones.push().key ?: ""
        refNotificaciones.child(id).setValue(notificacion.copy(id = id))
    }

    fun enviarNotificacionEstudiante(notificacion: NotificacionEstudiante) {
        val id = refNotificacionesEst.push().key ?: ""
        refNotificacionesEst.child(id).setValue(notificacion.copy(id = id))
    }

    fun marcarNotificacionesDocenteComoLeidas(docenteId: String) {
        refNotificaciones.orderByChild("docenteId").equalTo(docenteId).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                snapshot.children.forEach { it.ref.child("leida").setValue(true) }
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    fun marcarNotificacionesEstudianteComoLeidas(estudianteUid: String) {
        refNotificacionesEst.orderByChild("estudianteUid").equalTo(estudianteUid).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                snapshot.children.forEach { it.ref.child("leida").setValue(true) }
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    fun obtenerNotificacionesPorEstudiante(uid: String, onResult: (List<NotificacionEstudiante>) -> Unit) {
        refNotificacionesEst.orderByChild("estudianteUid").equalTo(uid)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val lista = snapshot.children.mapNotNull { it.getValue(NotificacionEstudiante::class.java) }.reversed()
                    onResult(lista)
                }
                override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
            })
    }

    fun obtenerNotificacionesPorDocente(docenteId: String, onResult: (List<NotificacionDocente>) -> Unit) {
        refNotificaciones.orderByChild("docenteId").equalTo(docenteId)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val lista = snapshot.children.mapNotNull { it.getValue(NotificacionDocente::class.java) }.reversed()
                    onResult(lista)
                }
                override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
            })
    }

    // --- FAQ ---

    fun crearPreguntaFrecuente(pregunta: PreguntaFrecuente, onResult: (Boolean) -> Unit) {
        val id = refFAQ.push().key ?: ""
        refFAQ.child(id).setValue(pregunta.copy(id = id)).addOnCompleteListener { onResult(it.isSuccessful) }
    }

    fun obtenerPreguntasFrecuentes(onResult: (List<PreguntaFrecuente>) -> Unit) {
        refFAQ.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lista = snapshot.children.mapNotNull { it.getValue(PreguntaFrecuente::class.java) }.reversed()
                onResult(lista)
            }
            override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
        })
    }


    fun marcarAsistencia(asistencia: Asistencia, onResult: (Boolean) -> Unit) {
        val id = database.getReference("Asistencia").push().key ?: ""
        database.getReference("Asistencia").child(id).setValue(asistencia.copy(id = id))
            .addOnCompleteListener { onResult(it.isSuccessful) }
    }

    fun obtenerAsistencia(grado: String, seccion: String, onResult: (List<Asistencia>) -> Unit) {
        database.getReference("Asistencia").addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lista = snapshot.children.mapNotNull { it.getValue(Asistencia::class.java) }
                    .filter { it.grado == grado && it.seccion == seccion }
                onResult(lista)
            }
            override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
        })
    }

    // --- JUEGOS ---

    fun obtenerPreguntasQuiz(asignatura: String, grado: String, dificultad: String, onResult: (List<PreguntaQuiz>) -> Unit) {
        refPreguntas.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lista = snapshot.children.mapNotNull { it.getValue(PreguntaQuiz::class.java) }
                    .filter { it.asignatura == asignatura && it.grado == grado && it.dificultad == dificultad }
                    .shuffled().take(10)
                onResult(lista)
            }
            override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
        })
    }

    // --- CALENDARIO DE RETOS ---

    fun guardarRetoCalendario(reto: RetoCalendario, onResult: (Boolean) -> Unit) {
        val ref = refRetosCalendario.child(reto.docenteId).child(reto.fecha.replace("/", "-"))
        if (reto.actividad.isBlank()) {
            ref.removeValue().addOnCompleteListener { onResult(it.isSuccessful) }
        } else {
            ref.setValue(reto).addOnCompleteListener { onResult(it.isSuccessful) }
        }
    }

    fun obtenerRetosCalendario(docenteId: String, onResult: (Map<String, String>) -> Unit) {
        refRetosCalendario.child(docenteId).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val mapa = mutableMapOf<String, String>()
                snapshot.children.forEach { data ->
                    val reto = data.getValue(RetoCalendario::class.java)
                    if (reto != null) {
                        mapa[reto.fecha] = reto.actividad
                    }
                }
                onResult(mapa)
            }
            override fun onCancelled(error: DatabaseError) { onResult(emptyMap()) }
        })
    }
}
