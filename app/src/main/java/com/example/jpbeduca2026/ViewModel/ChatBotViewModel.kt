package com.example.jpbeduca2026.ViewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class Message(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

enum class ChatState {
    IDLE,
    HELPING
}

class ChatBotViewModel : ViewModel() {
    private val _messages = mutableStateListOf<Message>()
    val messages: List<Message> get() = _messages

    private var userRole: String? = null // Se autodetectará por el contexto o se pedirá una vez

    init {
        addPIAMessage("¡Hola! 🌟 Soy PIA (Pardo Inteligencia Artificial), tu asistente inteligente. ✨ ¿Cómo puedo ayudarte hoy en JPB EDUCA? 😊")
    }

    fun sendMessage(text: String, currentRole: String? = null) {
        if (text.isBlank()) return
        if (currentRole != null) userRole = currentRole
        
        _messages.add(Message(text, true))
        
        viewModelScope.launch {
            delay(800)
            processSmartResponse(text)
        }
    }

    private fun addPIAMessage(text: String) {
        _messages.add(Message(text, false))
    }

    private fun processSmartResponse(userText: String) {
        val text = userText.lowercase()
        val isDocente = userRole == "Docente"

        val response = when {
            // Saludos
            text.contains("hola") || text.contains("buenos días") || text.contains("buenas tardes") -> {
                if (isDocente) "¡Hola, estimado colega! 👨‍🏫 Es un gusto saludarle. ¿Desea gestionar su aula, ver reportes o ayuda con alguna herramienta?"
                else "¡Hola! 👋 ¡Qué alegría verte por aquí! ¿Listo para superar nuevos retos y ganar muchas estrellas hoy? ✨"
            }

            // Ayuda con juegos (Estudiante)
            !isDocente && (text.contains("juego") || text.contains("jugar") || text.contains("ganar") || text.contains("perdí")) -> {
                "¡No te rindas! 💪 Cada juego te enseña algo nuevo. Si es de **Matemática**, fíjate bien en los números. Si es **Adivinar**, intenta descartar los números lejanos. ¡Tú puedes! 🚀"
            }
            
            // Ayuda con Soporte/App
            text.contains("soporte") || text.contains("ayuda") || text.contains("funciona") || text.contains("error") -> {
                "Si tienes problemas técnicos, asegúrate de tener buena conexión. 📶 También puedes revisar el 'Manual' en tu perfil. ¿Hay algún botón específico que no funcione? 🛠️"
            }

            // Gestión Docente
            isDocente && (text.contains("alumnos") || text.contains("aula") || text.contains("sección")) -> {
                "Desde el Dashboard puede ver el rendimiento de su aula por niveles. 📊 En 'Gestión de Aula' tiene la lista completa para asignar retos personalizados. 📝"
            }
            
            isDocente && (text.contains("reporte") || text.contains("estadística") || text.contains("copas")) -> {
                "Los reportes de avance muestran el progreso real en porcentaje. 📈 Puede identificar quiénes ya alcanzaron el nivel 'Avanzado' y quiénes necesitan un empujoncito. 🏆"
            }

            // Bienvenida/Información Institucional
            text.contains("colegio") || text.contains("pardo") || text.contains("institución") -> {
                "I.E.E. José Pardo y Barreda es nuestra alma mater. 🏫 Aquí en la app, estamos digitalizando el aprendizaje para que sea divertido y moderno para todos. 🎓"
            }

            // Despedida
            text.contains("gracias") || text.contains("chau") || text.contains("adiós") -> {
                "¡De nada! 😊 Siempre es un placer ayudarte. ¡Sigue brillando y esforzándote! 🌟 ¡Hasta pronto!"
            }

            // Casos específicos de juegos (Matemática)
            text.contains("sumar") || text.contains("operación") || text.contains("calculadora") -> {
                "¡Las sumas son la base de todo! 🔢 Intenta imaginar que los números son caramelos 🍬 y los vas juntando en una bolsa. ¡Es más fácil así!"
            }

            else -> {
                if (isDocente) "Entiendo. Como PIA, puedo ayudarle con la gestión de actividades o análisis de datos. 💡 ¿Desea que profundicemos en algún tema pedagógico?"
                else "¡Qué interesante! 🧠 Cuéntame un poquito más para poder darte la mejor pista. ¡Confío en tu ingenio, pequeño genio! 🌈"
            }
        }
        addPIAMessage(response)
    }
}
