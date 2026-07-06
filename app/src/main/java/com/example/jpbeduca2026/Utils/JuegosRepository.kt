package com.example.jpbeduca2026.Utils

import com.example.jpbeduca2026.Modelo.CrosswordWord

object JuegosRepository {
    
    fun getCrosswordData(curso: String): List<CrosswordWord> {
        return when(curso) {
            "Matemática" -> listOf(
                CrosswordWord("SUMA", "Operación de adición", 0, 0, true),
                CrosswordWord("RESTA", "Operación de sustracción", 0, 0, false),
                CrosswordWord("DIEZ", "Cinco más cinco", 4, 1, true),
                CrosswordWord("MULTIPLICAR", "Suma repetida", 2, 0, true)
            )
            "Comunicación" -> listOf(
                CrosswordWord("VERBO", "Acción o estado", 1, 1, true),
                CrosswordWord("POEMA", "Texto lírico con rima", 1, 1, false),
                CrosswordWord("LECTURA", "Acción de leer", 4, 2, true),
                CrosswordWord("ADJETIVO", "Cualidad del sustantivo", 0, 5, false)
            )
            "Ciencia y Ambiente" -> listOf(
                CrosswordWord("PLANTA", "Ser vivo que hace fotosíntesis", 1, 0, true),
                CrosswordWord("AGUA", "Líquido vital", 0, 3, false),
                CrosswordWord("TIERRA", "Nuestro planeta", 4, 1, true),
                CrosswordWord("SOL", "Nuestra estrella", 2, 6, false)
            )
            "Inglés" -> listOf(
                CrosswordWord("APPLE", "Manzana", 1, 1, true),
                CrosswordWord("SCHOOL", "Colegio", 1, 1, false),
                CrosswordWord("TEACHER", "Profesor", 5, 2, true),
                CrosswordWord("BOOK", "Libro", 0, 4, false)
            )
            "Religión" -> listOf(
                CrosswordWord("BIBLIA", "Libro sagrado", 1, 2, true),
                CrosswordWord("JESUS", "Hijo de Dios", 1, 2, false),
                CrosswordWord("AMOR", "Mandamiento principal", 5, 1, true),
                CrosswordWord("FE", "Creer sin ver", 3, 5, false)
            )
            else -> emptyList()
        }
    }

    fun getSortingData(curso: String): Triple<String, String, List<Pair<String, Int>>> {
        return when(curso) {
            "Comunicación" -> Triple("VERBO", "ADJETIVO", listOf("CORRER" to 1, "LINDO" to 2, "SALTAR" to 1, "AZUL" to 2, "REIR" to 1, "INTELIGENTE" to 2, "CANTAR" to 1, "FUERTE" to 2))
            "Ciencia y Ambiente" -> Triple("RECICLABLE", "ORGÁNICO", listOf("PLÁSTICO" to 1, "MANZANA" to 2, "VIDRIO" to 1, "PAPA" to 2, "PAPEL" to 1, "HOJAS" to 2, "LATA" to 1, "PAN" to 2))
            "Religión" -> Triple("MANDAMIENTO", "PECADO", listOf("AMAR" to 1, "MENTIR" to 2, "HONRAR" to 1, "ROBAR" to 2, "AYUDAR" to 1, "ODIAR" to 2, "ORAR" to 1, "MATAR" to 2))
            else -> Triple("TIPO A", "TIPO B", listOf("A1" to 1, "B1" to 2))
        }
    }

    fun getUnscrambleData(curso: String): List<String> {
        return when(curso) {
            "Comunicación" -> listOf("EL PERRO CORRE RÁPIDO", "LA MAMA AMA AL HIJO", "ESTUDIAR ES MUY DIVERTIDO", "ME GUSTA LEER CUENTOS")
            "Inglés" -> listOf("I LOVE MY SCHOOL", "THE APPLE IS RED", "DOGS ARE GOOD FRIENDS", "LEARNING ENGLISH IS EASY")
            "Religión" -> listOf("DIOS ES AMOR SIEMPRE", "JESÚS NACIÓ EN BELÉN", "DEBEMOS AMAR AL PRÓJIMO")
            else -> listOf("EL JPB ES EL MEJOR")
        }
    }
}
