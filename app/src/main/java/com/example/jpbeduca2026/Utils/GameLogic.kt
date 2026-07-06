package com.example.jpbeduca2026.Utils

import androidx.compose.ui.graphics.Color
import com.example.jpbeduca2026.Modelo.PreguntaQuiz
import com.example.jpbeduca2026.Modelo.ConfiguracionEsfera
import com.example.jpbeduca2026.Modelo.DesafioOperacion
import com.example.jpbeduca2026.Modelo.PartidaMemoria
import com.example.jpbeduca2026.Modelo.ParejaMemoria
import com.example.jpbeduca2026.Modelo.SopaLetrasConfig
import com.example.jpbeduca2026.Modelo.Challenge3Anios
import kotlin.math.pow

object GameLogic {

    // --- INGLÉS PRIMARY ---

    private val bancoPreguntasInglesPrimaria = listOf(
        // BASIC
        PreguntaQuiz("IE1", "How do you say 'Hola' in English?", listOf("Hello", "Goodbye", "Please", "Thanks"), 0, "Inglés", "Básico", "Primaria", "Hello"),
        PreguntaQuiz("IE2", "What color is a red apple?", listOf("Red", "Blue", "Yellow", "Green"), 0, "Inglés", "Básico", "Primaria", "Red"),
        PreguntaQuiz("IE3", "Count: 1, 2, ...?", listOf("3", "4", "5", "0"), 0, "Inglés", "Básico", "Primaria", "Three"),
        PreguntaQuiz("IE4", "What is 'Gato' in English?", listOf("Cat", "Dog", "Bird", "Fish"), 0, "Inglés", "Básico", "Primaria", "Cat"),
        PreguntaQuiz("IE5", "What is 'Sol' in English?", listOf("Sun", "Moon", "Star", "Cloud"), 0, "Inglés", "Básico", "Primaria", "Sun"),

        // INTERMEDIATE
        PreguntaQuiz("IE6", "Translate: 'Mi familia'", listOf("My family", "My friend", "My house", "My school"), 0, "Inglés", "Intermedio", "Primaria", "My family"),
        PreguntaQuiz("IE7", "What is the opposite of 'Happy'?", listOf("Sad", "Angry", "Tired", "Hungry"), 0, "Inglés", "Intermedio", "Primaria", "Sad"),
        PreguntaQuiz("IE8", "Which day is after Monday?", listOf("Tuesday", "Wednesday", "Thursday", "Friday"), 0, "Inglés", "Intermedio", "Primaria", "Tuesday"),
        PreguntaQuiz("IE9", "How many fingers do you have?", listOf("Ten", "Five", "Two", "Eight"), 0, "Inglés", "Intermedio", "Primaria", "Ten"),

        // ADVANCED
        PreguntaQuiz("IE10", "I ____ to school every day.", listOf("go", "goes", "going", "went"), 0, "Inglés", "Avanzado", "Primaria", "go"),
        PreguntaQuiz("IE11", "Which one is a fruit?", listOf("Orange", "Potato", "Bread", "Milk"), 0, "Inglés", "Avanzado", "Primaria", "Orange"),
        PreguntaQuiz("IE12", "She ____ a beautiful song.", listOf("sings", "sing", "singing", "sang"), 0, "Inglés", "Avanzado", "Primaria", "sings"),
        PreguntaQuiz("IE13", "The elephant is ____ than the mouse.", listOf("bigger", "smaller", "faster", "slower"), 0, "Inglés", "Avanzado", "Primaria", "bigger")
    )

    private val bancoSopaInglesPrimaria = listOf(
        SopaLetrasConfig(701, "Básico", listOf("HELLO", "RED"), 5, 5, listOf(listOf("H","E","L","L","O"),listOf("R","E","D","A","B"),listOf("X","Y","Z","W","Q"),listOf("M","N","O","P","L"),listOf("S","T","U","V","K")), "Find HELLO and RED!"),
        SopaLetrasConfig(702, "Intermedio", listOf("FAMILY", "HAPPY"), 6, 6, listOf(listOf("F","A","M","I","L","Y"),listOf("H","A","P","P","Y","A"),listOf("B","C","D","E","F","G"),listOf("H","I","J","K","L","M"),listOf("N","O","P","Q","R","S"),listOf("T","U","V","W","X","Y")), "Search for FAMILY and HAPPY!"),
        SopaLetrasConfig(703, "Avanzado", listOf("SCHOOL", "FRIEND", "BOOKS"), 6, 6, listOf(listOf("S","C","H","O","O","L"),listOf("F","R","I","E","N","D"),listOf("B","O","O","K","S","A"),listOf("B","C","D","E","F","G"),listOf("H","I","J","K","L","M"),listOf("N","O","P","Q","R","S")), "Find SCHOOL, FRIEND and BOOKS!")
    )

    fun generarPreguntasIngles(nivel: String): List<PreguntaQuiz> {
        return bancoPreguntasInglesPrimaria.filter { it.dificultad.equals(nivel, true) }.shuffled().take(10)
    }

    // --- ARTE FAMOSOS ---
    private val bancoPreguntasArtFamosos = listOf(
        PreguntaQuiz("AF1", "¿Quién pintó la 'Mona Lisa'?", listOf("Leonardo da Vinci", "Pablo Picasso", "Vincent van Gogh", "Salvador Dalí"), 0, "Arte", "Intermedio", "Primaria", "Leonardo da Vinci"),
        PreguntaQuiz("AF2", "¿Quién pintó 'La Noche Estrellada'?", listOf("Vincent van Gogh", "Claude Monet", "Frida Kahlo", "Diego Rivera"), 0, "Arte", "Intermedio", "Primaria", "Vincent van Gogh"),
        PreguntaQuiz("AF3", "Artista famoso por el Cubismo:", listOf("Pablo Picasso", "Michelangelo", "Raphael", "Donatello"), 0, "Arte", "Avanzado", "Primaria", "Pablo Picasso"),
        PreguntaQuiz("AF4", "¿Quién pintó la Capilla Sixtina?", listOf("Miguel Ángel", "Leonardo da Vinci", "Rembrandt", "Velázquez"), 0, "Arte", "Avanzado", "Primaria", "Miguel Ángel"),
        PreguntaQuiz("AF5", "Pintora mexicana famosa por sus autorretratos:", listOf("Frida Kahlo", "Tarsila do Amaral", "Beatriz Milhazes", "Leonora Carrington"), 0, "Arte", "Básico", "Primaria", "Frida Kahlo"),
        PreguntaQuiz("AF6", "¿Qué técnica usaba Van Gogh?", listOf("Postimpresionismo", "Cubismo", "Surrealismo", "Pop Art"), 0, "Arte", "Intermedio", "Primaria"),
        PreguntaQuiz("AF7", "¿Quién pintó 'El Grito'?", listOf("Edvard Munch", "Gustav Klimt", "Joan Miró", "Andy Warhol"), 0, "Arte", "Avanzado", "Primaria"),
        PreguntaQuiz("AF8", "¿Quién esculpió 'El David'?", listOf("Miguel Ángel", "Bernini", "Donatello", "Rodin"), 0, "Arte", "Intermedio", "Primaria"),
        PreguntaQuiz("AF9", "¿Quién pintó 'Las Meninas'?", listOf("Diego Velázquez", "Francisco de Goya", "El Greco", "Murillo"), 0, "Arte", "Avanzado", "Primaria"),
        PreguntaQuiz("AF10", "¿Quién pintó 'La persistencia de la memoria'?", listOf("Salvador Dalí", "Joan Miró", "René Magritte", "Max Ernst"), 0, "Arte", "Avanzado", "Primaria"),
        PreguntaQuiz("AF11", "¿Quién es conocido por el Pop Art y las latas de sopa Campbell?", listOf("Andy Warhol", "Roy Lichtenstein", "Keith Haring", "Jackson Pollock"), 0, "Arte", "Intermedio", "Primaria"),
        PreguntaQuiz("AF12", "¿Quién pintó 'El nacimiento de Venus'?", listOf("Sandro Botticelli", "Tiziano", "Rafael", "Caravaggio"), 0, "Arte", "Avanzado", "Primaria"),
        PreguntaQuiz("AF13", "Famoso por sus pinturas de nenúfares:", listOf("Claude Monet", "Pierre-Auguste Renoir", "Edgar Degas", "Paul Cézanne"), 0, "Arte", "Intermedio", "Primaria"),
        PreguntaQuiz("AF14", "¿Quién pintó 'Guernica'?", listOf("Pablo Picasso", "Juan Gris", "Georges Braque", "Fernand Léger"), 0, "Arte", "Avanzado", "Primaria"),
        PreguntaQuiz("AF15", "¿Quién pintó 'La joven de la perla'?", listOf("Johannes Vermeer", "Rembrandt", "Rubens", "Van Dyck"), 0, "Arte", "Intermedio", "Primaria"),
        PreguntaQuiz("AF16", "¿Quién pintó 'La libertad guiando al pueblo'?", listOf("Eugène Delacroix", "Goya", "David", "Ingres"), 0, "Arte", "Avanzado", "Primaria"),
        PreguntaQuiz("AF17", "¿Quién pintó 'Impresión, sol naciente'?", listOf("Claude Monet", "Renoir", "Manet", "Sisley"), 0, "Arte", "Intermedio", "Primaria"),
        PreguntaQuiz("AF18", "¿Quién pintó 'Gótico estadounidense'?", listOf("Grant Wood", "Hopper", "Pollock", "Warhol"), 0, "Arte", "Avanzado", "Primaria")
    )

    fun generarPreguntasArteFamosos(): List<PreguntaQuiz> = bancoPreguntasArtFamosos.shuffled()

    // --- RELIGIÓN SOPA ---
    private val bancoSopaReligion = listOf(
        SopaLetrasConfig(801, "Básico", listOf("DIOS", "FE", "AMOR"), 5, 5, listOf(listOf("D","I","O","S","A"),listOf("F","E","B","C","D"),listOf("A","M","O","R","I"),listOf("J","K","L","M","N"),listOf("O","P","Q","R","S")), "¡Busca a DIOS, FE y AMOR!"),
        SopaLetrasConfig(802, "Intermedio", listOf("JESUS", "MARIA", "CRUZ", "REZAR"), 6, 6, listOf(listOf("J","E","S","U","S","A"),listOf("M","A","R","I","A","B"),listOf("C","R","U","Z","C","D"),listOf("R","E","Z","A","R","J"),listOf("K","L","M","N","O","P"),listOf("Q","R","S","T","U","V")), "Encuentra a JESUS, MARIA, CRUZ y REZAR."),
        SopaLetrasConfig(803, "Avanzado", listOf("BIBLIA", "IGLESIA", "PAPA", "PECADOS"), 7, 7, listOf(listOf("B","I","B","L","I","A","A"),listOf("I","G","L","E","S","I","A"),listOf("P","A","P","A","B","C","D"),listOf("P","E","C","A","D","O","S"),listOf("L","M","N","O","P","Q","R"),listOf("S","T","U","V","W","X","Y"),listOf("Z","A","B","C","D","E","F")), "Busca BIBLIA, IGLESIA, PAPA y PECADOS.")
    )

    // --- MATEMÁTICAS ---

    private val bancoPreguntasMatTresAnios = listOf(
        // NIVEL 1: BÁSICO (Reconocimiento 1-3, formas básicas)
        PreguntaQuiz("1", "¿Cuántos pollitos ves? 🐥", listOf("1", "2", "3", "0"), 0, "Matemática", "Básico", "Tres Años"),
        PreguntaQuiz("2", "Toca el número 1", listOf("3", "1", "2", "0"), 1, "Matemática", "Básico", "Tres Años"),
        PreguntaQuiz("3", "¿Cuál es redondo como una pelota? ⚽", listOf("Círculo", "Cuadrado", "Triángulo", "Cruz"), 0, "Matemática", "Básico", "Tres Años"),
        PreguntaQuiz("4", "¿Cuántos zapatos hay? 👞👞", listOf("1", "3", "2", "4"), 2, "Matemática", "Básico", "Tres Años"),
        PreguntaQuiz("5", "Busca el número 2", listOf("1", "2", "4", "3"), 1, "Matemática", "Básico", "Tres Años"),
        PreguntaQuiz("6", "¿Qué forma tiene 3 puntitas? 🔺", listOf("Círculo", "Triángulo", "Cuadrado", "Óvalo"), 1, "Matemática", "Básico", "Tres Años"),
        PreguntaQuiz("7", "¿Cuántos caramelos hay? 🍬🍬🍬", listOf("2", "1", "4", "3"), 3, "Matemática", "Básico", "Tres Años"),
        PreguntaQuiz("8", "Identifica el número 3", listOf("3", "1", "2", "5"), 0, "Matemática", "Básico", "Tres Años"),
        PreguntaQuiz("9", "¿Qué forma es como una ventana? 🪟", listOf("Triángulo", "Círculo", "Cuadrado", "Punto"), 2, "Matemática", "Básico", "Tres Años"),
        PreguntaQuiz("10", "¿Cuántos ojos tienes tú? 👀", listOf("1", "2", "3", "4"), 1, "Matemática", "Básico", "Tres Años"),

        // NIVEL 2: INTERMEDIO (Conteo 1-5, nociones espaciales, suma visual simple)
        PreguntaQuiz("11", "¿Cuántas estrellas ves? ⭐⭐⭐⭐", listOf("3", "4", "5", "2"), 1, "Matemática", "Intermedio", "Tres Años"),
        PreguntaQuiz("12", "¿Quién es más GRANDE?", listOf("Elefante 🐘", "Hormiga 🐜", "Ratón 🐭", "Pollito 🐥"), 0, "Matemática", "Intermedio", "Tres Años"),
        PreguntaQuiz("13", "¿Cuántos dedos hay en una mano? 🖐️", listOf("4", "3", "5", "6"), 2, "Matemática", "Intermedio", "Tres Años"),
        PreguntaQuiz("14", "¿Dónde hay MUCHOS dulces? 🍬", listOf("Tarro lleno", "Tarro con uno", "Tarro vacío", "Ninguno"), 0, "Matemática", "Intermedio", "Tres Años"),
        PreguntaQuiz("15", "¿Cuál es el número 4?", listOf("3", "5", "4", "2"), 2, "Matemática", "Intermedio", "Tres Años"),
        PreguntaQuiz("16", "1 manzana 🍎 y 1 manzana 🍎 son...", listOf("1", "3", "2", "4"), 2, "Matemática", "Intermedio", "Tres Años"),
        PreguntaQuiz("17", "¿Quién es PEQUEÑO?", listOf("Jirafa 🦒", "Ratón 🐭", "Oso 🐻", "Elefante 🐘"), 1, "Matemática", "Intermedio", "Tres Años"),
        PreguntaQuiz("18", "¿Cuál es el número 5?", listOf("4", "6", "5", "1"), 2, "Matemática", "Intermedio", "Tres Años"),
        PreguntaQuiz("19", "¿Dónde hay POCOS globos? 🎈", listOf("Uno solo", "Diez", "Mil", "Todos"), 0, "Matemática", "Intermedio", "Tres Años"),
        PreguntaQuiz("20", "2 pelotas ⚽⚽ y 1 pelota ⚽ son...", listOf("2", "4", "3", "1"), 2, "Matemática", "Intermedio", "Tres Años"),

        // NIVEL 3: AVANZADO (Conteo hasta 6, secuencias, comparación)
        PreguntaQuiz("21", "¿Cuántos bichitos hay? 🐞🐞🐞🐞🐞🐞", listOf("5", "6", "4", "7"), 1, "Matemática", "Avanzado", "Tres Años"),
        PreguntaQuiz("22", "Cuenta: 1, 2... ¿Qué sigue?", listOf("4", "0", "3", "5"), 2, "Matemática", "Avanzado", "Tres Años"),
        PreguntaQuiz("23", "¿Qué grupo tiene MÁS pajaritos? 🐦", listOf("El de 3", "El de 1", "El de 2", "Iguales"), 0, "Matemática", "Avanzado", "Tres Años"),
        PreguntaQuiz("24", "¿Cuántas abejas hay? 🐝🐝🐝🐝🐝", listOf("4", "5", "6", "3"), 1, "Matemática", "Avanzado", "Tres Años"),
        PreguntaQuiz("25", "Cuenta: 2, 3... ¿Qué sigue?", listOf("1", "5", "4", "6"), 2, "Matemática", "Avanzado", "Tres Años"),
        PreguntaQuiz("26", "¿Qué grupo tiene MENOS dulces? 🍭", listOf("El de 1", "El de 4", "El de 5", "El de 6"), 0, "Matemática", "Avanzado", "Tres Años"),
        PreguntaQuiz("27", "¿Cuántas nubes hay? ☁️☁️☁️☁️", listOf("3", "5", "4", "6"), 2, "Matemática", "Avanzado", "Tres Años"),
        PreguntaQuiz("28", "Busca el número 6", listOf("5", "6", "4", "3"), 1, "Matemática", "Avanzado", "Tres Años"),
        PreguntaQuiz("29", "¿Qué número va ANTES del 2?", listOf("0", "3", "1", "4"), 2, "Matemática", "Avanzado", "Tres Años"),
        PreguntaQuiz("30", "¿Cuántos lápices hay? ✏️✏️✏️✏️✏️✏️", listOf("5", "6", "4", "3"), 1, "Matemática", "Avanzado", "Tres Años")
    )

    private val bancoEsferaMatTresAnios = listOf(
        // NIVEL 1: BÁSICO
        ConfiguracionEsfera(1, "Básico", 1, 3, 1, "¡Mira la esfera! Hay un sol brillante. ¿Cuántos soles ves?", "☀️", "¡Brillante como el sol! ¡Es el número 1!"),
        ConfiguracionEsfera(2, "Básico", 1, 3, 2, "¡La esfera tiene amigos! Cuenta los patitos de goma.", "🐥🐥", "¡Cuac, cuac! ¡Contaste los 2 patitos!"),
        ConfiguracionEsfera(3, "Básico", 1, 3, 3, "¡Qué rico! Hay manzanas rojas. ¿Cuántas hay?", "🍎🍎🍎", "¡Delicioso! Son 3 manzanas."),
        ConfiguracionEsfera(4, "Básico", 1, 3, 1, "¡Una mariposa de colores! ¿Cuántas ves?", "🦋", "¡Vuela alto! ¡Es solo 1!"),
        ConfiguracionEsfera(5, "Básico", 1, 3, 2, "¡Piiip piiip! Cuenta los carritos azules.", "🚙🚙", "¡Muy bien! ¡Son 2 carritos!"),
        ConfiguracionEsfera(6, "Básico", 1, 3, 3, "¡Estrellitas en la esfera! ¿Cuántas brillan?", "⭐⭐⭐", "¡Eres una estrella! Contaste 3."),
        ConfiguracionEsfera(7, "Básico", 1, 3, 2, "¡Miau! Unos gatitos buscan su leche. ¿Cuántos son?", "🐱🐱", "¡Excelente! Son 2 gatitos."),
        ConfiguracionEsfera(8, "Básico", 1, 3, 3, "¡Globos para la fiesta! Cuenta los globos.", "🎈🎈🎈", "¡Arriba! Son 3 globos."),
        ConfiguracionEsfera(9, "Básico", 1, 3, 1, "¡Un osito de peluche! ¿Cuántos ves?", "🧸", "¡Qué tierno! Es el número 1."),
        ConfiguracionEsfera(10, "Básico", 1, 3, 2, "¡Flores hermosas! ¿Cuántas hay en la esfera?", "🌸🌸", "¡Qué lindo huelen! Son 2."),

        // NIVEL 2: INTERMEDIO
        ConfiguracionEsfera(11, "Intermedio", 1, 5, 4, "¡Mira las abejitas! Cuenta cuántas están volando.", "🐝🐝🐝🐝", "¡Bzzzz! ¡Contaste las 4 abejas!"),
        ConfiguracionEsfera(12, "Intermedio", 1, 5, 5, "¡Los dedos de tu mano! ¿Cuántos ves en la esfera?", "🖐️", "¡Choca esos 5! ¡Muy bien!"),
        ConfiguracionEsfera(13, "Intermedio", 1, 5, 3, "Había 2 pajaritos... ¡y llegó 1 más! ¿Cuántos hay ahora?", "🐦🐦 + 🐦", "¡Sumaste muy bien! Ahora son 3."),
        ConfiguracionEsfera(14, "Intermedio", 1, 5, 5, "¡Caramelos mágicos! Cuéntalos todos.", "🍬🍬🍬🍬🍬", "¡Qué dulce! Son 5 caramelos."),
        ConfiguracionEsfera(15, "Intermedio", 1, 5, 4, "¡Tortuguitas lentas! ¿Cuántas caminan por la esfera?", "🐢🐢🐢🐢", "¡Paso a paso llegaste al 4!"),
        ConfiguracionEsfera(16, "Intermedio", 1, 5, 2, "Había 1 manzana... ¡y apareció otra! ¿Cuántas hay?", "🍎 + 🍎", "¡Eso es! 1 y 1 son 2."),
        ConfiguracionEsfera(17, "Intermedio", 1, 5, 5, "¡Pececitos nadadores! ¿Cuántos hay en la burbuja?", "🐟🐟🐟🐟🐟", "¡Glup, glup! ¡Son 5 pececitos!"),
        ConfiguracionEsfera(18, "Intermedio", 1, 5, 3, "¡Pelotas saltarinas! Cuenta cuántas botan.", "⚽⚽⚽", "¡Gol! Son 3 pelotas."),
        ConfiguracionEsfera(19, "Intermedio", 1, 5, 4, "¡Mira los perritos! ¿Cuántos están jugando?", "🐶🐶🐶🐶", "¡Guau! ¡Contaste 4 perritos!"),
        ConfiguracionEsfera(20, "Intermedio", 1, 5, 1, "¡Un solo dinosaurio! ¿Qué número es?", "🦖", "¡Rooar! ¡Es el número 1!"),

        // NIVEL 3: AVANZADO
        ConfiguracionEsfera(21, "Avanzado", 1, 6, 6, "¡Mariquitas en el jardín! Cuéntalas con cuidado.", "🐞🐞🐞🐞🐞🐞", "¡Impresionante! ¡Son 6 mariquitas!"),
        ConfiguracionEsfera(22, "Avanzado", 1, 6, 3, "Mira los números: 1, 2... ¿Qué número falta en la burbuja?", "1, 2, ❓", "¡Genio! Después del 2 sigue el 3."),
        ConfiguracionEsfera(23, "Avanzado", 1, 6, 6, "¡Lápices de colores! ¿Cuántos hay en la caja mágica?", "✏️✏️✏️✏️✏️✏️", "¡Qué dibujo tan lindo de 6 colores!"),
        ConfiguracionEsfera(24, "Avanzado", 1, 6, 5, "¡Estrellas de mar! Cuenta cuántas hay en la arena.", "🐚🐚🐚🐚🐚", "¡Excelente explorador! Son 5."),
        ConfiguracionEsfera(25, "Avanzado", 1, 6, 4, "Mira los números: 2, 3... ¿Cuál sigue?", "2, 3, ❓", "¡Exacto! El 4 es el que sigue."),
        ConfiguracionEsfera(26, "Avanzado", 1, 6, 6, "¡Muchos globos! Cuenta los 6 globos de la esfera.", "🎈🎈🎈🎈🎈🎈", "¡Cuidado no se vuelen! Son 6."),
        ConfiguracionEsfera(27, "Avanzado", 1, 6, 2, "Había un tren con números... ¡pero falta el que va antes del 3!", "❓, 3, 4", "¡Muy bien! El 2 va antes del 3."),
        ConfiguracionEsfera(28, "Avanzado", 1, 6, 6, "¡Pastelitos deliciosos! ¿Cuántos cocinó la esfera?", "🧁🧁🧁🧁🧁🧁", "¡Qué rico! Son 6 pastelitos."),
        ConfiguracionEsfera(29, "Avanzado", 1, 6, 5, "Cuenta las nubes blancas que flotan dentro.", "☁️☁️☁️☁️☁️", "¡En las nubes! ¡Contaste 5!"),
        ConfiguracionEsfera(30, "Avanzado", 1, 6, 6, "¡Hormiguitas trabajadoras! ¿Cuántas van en fila?", "🐜🐜🐜🐜🐜🐜", "¡Gran trabajo! Son 6 hormigas.")
    )

    fun getConfiguracionEsfera(nivel: String, grado: String = "3 Años"): ConfiguracionEsfera {
        val banco = when {
            grado.contains("5") -> bancoEsferaMatCincoAnios
            grado.contains("4") -> bancoEsferaMatCuatroAnios
            else -> bancoEsferaMatTresAnios
        }
        return banco
            .filter { it.nivel == nivel }
            .shuffled()
            .first()
    }

    private val bancoEsferaMatCuatroAnios = listOf(
        ConfiguracionEsfera(1, "Básico", 1, 15, 5, "¡Cuenta las flores! ¿Cuántas son?", "🌸🌸🌸🌸🌸", "¡Correcto! Son 5 flores."),
        ConfiguracionEsfera(2, "Intermedio", 1, 15, 12, "¡Mira los perritos! ¿Cuántos hay?", "🐶🐶🐶🐶🐶🐶🐶🐶🐶...[12]", "¡Muy bien! Son 12 perritos."),
        ConfiguracionEsfera(3, "Avanzado", 1, 15, 15, "¡Muchas estrellas! ¿Puedes contarlas todas?", "⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐", "¡Fantástico! Son 15 estrellas.")
    )

    private val bancoEsferaMatCincoAnios = listOf(
        ConfiguracionEsfera(1, "Básico", 1, 10, 10, "¡Cuenta los globos! ¿Cuántos son?", "🎈🎈🎈🎈🎈🎈🎈🎈🎈🎈", "¡Bravo! Son 10 globos."),
        ConfiguracionEsfera(2, "Intermedio", 1, 15, 15, "¡Cuántos pecesitos! ¿Cuántos hay?", "🐟🐟🐟🐟🐟🐟...[15]", "¡Genial! Son 15 pecesitos."),
        ConfiguracionEsfera(3, "Avanzado", 1, 20, 20, "¡El número más grande! ¿Cuál es?", "🔢...[20]", "¡Eres un experto! Es el 20.")
    )

    private val bancoOperacionMatTresAnios = listOf(
        // NIVEL 1: BÁSICO
        DesafioOperacion(1, "Básico", "¡Hola! Tienes 1 manzana 🍎 y te dan otra 🍎. ¿Cuántas hay?", "1 🍎", "+", "1 🍎", "2 🍎", listOf("1", "2", "3", "4"), "2", 2),
        DesafioOperacion(2, "Básico", "Mira, 2 estrellas ⭐⭐ y ponemos 1 más ⭐. ¿Cuántas son?", "2 ⭐", "+", "1 ⭐", "3 ⭐", listOf("2", "1", "3", "4"), "3", 2),
        DesafioOperacion(3, "Básico", "¡Piiip! 1 carrito 🚗 y llega otro 🚗. ¿Cuántos hay?", "1 🚗", "+", "1 🚗", "2 🚗", listOf("3", "1", "2", "0"), "2", 2),
        DesafioOperacion(4, "Básico", "Hay 2 patitos 🐥🐥 y se va 1 🐥. ¿Cuántos quedan?", "2 🐥", "-", "1 🐥", "1 🐥", listOf("1", "2", "3", "0"), "1", 2),
        DesafioOperacion(5, "Básico", "3 flores 🌸🌸🌸 y quitas 1 🌸. ¿Cuántas quedan?", "3 🌸", "-", "1 🌸", "2 🌸", listOf("1", "2", "3", "0"), "2", 2),
        DesafioOperacion(6, "Básico", "1 osito 🧸 más 2 ositos 🧸🧸 son...", "1 🧸", "+", "2 🧸", "3 🧸", listOf("2", "1", "3", "4"), "3", 2),
        DesafioOperacion(7, "Básico", "¡Mira! 2 pelotas ⚽⚽ menos 1 ⚽ son...", "2 ⚽", "-", "1 ⚽", "1 ⚽", listOf("2", "1", "3", "0"), "1", 2),
        DesafioOperacion(8, "Básico", "Si tienes 1 dulce 🍬 y te dan 2 🍬🍬...", "1 🍬", "+", "2 🍬", "3 🍬", listOf("1", "2", "3", "4"), "3", 2),
        DesafioOperacion(9, "Básico", "2 gatitos 🐱🐱 y 2 más 🐱🐱 son...", "2 🐱", "+", "2 🐱", "4 🐱", listOf("1", "2", "3", "4"), "4", 2),
        DesafioOperacion(10, "Básico", "4 globos 🎈🎈🎈🎈 y se revienta 1 🎈...", "4 🎈", "-", "1 🎈", "3 🎈", listOf("2", "3", "1", "4"), "3", 2),

        // NIVEL 2: INTERMEDIO
        DesafioOperacion(11, "Intermedio", "¡Oh no! Tenías 3 globos 🎈🎈🎈 y 1 se voló. Quedan...", "3 🎈", "-", "1 🎈", "2 🎈", listOf("1", "2", "3", "0"), "2", 2),
        DesafioOperacion(12, "Intermedio", "Tienes 2 galletas 🍪🍪 y mamá te da 2 más 🍪🍪...", "2 🍪", "+", "2 🍪", "4 🍪", listOf("1", "3", "2", "4"), "4", 2),
        DesafioOperacion(13, "Intermedio", "Había 4 pajaritos 🐦🐦🐦🐦 y se fue 1 🐦...", "4 🐦", "-", "1 🐦", "3 🐦", listOf("2", "1", "3", "4"), "3", 2),
        DesafioOperacion(14, "Intermedio", "3 carritos 🚗🚗🚗 y llega 1 más 🚗...", "3 🚗", "+", "1 🚗", "4 🚗", listOf("2", "1", "3", "4"), "4", 2),
        DesafioOperacion(15, "Intermedio", "5 manzanas 🍎🍎🍎🍎🍎 y te comes 1 🍎...", "5 🍎", "-", "1 🍎", "4 🍎", listOf("5", "2", "3", "4"), "4", 2),
        DesafioOperacion(16, "Intermedio", "1 mariposa 🦋 y llegan 3 más 🦋🦋🦋...", "1 🦋", "+", "3 🦋", "4 🦋", listOf("2", "1", "3", "4"), "4", 2),
        DesafioOperacion(17, "Intermedio", "4 abejitas 🐝🐝🐝🐝 y se van 2 🐝🐝...", "4 🐝", "-", "2 🐝", "2 🐝", listOf("1", "3", "2", "4"), "2", 2),
        DesafioOperacion(18, "Intermedio", "2 pececitos 🐟🐟 y 1 más 🐟...", "2 🐟", "+", "1 🐟", "3 🐟", listOf("2", "1", "3", "0"), "3", 2),
        DesafioOperacion(19, "Intermedio", "3 pelotas ⚽⚽⚽ y regalas 1 ⚽...", "3 ⚽", "-", "1 ⚽", "2 ⚽", listOf("1", "2", "3", "0"), "2", 2),
        DesafioOperacion(20, "Intermedio", "2 patitos 🐥🐥 y llegan 2 más 🐥🐥...", "2 🐥", "+", "2 🐥", "4 🐥", listOf("1", "3", "2", "4"), "4", 2),

        // NIVEL 3: AVANZADO
        DesafioOperacion(21, "Avanzado", "1, 2, 3... ¿Qué sigue?", "1, 2, 3", "->", "", "4", listOf("3", "5", "2", "4"), "4", 3),
        DesafioOperacion(22, "Avanzado", "2, 3, 4... ¿Cuál sigue?", "2, 3, 4", "->", "", "5", listOf("3", "4", "5", "6"), "5", 3),
        DesafioOperacion(23, "Avanzado", "1, 2... ¿Qué falta en medio? ... 4", "1, 2", "->", "", "4", listOf("1", "0", "5", "3"), "3", 3),
        DesafioOperacion(24, "Avanzado", "3 estrellas ⭐⭐⭐ y 2 más ⭐⭐ son...", "3 ⭐", "+", "2 ⭐", "5 ⭐", listOf("1", "3", "5", "4"), "5", 2),
        DesafioOperacion(25, "Avanzado", "1, __, 3. ¿Qué va al medio?", "1", "->", "", "3", listOf("4", "2", "5", "0"), "2", 3),
        DesafioOperacion(26, "Avanzado", "5 manzanas 🍎🍎🍎🍎🍎 y quitas 2 🍎🍎...", "5 🍎", "-", "2 🍎", "3 🍎", listOf("1", "2", "3", "4"), "3", 2),
        DesafioOperacion(27, "Avanzado", "4 carritos 🚗🚗🚗🚗 y 1 más 🚗...", "4 🚗", "+", "1 🚗", "5 🚗", listOf("2", "5", "3", "4"), "5", 2),
        DesafioOperacion(28, "Avanzado", "3, 4... ¿Qué sigue?", "3, 4", "->", "", "5", listOf("5", "6", "2", "1"), "5", 3),
        DesafioOperacion(29, "Avanzado", "4 lápices ✏️✏️✏️✏️ y 1 más ✏️...", "4 ✏️", "+", "1 ✏️", "5 ✏️", listOf("3", "2", "4", "5"), "5", 2),
        DesafioOperacion(30, "Avanzado", "1, 2, 3, 4... ¿Qué falta?", "1, 2, 3, 4", "->", "", "5", listOf("4", "6", "2", "5"), "5", 3)
    )

    fun generarDesafiosOperacion(nivel: String, grado: String = "3 Años"): List<DesafioOperacion> {
        val banco = when {
            grado.contains("5") -> bancoOperacionMatCincoAnios
            grado.contains("4") -> bancoOperacionMatCuatroAnios
            else -> bancoOperacionMatTresAnios
        }
        return banco
            .filter { it.nivel == nivel }
            .shuffled()
            .take(10)
    }

    private val bancoOperacionMatCuatroAnios = listOf(
        DesafioOperacion(1, "Básico", "Tienes 2 manzanas y te regalan 1. ¿Cuántas hay?", "2 🍎", "+", "1 🍎", "3 🍎", listOf("1", "3", "2", "4"), "3", 2),
        DesafioOperacion(2, "Intermedio", "Hay 5 globos y se vuela 1. ¿Cuántos quedan?", "5 🎈", "-", "1 🎈", "4 🎈", listOf("3", "4", "5", "2"), "4", 2),
        DesafioOperacion(3, "Avanzado", "Completa el tren: 1, 2, 3, __, 5", "1, 2, 3", "->", "", "5", listOf("4", "5", "2", "6"), "4", 1)
    )

    private val bancoOperacionMatCincoAnios = listOf(
        DesafioOperacion(1, "Básico", "Tienes 5 y sumas 5. ¿Cuánto es?", "5", "+", "5", "10", listOf("8", "9", "10", "11"), "10", 2),
        DesafioOperacion(2, "Intermedio", "Completa la serie de 2 en 2: 2, 4, __, 8", "2, 4", "->", "", "8", listOf("5", "6", "7", "10"), "6", 1),
        DesafioOperacion(3, "Avanzado", "Tienes 10 y quitas 3. ¿Cuántos quedan?", "10", "-", "3", "7", listOf("6", "7", "8", "5"), "7", 2)
    )

    private val bancoMemoriaMatTresAnios = listOf(
        // NIVEL 1: BÁSICO (5 Partidas)
        PartidaMemoria(1, "Básico", "¡Vamos a buscar las parejas de los números!", listOf(
            ParejaMemoria(1, "1", "1 🧸"), ParejaMemoria(2, "2", "2 ⚽"), ParejaMemoria(3, "3", "3 ⭐"), ParejaMemoria(4, "◯", "◯"), ParejaMemoria(5, "□", "□")
        )),
        PartidaMemoria(2, "Básico", "Encuentra el número y su dibujo.", listOf(
            ParejaMemoria(1, "1", "1 🍎"), ParejaMemoria(2, "2", "2 🐥"), ParejaMemoria(3, "3", "3 🍭"), ParejaMemoria(4, "△", "△"), ParejaMemoria(5, "◯", "◯")
        )),
        PartidaMemoria(3, "Básico", "¡Busca parejas iguales!", listOf(
            ParejaMemoria(1, "1", "1 🐱"), ParejaMemoria(2, "2", "2 🚗"), ParejaMemoria(3, "3", "3 🌸"), ParejaMemoria(4, "□", "□"), ParejaMemoria(5, "△", "△")
        )),
        PartidaMemoria(4, "Básico", "¿Dónde está el número 1?", listOf(
            ParejaMemoria(1, "1", "1 ☀️"), ParejaMemoria(2, "2", "2 🦋"), ParejaMemoria(3, "3", "3 🎈"), ParejaMemoria(4, "◯", "◯"), ParejaMemoria(5, "☆", "☆")
        )),
        PartidaMemoria(5, "Básico", "¡Cuenta y empareja!", listOf(
            ParejaMemoria(1, "1", "1 🐶"), ParejaMemoria(2, "2", "2 👟"), ParejaMemoria(3, "3", "3 🧁"), ParejaMemoria(4, "□", "□"), ParejaMemoria(5, "◯", "◯")
        )),

        // NIVEL 2: INTERMEDIO (5 Partidas)
        PartidaMemoria(6, "Intermedio", "¡Rango hasta el 4!", listOf(
            ParejaMemoria(1, "1", "1 🍎"), ParejaMemoria(2, "2", "2 🍌"), ParejaMemoria(3, "3", "3 🎈"), ParejaMemoria(4, "4", "4 🚗"), ParejaMemoria(5, "⚁", "2 🦋")
        )),
        PartidaMemoria(7, "Intermedio", "Busca el número y su grupo.", listOf(
            ParejaMemoria(1, "1", "1 🐶"), ParejaMemoria(2, "2", "2 🐱"), ParejaMemoria(3, "3", "3 🐰"), ParejaMemoria(4, "4", "4 🐹"), ParejaMemoria(5, "⚂", "3 🌸")
        )),
        PartidaMemoria(8, "Intermedio", "¡Atención a los colores!", listOf(
            ParejaMemoria(1, "1", "1 🔵"), ParejaMemoria(2, "2", "2 🟢"), ParejaMemoria(3, "3", "3 🟡"), ParejaMemoria(4, "4", "4 🔴"), ParejaMemoria(5, "⚃", "4 ⭐")
        )),
        PartidaMemoria(9, "Intermedio", "¿Cuántos hay en la tarjeta?", listOf(
            ParejaMemoria(1, "1", "1 🧸"), ParejaMemoria(2, "2", "2 ⚽"), ParejaMemoria(3, "3", "3 🍭"), ParejaMemoria(4, "4", "4 🧁"), ParejaMemoria(5, "⚀", "1 🐥")
        )),
        PartidaMemoria(10, "Intermedio", "¡Empareja con cuidado!", listOf(
            ParejaMemoria(1, "1", "1 ☀️"), ParejaMemoria(2, "2", "2 🌙"), ParejaMemoria(3, "3", "3 ☁️"), ParejaMemoria(4, "4", "4 🌈"), ParejaMemoria(5, "⚁", "2 🚗")
        )),

        // NIVEL 3: AVANZADO (5 Partidas)
        PartidaMemoria(11, "Avanzado", "¡El reto máximo! Hasta el 5.", listOf(
            ParejaMemoria(1, "2", "2 🌸"), ParejaMemoria(2, "3", "⚂"), ParejaMemoria(3, "4", "4 🍭"), ParejaMemoria(4, "5", "5 ⭐"), ParejaMemoria(5, "☝️☝️☝️", "3")
        )),
        PartidaMemoria(12, "Avanzado", "Cuenta los dedos y busca el número.", listOf(
            ParejaMemoria(1, "1", "☝️"), ParejaMemoria(2, "2", "✌️"), ParejaMemoria(3, "3", "🤟"), ParejaMemoria(4, "4", "🖖"), ParejaMemoria(5, "5", "🖐️")
        )),
        PartidaMemoria(13, "Avanzado", "¡Muchos objetos para contar!", listOf(
            ParejaMemoria(1, "5", "5 🍎"), ParejaMemoria(2, "4", "⚃"), ParejaMemoria(3, "3", "3 🚗"), ParejaMemoria(4, "2", "⚁"), ParejaMemoria(5, "☝️", "1")
        )),
        PartidaMemoria(14, "Avanzado", "Busca el número secreto.", listOf(
            ParejaMemoria(1, "4", "4 🦋"), ParejaMemoria(2, "5", "⚄"), ParejaMemoria(3, "3", "3 🐥"), ParejaMemoria(4, "2", "2 🐶"), ParejaMemoria(5, "🖐️", "5")
        )),
        PartidaMemoria(15, "Avanzado", "¡Eres un experto en memoria!", listOf(
            ParejaMemoria(1, "3", "3 🍭"), ParejaMemoria(2, "4", "⚃"), ParejaMemoria(3, "5", "5 🎈"), ParejaMemoria(4, "2", "✌️"), ParejaMemoria(5, "1", "⚀")
        ))
    )

    fun generarPartidaMemoria(curso: String, nivel: String): PartidaMemoria {
        val banco = when {
            curso.contains("Comunicación", true) || curso.contains("Comunicacion", true) -> bancoMemoriaComunicacion3Anios
            curso.contains("Ciencia", true) -> bancoMemoriaCiencia3Anios
            curso.contains("Arte", true) -> bancoMemoriaArte3Anios
            curso.contains("Inglés", true) || curso.contains("Ingles", true) -> bancoMemoriaInglesPrimaria
            curso.contains("Religión", true) || curso.contains("Religion", true) -> bancoMemoriaReligionPrimaria
            else -> bancoMemoriaMatTresAnios
        }
        return banco
            .filter { it.nivel.contains(nivel, ignoreCase = true) }
            .shuffled()
            .firstOrNull() ?: banco.first()
    }

    private val bancoMemoriaInglesPrimaria = listOf(
        PartidaMemoria(901, "Básico", "Match the word with the image!", listOf(
            ParejaMemoria(1, "DOG", "🐶"), ParejaMemoria(2, "CAT", "🐱"), ParejaMemoria(3, "SUN", "☀️"), ParejaMemoria(4, "APPLE", "🍎"), ParejaMemoria(5, "CAR", "🚗")
        )),
        PartidaMemoria(902, "Intermedio", "Find the pairs!", listOf(
            ParejaMemoria(1, "HAPPY", "😊"), ParejaMemoria(2, "SAD", "😢"), ParejaMemoria(3, "FAMILY", "👨‍👩‍👧‍👦"), ParejaMemoria(4, "HOUSE", "🏠"), ParejaMemoria(5, "SCHOOL", "🏫")
        )),
        PartidaMemoria(903, "Avanzado", "English vocabulary match!", listOf(
            ParejaMemoria(1, "KITCHEN", "🍳"), ParejaMemoria(2, "BEDROOM", "🛏️"), ParejaMemoria(3, "GARDEN", "🌳"), ParejaMemoria(4, "WINDOW", "🪟"), ParejaMemoria(5, "DOOR", "🚪")
        ))
    )

    private val bancoMemoriaReligionPrimaria = listOf(
        PartidaMemoria(1001, "Básico", "¡Encuentra las parejas sagradas!", listOf(
            ParejaMemoria(1, "JESÚS", "✝️"), ParejaMemoria(2, "MARÍA", "🙏"), ParejaMemoria(3, "BIBLIA", "📖"), ParejaMemoria(4, "ÁNGEL", "👼"), ParejaMemoria(5, "IGLESIA", "⛪")
        )),
        PartidaMemoria(1002, "Intermedio", "Personajes de la Biblia", listOf(
            ParejaMemoria(1, "NOÉ", "🚢"), ParejaMemoria(2, "MOISÉS", "📜"), ParejaMemoria(3, "DAVID", "👑"), ParejaMemoria(4, "JOSÉ", "🛠️"), ParejaMemoria(5, "PALOMA", "🕊️")
        ))
    )

    private val bancoMemoriaComunicacion3Anios = listOf(
        PartidaMemoria(201, "Básico", "¡Vamos a jugar! Busca la vocal y el dibujo que empieza igual. ¡A de Avión!", listOf(
            ParejaMemoria(1, "A", "✈️"), ParejaMemoria(2, "E", "⭐"), ParejaMemoria(3, "I", "🏰"), ParejaMemoria(4, "O", "🐻"), ParejaMemoria(5, "U", "🍇")
        )),
        PartidaMemoria(202, "Intermedio", "¡Asocia las vocales!", listOf(
            ParejaMemoria(1, "A", "🍎"), ParejaMemoria(2, "E", "🐘"), ParejaMemoria(3, "I", "🦎"), ParejaMemoria(4, "O", "👁️"), ParejaMemoria(5, "U", "🦄")
        )),
        PartidaMemoria(203, "Avanzado", "¡Reto de sonidos!", listOf(
            ParejaMemoria(1, "MIAU", "🐱"), ParejaMemoria(2, "GUAU", "🐶"), ParejaMemoria(3, "MUU", "🐮"), ParejaMemoria(4, "BEEE", "🐑"), ParejaMemoria(5, "OING", "🐷")
        ))
    )

    private val bancoMemoriaCiencia3Anios = listOf(
        PartidaMemoria(401, "Básico", "¡Asocia los elementos!", listOf(
            ParejaMemoria(1, "☀️", "🌻"), ParejaMemoria(2, "💧", "🐟"), ParejaMemoria(3, "☁️", "🐦"), ParejaMemoria(4, "🌙", "🦉"), ParejaMemoria(5, "🌳", "🍎")
        )),
        PartidaMemoria(402, "Intermedio", "¡Los animales tienen hambre! Busca a cada animalito con su comida favorita.", listOf(
            ParejaMemoria(1, "🐵", "🍌"), ParejaMemoria(2, "🐰", "🥕"), ParejaMemoria(3, "🐭", "🧀"), ParejaMemoria(4, "🐶", "🦴"), ParejaMemoria(5, "🐝", "🌸")
        )),
        PartidaMemoria(403, "Avanzado", "Hábitats naturales", listOf(
            ParejaMemoria(1, "🦁", "🦒"), ParejaMemoria(2, "🐋", "🐙"), ParejaMemoria(3, "🐪", "🌵"), ParejaMemoria(4, "🐧", "❄️"), ParejaMemoria(5, "🐒", "🌴")
        ))
    )

    private val bancoMemoriaArte3Anios = listOf(
        PartidaMemoria(601, "Básico", "¡Colores por todos lados! Busca el color y el objeto que son igualitos.", listOf(
            ParejaMemoria(1, "🟡", "🍌"), ParejaMemoria(2, "🔴", "🍎"), ParejaMemoria(3, "🔵", "💧"), ParejaMemoria(4, "🟢", "🍃"), ParejaMemoria(5, "🟠", "🍊")
        )),
        PartidaMemoria(602, "Intermedio", "Formas y colores", listOf(
            ParejaMemoria(1, "🔴 ◯", "🔴 ◯"), ParejaMemoria(2, "🔵 □", "🔵 □"), ParejaMemoria(3, "🟡 △", "🟡 △"), ParejaMemoria(4, "🟢 ◇", "🟢 ◇"), ParejaMemoria(5, "🟣 ☆", "🟣 ☆")
        )),
        PartidaMemoria(603, "Avanzado", "Instrumentos musicales", listOf(
            ParejaMemoria(1, "🎸", "🎸"), ParejaMemoria(2, "🎹", "🎹"), ParejaMemoria(3, "🥁", "🥁"), ParejaMemoria(4, "🎺", "🎺"), ParejaMemoria(5, "🎻", "🎻")
        ))
    )

    private val bancoSopaMatTresAnios = listOf(
        // NIVEL 1: BÁSICO (5 Juegos)
        SopaLetrasConfig(1, "Básico", listOf("UNO", "DOS", "TRES", "SOL"), 4, 4, listOf(listOf("U", "N", "O", "S"), listOf("D", "O", "S", "O"), listOf("T", "R", "E", "S"), listOf("P", "A", "M", "L")), "¡Busquemos! Encuentra UNO, DOS, TRES y SOL."),
        SopaLetrasConfig(2, "Básico", listOf("CUATRO", "CINCO", "SEIS", "LUNA"), 5, 5, listOf(listOf("C", "U", "A", "T", "R", "O"), listOf("C", "I", "N", "C", "O"), listOf("S", "E", "I", "S", "X"), listOf("L", "U", "N", "A", "Y"), listOf("A", "B", "C", "D", "E")), "¡Busca los números y la LUNA!"),
        SopaLetrasConfig(6, "Intermedio", listOf("SUMA", "RESTA", "MAS", "PAR"), 4, 4, listOf(listOf("S", "U", "M", "A"), listOf("R", "E", "S", "T"), listOf("A", "M", "A", "S"), listOf("P", "A", "R", "X")), "¡Doble reto! Busca SUMA, RESTA, MAS y PAR."),
        SopaLetrasConfig(11, "Avanzado", listOf("TRES", "UNO", "MAS", "SI"), 4, 4, listOf(listOf("T", "R", "E", "S"), listOf("U", "P", "Q", "M"), listOf("N", "X", "Y", "A"), listOf("O", "S", "I", "S")), "¡Reto máximo! Encuentra TRES, UNO, MÁS y SI.")
    )


    fun generarSopaLetras(curso: String, nivel: String): SopaLetrasConfig {
        val banco = when {
            curso.contains("Comunicación", true) || curso.contains("Comunicacion", true) -> bancoSopaComunicacion3Anios
            curso.contains("Ciencia", true) -> bancoSopaCiencia3Anios
            curso.contains("Arte", true) -> bancoSopaArte3Anios
            curso.contains("Religión", true) || curso.contains("Religion", true) -> bancoSopaReligion
            curso.contains("Inglés", true) || curso.contains("Ingles", true) -> bancoSopaInglesPrimaria
            else -> bancoSopaMatTresAnios
        }

        val configuracion = banco
            .filter { it.nivel.equals(nivel, ignoreCase = true) }
            .shuffled()
            .firstOrNull()

        return configuracion ?: banco.first()
    }

    private val bancoSopaComunicacion3Anios = listOf(
        SopaLetrasConfig(101, "Básico", listOf("UNO"), 3, 3, listOf(listOf("U","N","O"),listOf("A","X","B"),listOf("E","Y","I")), "¡Hola pequeño! Busca los palitos que forman la palabra UNO. Pasa tu dedito por las letras de colores."),
        SopaLetrasConfig(102, "Intermedio", listOf("MIAU", "AOA"), 4, 4, listOf(listOf("M","I","A","U"),listOf("X","Y","Z","A"),listOf("A","O","A","B"),listOf("C","D","E","F")), "¡Escucha! El gatito dice MIAU. ¿Puedes encontrar cómo grita el gatito en las letras?"),
        SopaLetrasConfig(103, "Avanzado", listOf("SOL", "AMA", "EAE"), 4, 4, listOf(listOf("S","O","L","X"),listOf("A","M","A","Y"),listOf("E","A","E","Z"),listOf("B","C","D","E")), "¡El sol brilla! Busca la palabra SOL y también busca donde dice AMA, como mamá nos ama.")
    )

    private val bancoSopaCiencia3Anios = listOf(
        SopaLetrasConfig(301, "Básico", listOf("SOL"), 3, 3, listOf(listOf("S","O","L"),listOf("P","E","X"),listOf("M","A","R")), "¡Mira al cielo! Busca la palabra SOL para iluminar el día."),
        SopaLetrasConfig(302, "Intermedio", listOf("MAR", "PEZ"), 4, 3, listOf(listOf("M","A","R"),listOf("P","E","Z"),listOf("X","Y","Z"),listOf("A","B","C")), "¡Al agua pato! Busca donde dice MAR y encuentra al PEZ nadador."),
        SopaLetrasConfig(303, "Avanzado", listOf("OSO", "BIO", "LUZ"), 4, 4, listOf(listOf("O","S","O","X"),listOf("B","I","O","Y"),listOf("L","U","Z","Z"),listOf("A","B","C","D")), "¡Qué valiente! Busca al OSO, busca la LUZ y la palabra BIO de la vida.")
    )

    private val bancoSopaArte3Anios = listOf(
        SopaLetrasConfig(501, "Básico", listOf("LUZ"), 3, 3, listOf(listOf("L","U","Z"),listOf("A","B","C"),listOf("D","E","F")), "¡Brilla, brilla! Busca la palabra LUZ en tu pantalla mágica."),
        SopaLetrasConfig(502, "Intermedio", listOf("ROJO", "PIN"), 4, 4, listOf(listOf("R","O","J","O"),listOf("X","P","I","N"),listOf("Y","Z","A","B"),listOf("C","D","E","F")), "Busca el color ROJO y el PIN-cel."),
        SopaLetrasConfig(503, "Avanzado", listOf("AZUL", "GOL", "LUZ"), 4, 4, listOf(listOf("A","Z","U","L"),listOf("G","O","L","X"),listOf("L","U","Z","Y"),listOf("A","B","C","D")), "Busca AZUL, GOL y LUZ.")
    )

    // --- MATEMÁTICAS 4 AÑOS ---
    private val bancoPreguntasMatCuatroAnios = listOf(
        PreguntaQuiz("M4-1", "¿Cuántos deditos hay? 🖐️✌️", listOf("5", "6", "7", "8"), 2, "Matemática", "Básico", "Cuatro Años"),
        PreguntaQuiz("M4-2", "Toca el número 8", listOf("6", "8", "9", "5"), 1, "Matemática", "Básico", "Cuatro Años"),
        PreguntaQuiz("M4-3", "¿Cuál es el número 10?", listOf("1", "10", "0", "11"), 1, "Matemática", "Intermedio", "Cuatro Años"),
        PreguntaQuiz("M4-4", "Si tienes 4 dulces 🍬 y te dan 1, ¿cuántos hay?", listOf("3", "4", "5", "6"), 2, "Matemática", "Intermedio", "Cuatro Años"),
        PreguntaQuiz("M4-5", "¿Qué número sigue? 1, 2, 3, 4, 5, ...", listOf("4", "6", "7", "5"), 1, "Matemática", "Avanzado", "Cuatro Años"),
        PreguntaQuiz("M4-6", "Cuenta las estrellas: ⭐⭐⭐⭐⭐⭐⭐", listOf("6", "7", "8", "9"), 1, "Matemática", "Avanzado", "Cuatro Años")
    )

    // --- MATEMÁTICAS 5 AÑOS ---
    private val bancoPreguntasMatCincoAnios = listOf(
        PreguntaQuiz("M5-1", "¿Cuánto es 5 + 2? 🍎🍎🍎🍎🍎 + 🍎🍎", listOf("6", "7", "8", "9"), 1, "Matemática", "Básico", "Cinco Años"),
        PreguntaQuiz("M5-2", "Toca el número 15", listOf("12", "15", "51", "20"), 1, "Matemática", "Básico", "Cinco Años"),
        PreguntaQuiz("M5-3", "Completa la serie: 2, 4, 6, ...", listOf("7", "8", "9", "10"), 1, "Matemática", "Intermedio", "Cinco Años"),
        PreguntaQuiz("M5-4", "Si tienes 10 y quitas 2, ¿cuántos quedan?", listOf("8", "9", "7", "11"), 0, "Matemática", "Intermedio", "Cinco Años"),
        PreguntaQuiz("M5-5", "¿Cuál es mayor: 18 o 12?", listOf("12", "18", "Iguales"), 1, "Matemática", "Avanzado", "Cinco Años"),
        PreguntaQuiz("M5-6", "¿Cuántos son 20 cubos? 🧊...", listOf("15", "20", "10", "21"), 1, "Matemática", "Avanzado", "Cinco Años")
    )

    fun generarPreguntasMatematicas(grado: String, nivel: String): List<PreguntaQuiz> {
        val preguntas = mutableListOf<PreguntaQuiz>()
        val esAvanzado = nivel == "Avanzado"
        val esIntermedio = nivel == "Intermedio" || esAvanzado
        val cantidad = if (grado.contains("Inicial") || grado.contains("Años") || grado.contains("Aos")) 6 else 10

        when {
            grado.contains("Tres Años", true) || grado.contains("3 Años", true) -> {
                return bancoPreguntasMatTresAnios
                    .filter { it.dificultad == nivel }
                    .shuffled()
                    .take(cantidad)
            }
            grado.contains("Cuatro Años", true) || grado.contains("4 Años", true) -> {
                return bancoPreguntasMatCuatroAnios
                    .filter { it.dificultad == nivel }
                    .shuffled()
                    .take(cantidad)
            }
            grado.contains("Cinco Años", true) || grado.contains("5 Años", true) -> {
                return bancoPreguntasMatCincoAnios
                    .filter { it.dificultad == nivel }
                    .shuffled()
                    .take(cantidad)
            }
            grado.contains("1") || grado.contains("2") || grado.contains("3") -> {
                val max = if (grado.contains("3")) 100 else 50
                repeat(cantidad) {
                    val n1 = (10..max).random()
                    val n2 = (1..max).random()
                    val op = if (esIntermedio && (0..2).random() == 2 && grado.contains("3")) "x" else if ((0..1).random() == 0) "+" else "-"
                    val res = when(op) {
                        "+" -> n1 + n2
                        "-" -> if (n1 > n2) n1 - n2 else n1 + n2
                        "x" -> (2..9).random() * (2..5).random()
                        else -> n1 + n2
                    }
                    val texto = when (op) {
                        "x" -> {
                            val v1 = (2..9).random()
                            val v2 = (2..5).random()
                            "$v1 x $v2 = ?"
                        }
                        "-" -> if (n1 <= n2) "$n1 + $n2 = ?" else "$n1 - $n2 = ?"
                        else -> "$n1 $op $n2 = ?"
                    }
                    preguntas.add(crearPreguntaMath(texto, res))
                }
            }
            else -> { // 4to, 5to, 6to
                repeat(cantidad) {
                    val ops = mutableListOf("+", "-", "x", "/").apply {
                        if (esIntermedio) add("^")
                        if (esAvanzado) add("√")
                    }
                    val op = ops.random()
                    var res = 0
                    var texto = ""
                    when(op) {
                        "+" -> { val n1 = (100..999).random(); val n2 = (100..999).random(); res = n1 + n2; texto = "$n1 + $n2 = ?" }
                        "-" -> { val n1 = (500..999).random(); val n2 = (100..499).random(); res = n1 - n2; texto = "$n1 - $n2 = ?" }
                        "x" -> { val n1 = (10..50).random(); val n2 = (2..12).random(); res = n1 * n2; texto = "$n1 x $n2 = ?" }
                        "/" -> { val n2 = (2..12).random(); val resDiv = (2..20).random(); res = resDiv; texto = "${n2 * resDiv} ÷ $n2 = ?" }
                        "^" -> { val n1 = (2..10).random(); val n2 = (2..3).random(); res = n1.toDouble().pow(n2).toInt(); texto = "$n1 ^ $n2 = ?" }
                        "√" -> { val resRoot = (2..15).random(); res = resRoot; texto = "√${resRoot * resRoot} = ?" }
                    }
                    preguntas.add(crearPreguntaMath(texto, res))
                }
            }
        }
        return preguntas
    }

    private fun crearPreguntaMath(texto: String, respuesta: Int): PreguntaQuiz {
        val opciones = mutableSetOf(respuesta)
        while (opciones.size < 4) {
            val fake = (respuesta - 10..respuesta + 10).random()
            if (fake >= 0) opciones.add(fake)
        }
        val listaOpciones = opciones.toList().shuffled()
        return PreguntaQuiz(
            pregunta = texto,
            opciones = listaOpciones.map { it.toString() },
            respuestaCorrecta = listaOpciones.indexOf(respuesta)
        )
    }

    fun getWordsMatematica(nivel: String): List<Pair<String, Color>> {
        val base = listOf(
            "SUMA" to Color(0xFFE91E63),
            "RESTA" to Color(0xFF2196F3),
            "MULTIPLICA" to Color(0xFF4CAF50),
            "DIVISION" to Color(0xFFFF9800),
            "NUMERO" to Color(0xFF9C27B0),
            "FRACCION" to Color(0xFF00BCD4),
            "ANGULO" to Color(0xFFFF5722),
            "CALCULO" to Color(0xFF3F51B5),
            "RADICACION" to Color(0xFF8BC34A),
            "POTENCIA" to Color(0xFF673AB7)
        )
        return when(nivel) {
            "Avanzado" -> base + listOf(
                "ECUACION" to Color(0xFF795548),
                "GEOMETRIA" to Color(0xFF009688),
                "ALGEBRA" to Color(0xFF607D8B),
                "LOGICA" to Color(0xFFFFC107),
                "TRIGONO" to Color(0xFFE91E63),
                "VARIABLE" to Color(0xFF2196F3),
                "INTEGRAL" to Color(0xFF4CAF50)
            )
            "Intermedio" -> base + listOf(
                "DECIMAL" to Color(0xFFE91E63),
                "POLIGONO" to Color(0xFF2196F3),
                "RAIZ" to Color(0xFF4CAF50),
                "PORCENTAJE" to Color(0xFFFF9800)
            )
            else -> base
        }.shuffled()
    }

    fun getWordsIngles(nivel: String): List<Pair<String, Color>> {
        val base = listOf(
            "SCHOOL" to Color(0xFFE91E63),
            "FAMILY" to Color(0xFF2196F3),
            "FRIEND" to Color(0xFF4CAF50),
            "COLOUR" to Color(0xFFFF9800),
            "ANIMAL" to Color(0xFF9C27B0),
            "FRUIT" to Color(0xFF00BCD4),
            "NUMBER" to Color(0xFFFF5722),
            "MORNING" to Color(0xFF3F51B5),
            "HAPPY" to Color(0xFF8BC34A),
            "DANCE" to Color(0xFF673AB7)
        )
        return when(nivel) {
            "Avanzado" -> base + listOf(
                "JOURNEY" to Color(0xFF795548),
                "HISTORY" to Color(0xFF009688),
                "SCIENCE" to Color(0xFF607D8B),
                "FUTURE" to Color(0xFFFFC107),
                "WONDERFUL" to Color(0xFFE91E63),
                "KNOWLEDGE" to Color(0xFF2196F3),
                "CHALLENGE" to Color(0xFF4CAF50)
            )
            "Intermedio" -> base + listOf(
                "WEATHER" to Color(0xFFE91E63),
                "STREET" to Color(0xFF2196F3),
                "WINDOW" to Color(0xFF4CAF50),
                "KITCHEN" to Color(0xFFFF9800)
            )
            else -> base
        }.shuffled()
    }

    fun getWordsComunicacion(nivel: String): List<Pair<String, Color>> {
        val base = listOf(
            "VERBO" to Color(0xFFE91E63),
            "LENGUAJE" to Color(0xFF2196F3),
            "ADJETIVO" to Color(0xFF4CAF50),
            "CUENTOS" to Color(0xFFFF9800),
            "NARRACION" to Color(0xFF9C27B0),
            "POESIA" to Color(0xFF00BCD4),
            "LECTURA" to Color(0xFFFF5722),
            "ESCRIBIR" to Color(0xFF3F51B5),
            "PALABRA" to Color(0xFF8BC34A),
            "DIALOGO" to Color(0xFF673AB7)
        )
        return when(nivel) {
            "Avanzado" -> base + listOf(
                "METAFORA" to Color(0xFF795548),
                "HIPERBOLE" to Color(0xFF009688),
                "RETRATO" to Color(0xFF607D8B),
                "CRONICA" to Color(0xFFFFC107),
                "SINESTESIA" to Color(0xFFE91E63),
                "PARADOJA" to Color(0xFF2196F3),
                "ANALOGIA" to Color(0xFF4CAF50)
            )
            "Intermedio" -> base + listOf(
                "SUSTANTIVO" to Color(0xFFE91E63),
                "ADVERBIO" to Color(0xFF2196F3),
                "PRONOMBRE" to Color(0xFF4CAF50),
                "PREPOSICION" to Color(0xFFFF9800)
            )
            else -> base
        }.shuffled()
    }

    // --- COMUNICACIÓN 3 AÑOS - NUEVOS JUEGOS ---

    private val bancoRimas3Anios = listOf(
        Challenge3Anios("1", "¡Busca qué palabra suena igual que GATO!", "🐱", listOf("🦆", "🍎", "🚗"), 0, "GATO rima con PATO"),
        Challenge3Anios("2", "¡Busca qué palabra suena igual que LUNA!", "🌙", listOf("🏠", "🍼", "🎒"), 1, "LUNA rima con CUNA"),
        Challenge3Anios("3", "¡Busca qué palabra suena igual que RATÓN!", "🐭", listOf("🔔", "🔘", "🍦"), 1, "RATÓN rima con BOTÓN")
    )

    private val bancoVeoVeo3Anios = listOf(
        Challenge3Anios("1", "¡Veo veo... una cosita de color AZUL!", "🔍", listOf("🎈", "🍌", "🍎"), 0, "¡Muy bien! El globo es AZUL."),
        Challenge3Anios("2", "¡Veo veo... una cosita de color AMARILLO!", "🔍", listOf("🌿", "🍓", "🐥"), 2, "¡Excelente! El pollito es AMARILLO."),
        Challenge3Anios("3", "¡Veo veo... una cosita de color ROJO!", "🔍", listOf("🍅", "🍇", "🍐"), 0, "¡Bravo! El tomate es ROJO.")
    )

    private val bancoSonidos3Anios = listOf(
        Challenge3Anios("1", "¿Quién hace el sonido RUM-RUM?", "🔊", listOf("🚗", "🐶", "🔔"), 0, "¡Piiip! El carro hace RUM-RUM."),
        Challenge3Anios("2", "¿Quién hace el sonido MUUU?", "🔊", listOf("🐱", "🐮", "🐥"), 1, "¡La vaca hace MUUU!"),
        Challenge3Anios("3", "¿Quién suena como CLAP-CLAP?", "🔊", listOf("👏", "🥁", "🎺"), 0, "¡Tus manos hacen CLAP-CLAP!")
    )

    private val bancoMochila3Anios = listOf(
        Challenge3Anios("1", "¡Vamos al colegio! Pon un útil escolar en la mochila.", "🎒", listOf("✏️", "🧸", "🍴"), 0, "¡Genial! El lápiz va a la mochila."),
        Challenge3Anios("2", "¡A guardar! Pon algo para pintar en la mochila.", "🎒", listOf("🍎", "👟", "🎨"), 2, "¡Perfecto! Tus témperas a la mochila."),
        Challenge3Anios("3", "¡Busca un libro para leer!", "🎒", listOf("📱", "📖", "🔑"), 1, "¡Eso es! El libro va en la mochila.")
    )

    // --- COMUNICACIÓN 4 Y 5 AÑOS ---
    private val bancoRimas4Anios = listOf(
        Challenge3Anios("1", "¡Rima! ¿Qué suena como MANO? 🖐️", "🖐️", listOf("🍎", "🍌", "🎹"), 2, "MANO rima con PIANO"),
        Challenge3Anios("2", "¡Rima! ¿Qué suena como BOTA? 👢", "👢", listOf("⚽", "🎈", "🚗"), 0, "BOTA rima con PELOTA"),
        Challenge3Anios("3", "¡Rima! ¿Qué suena como QUESO? 🧀", "🧀", listOf("🦴", "💋", "🏠"), 1, "QUESO rima con BESO")
    )

    private val bancoRimas5Anios = listOf(
        Challenge3Anios("1", "¿Qué rima con VENTANA? 🪟", "🪟", listOf("🍎", "👟", "🔔"), 0, "VENTANA rima con MANZANA"),
        Challenge3Anios("2", "¿Qué rima con MARTILLO? 🔨", "🔨", listOf("🍌", "💍", "🐭"), 1, "MARTILLO rima con ANILLO"),
        Challenge3Anios("3", "¿Qué rima con ESTRELLA? ⭐", "⭐", listOf("🧴", "🎨", "🚗"), 0, "ESTRELLA rima con BOTELLA")
    )

    fun generarReto3Anios(tipo: String, grado: String = "3 Años"): List<Challenge3Anios> {
        val banco = when(tipo) {
            "Rimas" -> {
                when {
                    grado.contains("4") -> bancoRimas4Anios
                    grado.contains("5") -> bancoRimas5Anios
                    else -> bancoRimas3Anios
                }
            }
            "VeoVeo" -> bancoVeoVeo3Anios
            "Sonidos" -> bancoSonidos3Anios
            else -> bancoMochila3Anios
        }
        return banco.shuffled()
    }

    fun generarPreguntasComunicacion(grado: String, nivel: String): List<PreguntaQuiz> {
        val cantidadInicial = 6
        if (grado.contains("Tres Años", true) || grado.contains("3 Años", true)) {
            val banco = listOf(
                PreguntaQuiz("Q-COM-01", "¿Cómo hace el perrito cuando está feliz? 🐶", listOf("¡Guau, guau!", "¡Miau, miau!", "¡Muuu!", "¡Beee!"), 0, "Comunicación", "Básico", "Tres Años"),
                PreguntaQuiz("Q-COM-02", "¿Qué vocal empieza con Avión? ✈️", listOf("A", "E", "I", "O"), 0, "Comunicación", "Intermedio", "Tres Años"),
                PreguntaQuiz("Q-COM-03", "¿Cuál es el sonido del gato? 🐱", listOf("Miau", "Guau", "Oing", "Muu"), 0, "Comunicación", "Avanzado", "Tres Años")
            )
            return banco.filter { it.dificultad.equals(nivel, true) }.shuffled().take(cantidadInicial)
        }

        if (grado.contains("4")) {
            val banco = listOf(
                PreguntaQuiz("Q-COM4-01", "¿Con qué sílaba empieza MAMÁ?", listOf("MA", "PA", "SA", "LA"), 0, "Comunicación", "Básico", "Cuatro Años"),
                PreguntaQuiz("Q-COM4-02", "Busca el dibujo que empieza con 'PA'", listOf("img_pato", "img_sol", "img_luna"), 0, "Comunicación", "Intermedio", "Cuatro Años"),
                PreguntaQuiz("Q-COM4-03", "¿Qué palabra rima con GATO?", listOf("Pato", "Oso", "Perro"), 0, "Comunicación", "Avanzado", "Cuatro Años")
            )
            return banco.filter { it.dificultad.equals(nivel, true) }.shuffled().take(cantidadInicial)
        }

        if (grado.contains("5")) {
            val banco = listOf(
                PreguntaQuiz("Q-COM5-01", "Toca la palabra LUNA", listOf("LUNA", "SOL", "MESA"), 0, "Comunicación", "Básico", "Cinco Años"),
                PreguntaQuiz("Q-COM5-02", "¿Cómo se escribe SAPO?", listOf("SA-PO", "MA-MA", "PA-PA"), 0, "Comunicación", "Intermedio", "Cinco Años"),
                PreguntaQuiz("Q-COM5-03", "Completa: MAMA __ AMA", listOf("ME", "TE", "LE"), 0, "Comunicación", "Avanzado", "Cinco Años")
            )
            return banco.filter { it.dificultad.equals(nivel, true) }.shuffled().take(cantidadInicial)
        }
        val banco = mutableListOf<Pair<String, List<String>>>()

        when {
            grado.contains("Inicial") || grado.contains("Aos") || grado.contains("Años") -> {
                banco.add("¿Cuál es la vocal de 'Avión'?" to listOf("A", "E", "I", "O"))
                banco.add("¿Con qué letra empieza 'Mamá'?" to listOf("M", "P", "S", "L"))
                banco.add("¿Qué rima con 'Gato'?" to listOf("Pato", "Perro", "Casa", "Sol"))
                banco.add("Identifica la vocal 'O'" to listOf("O", "U", "A", "E"))
                banco.add("¿Cuántas sílabas tiene 'Sol'?" to listOf("1", "2", "3", "4"))
                banco.add("¿Qué vocal sigue a la 'I'?" to listOf("O", "U", "A", "E"))
                banco.add("¿Cuál empieza con 'E'?" to listOf("Elefante", "Oso", "Uva", "Ala"))
            }
            else -> {
                // Comprensión Lectora basada en textos
                banco.add("En el cuento 'El patito feo', ¿cómo se sentía al principio?" to listOf("Triste", "Feliz", "Enojado", "Cansado"))
                banco.add("¿Qué encontró Caperucita en el bosque?" to listOf("Al lobo", "A un oso", "A un duende", "A un tesoro"))
                banco.add("¿Quién ayudó a los tres cerditos?" to listOf("El hermano mayor", "El lobo", "Su mamá", "Un cazador"))
                banco.add("En 'Pinocho', ¿qué le pasaba cuando mentía?" to listOf("Le crecía la nariz", "Se volvía azul", "Se dormía", "Desaparecía"))

                // Lenguaje y Gramática
                banco.add("¿Cuál es el sinónimo de 'Feliz'?" to listOf("Alegre", "Triste", "Enojado", "Rápido"))
                banco.add("¿Qué tipo de palabra es 'Correr'?" to listOf("Verbo", "Sustantivo", "Adjetivo", "Adverbio"))
                banco.add("Es un elemento de la comunicación:" to listOf("Receptor", "Papel", "Luz", "Grito"))
                banco.add("¿Cuál es el antónimo de 'Oscuro'?" to listOf("Claro", "Negro", "Sombrío", "Opaco"))
                banco.add("El sujeto en 'El perro corre' es:" to listOf("El perro", "corre", "El", "perro corre"))

                // Literatura Peruana
                banco.add("¿Quién escribió 'Tradiciones Peruanas'?" to listOf("Ricardo Palma", "César Vallejo", "Mario Vargas Llosa", "Abraham Valdelomar"))
                banco.add("Obra de Cervantes:" to listOf("Don Quijote", "La Odisea", "Matalaché", "Los Heraldos Negros"))
                banco.add("Autor de 'Los Heraldos Negros':" to listOf("César Vallejo", "Pablo Neruda", "José María Arguedas", "Julio Ramón Ribeyro"))

                // Analogías
                banco.add("Pera es a Fruta como Lechuga es a..." to listOf("Verdura", "Carne", "Dulce", "Bebida"))
                banco.add("Libro es a leer como lápiz es a..." to listOf("Escribir", "Borrar", "Dibujar", "Pintar"))

                if (nivel != "Básico") {
                    banco.add("Figura literaria que consiste en exagerar:" to listOf("Hipérbole", "Metáfora", "Anáfora", "Símil"))
                    banco.add("¿Qué es un diptongo?" to listOf("Unión de dos vocales", "Separación de vocales", "Acento en la última sílaba", "Tres vocales juntas"))
                    banco.add("Tipo de narrador que lo sabe todo:" to listOf("Omnisciente", "Protagonista", "Testigo", "Observador"))
                    banco.add("La 'catáfora' se refiere a:" to listOf("Anticipación", "Repetición", "Sustitución", "Olvido"))
                    banco.add("¿Qué es un hiato?" to listOf("Separación de vocales", "Unión de vocales", "Acento en la tilde", "Puntos suspensivos"))
                }

                if (nivel == "Avanzado") {
                    banco.add("Corriente literaria de Mario Vargas Llosa:" to listOf("Boom Latinoamericano", "Realismo", "Romanticismo", "Modernismo"))
                    banco.add("¿Qué es un soneto?" to listOf("Poema de 14 versos", "Cuento corto", "Obra de teatro", "Ensayo político"))
                    banco.add("El 'Cantar de Mio Cid' es una obra de:" to listOf("Épica medieval", "Lírica griega", "Drama renacentista", "Novela moderna"))
                }
            }
        }

        val cantidad = if (nivel == "Avanzado") 15 else 10
        return banco.shuffled().take(cantidad.coerceAtMost(banco.size)).map { pair ->
            val correct = pair.second[0]
            val shuffled = pair.second.shuffled()
            PreguntaQuiz(pregunta = pair.first, opciones = shuffled, respuestaCorrecta = shuffled.indexOf(correct))
        }
    }

    fun getMemoryContentComunicacion(grado: String): List<String> {
        val base = listOf("LIBRO", "LÁPIZ", "PAPEL", "CUENTO", "POEMA", "LETRA", "FRASE", "VERSO", "VERBO", "TEXTO", "LECTOR", "AUTOR")
        return when {
            grado.contains("Inicial") || grado.contains("A�os") -> base.take(6)
            grado.contains("1") || grado.contains("2") || grado.contains("3") -> base.take(8)
            else -> base
        }
    }

    fun getSynonymsAntonyms(nivel: String): List<PreguntaQuiz> {
        val banco = mutableListOf(
            "SINÓNIMO de Veloz" to listOf("Rápido", "Lento", "Pausado", "Quieto"),
            "ANTÓNIMO de Grande" to listOf("Pequeño", "Enorme", "Gigante", "Alto"),
            "SINÓNIMO de Hermoso" to listOf("Bello", "Feo", "Horrendo", "Simple"),
            "ANTÓNIMO de Frío" to listOf("Caliente", "Helado", "Gélido", "Templado"),
            "SINÓNIMO de Alumno" to listOf("Estudiante", "Profesor", "Director", "Padre"),
            "ANTÓNIMO de Valiente" to listOf("Cobarde", "Osado", "Fuerte", "Héroe"),
            "SINÓNIMO de Casa" to listOf("Hogar", "Calle", "Parque", "Ciudad"),
            "ANTÓNIMO de Ganar" to listOf("Perder", "Triunfar", "Lograr", "Subir")
        )
        if (nivel != "Básico") {
            banco.addAll(listOf(
                "SINÓNIMO de Efímero" to listOf("Pasajero", "Eterno", "Durable", "Lento"),
                "ANTÓNIMO de Altruismo" to listOf("Egoísmo", "Bondad", "Generosidad", "Amor"),
                "SINÓNIMO de Abundante" to listOf("Copioso", "Escaso", "Poco", "Mínimo"),
                "ANTÓNIMO de Opulencia" to listOf("Pobreza", "Riqueza", "Lujo", "Poder")
            ))
        }
        return banco.shuffled().take(10).map { pair ->
            val shuffled = pair.second.shuffled()
            PreguntaQuiz(pregunta = pair.first, opciones = shuffled, respuestaCorrecta = shuffled.indexOf(pair.second[0]))
        }
    }

    fun getGrammarQuestions(nivel: String): List<PreguntaQuiz> {
        val banco = mutableListOf(
            "En 'Gato negro', 'negro' es:" to listOf("Adjetivo", "Verbo", "Sustantivo", "Articulo"),
            "En 'Ella canta', 'canta' es:" to listOf("Verbo", "Adjetivo", "Sustantivo", "Pronombre"),
            "En 'La casa es roja', 'casa' es:" to listOf("Sustantivo", "Verbo", "Adjetivo", "Adverbio"),
            "En 'Yo juego', 'Yo' es:" to listOf("Pronombre", "Verbo", "Sustantivo", "Adjetivo"),
            "En 'Llegó tarde', 'tarde' es:" to listOf("Adverbio", "Verbo", "Sustantivo", "Adjetivo"),
            "En 'El auto azul', 'El' es:" to listOf("Artículo", "Sustantivo", "Adjetivo", "Verbo"),
            "En 'Pedro lee', 'Pedro' es:" to listOf("Sustantivo", "Verbo", "Adjetivo", "Pronombre")
        )
        if (nivel != "Básico") {
            banco.addAll(listOf(
                "En 'Muy inteligente', 'Muy' es:" to listOf("Adverbio", "Adjetivo", "Sustantivo", "Verbo"),
                "El modificador directo en 'El niño bueno' es:" to listOf("El / bueno", "niño", "bueno", "El"),
                "En 'Compró flores para ella', 'para ella' es:" to listOf("Obj. Indirecto", "Obj. Directo", "Sujeto", "Núcleo"),
                "Sustantivo propio de la oración 'Lima es grande':" to listOf("Lima", "es", "grande", "Ninguno")
            ))
        }
        val cantidad = if (nivel == "Avanzado") 20 else 15
        return banco.shuffled().take(cantidad.coerceAtMost(banco.size)).map { pair ->
            val shuffled = pair.second.shuffled()
            PreguntaQuiz(pregunta = pair.first, opciones = shuffled, respuestaCorrecta = shuffled.indexOf(pair.second[0]))
        }
    }

    fun getInterpretationQuestions(nivel: String): List<PreguntaQuiz> {
        val banco = listOf(
            "¿Qué significa 'A ojo de buen cubero'?" to listOf("Aproximadamente", "Mirar fijo", "Ser ciego", "Beber mucho"),
            "¿Qué significa 'Estar en las nubes'?" to listOf("Distraído", "Volando", "Ser alto", "Tener frío"),
            "¿Qué significa 'Tirar la toalla'?" to listOf("Rendirse", "Limpiar", "Bañarse", "Hacer ejercicio"),
            "¿Qué significa 'Costar un ojo de la cara'?" to listOf("Muy caro", "Doloroso", "Barato", "Perder la vista"),
            "¿Qué significa 'Dar gato por liebre'?" to listOf("Engañar", "Vender comida", "Regalar mascotas", "Correr rápido")
        )
        val cantidad = if (nivel == "Básico") 3 else if (nivel == "Intermedio") 4 else 5
        return banco.shuffled().take(cantidad).map { pair ->
            val shuffled = pair.second.shuffled()
            PreguntaQuiz(pregunta = pair.first, opciones = shuffled, respuestaCorrecta = shuffled.indexOf(pair.second[0]))
        }
    }

    fun getAssociationQuestions(nivel: String): List<PreguntaQuiz> {
        val banco = listOf(
            "Asocia: Carpintero es a..." to listOf("Madera", "Harina", "Metal", "Tela"),
            "Asocia: Panadero es a..." to listOf("Harina", "Madera", "Piedra", "Agua"),
            "Asocia: Doctor es a..." to listOf("Salud", "Leyes", "Construcción", "Arte"),
            "Asocia: Chef es a..." to listOf("Cocina", "Taller", "Hospital", "Escuela"),
            "Asocia: Bombero es a..." to listOf("Agua", "Fuego", "Tierra", "Viento")
        )
        val cantidad = if (nivel == "Básico") 3 else if (nivel == "Intermedio") 4 else 5
        return banco.shuffled().take(cantidad).map { pair ->
            val shuffled = pair.second.shuffled()
            PreguntaQuiz(pregunta = pair.first, opciones = shuffled, respuestaCorrecta = shuffled.indexOf(pair.second[0]))
        }
    }

    // --- CIENCIA Y AMBIENTE ---

    fun generarPreguntasCiencia(grado: String, nivel: String): List<PreguntaQuiz> {
        val cantidadInicial = 6
        if (grado.contains("Tres Años", true) || grado.contains("3 Años", true)) {
            val banco = listOf(
                PreguntaQuiz("Q-CIE-01", "¿Quién brilla en el cielo de día? ☀️", listOf("El Sol", "La Luna", "Una Nube", "Un Avión"), 0, "Ciencia", "Básico", "Tres Años"),
                PreguntaQuiz("Q-CIE-02", "¿Cuál de estos amigos vive en el agua? 🌊", listOf("Pecesito 🐟", "Pajarito 🐦", "Gatito 🐱", "León 🦁"), 0, "Ciencia", "Básico", "Tres Años"),
                PreguntaQuiz("Q-CIE-03", "¿Qué animal tiene trompa larga? 🐘", listOf("Elefante", "Jirafa", "Oso", "Perro"), 0, "Ciencia", "Básico", "Tres Años"),
                PreguntaQuiz("Q-CIE-04", "¿Qué necesita una planta para vivir? 🌱", listOf("Agua", "Caramelos", "Juguetes", "Zapatos"), 0, "Ciencia", "Básico", "Tres Años"),
                PreguntaQuiz("Q-CIE-05", "¿Cómo hace el perro? 🐶", listOf("Guau Guau", "Miau", "Pío Pío", "Oink"), 0, "Ciencia", "Básico", "Tres Años"),
                PreguntaQuiz("Q-CIE-06", "¿Qué usamos para ver los colores? 👁️", listOf("Los Ojos", "Las Orejas", "La Nariz", "La Boca"), 0, "Ciencia", "Básico", "Tres Años"),

                PreguntaQuiz("Q-CIE-07", "¿Qué sale cuando llueve y hay sol? 🌈", listOf("Arcoíris", "Nieve", "Fuego", "Viento"), 0, "Ciencia", "Intermedio", "Tres Años"),
                PreguntaQuiz("Q-CIE-08", "¿Quién nos da leche rica? 🐄", listOf("La Vaca", "El Gato", "El Pájaro", "El Pez"), 0, "Ciencia", "Intermedio", "Tres Años"),
                PreguntaQuiz("Q-CIE-09", "¿Qué parte del cuerpo late? ❤️", listOf("Corazón", "Mano", "Pie", "Pelo"), 0, "Ciencia", "Intermedio", "Tres Años"),
                PreguntaQuiz("Q-CIE-10", "¿Qué animal vuela por el cielo? 🐦", listOf("Pajarito", "Conejo", "Tortuga", "Cerdo"), 0, "Ciencia", "Intermedio", "Tres Años"),
                PreguntaQuiz("Q-CIE-11", "¿De qué color es la hierba? 🌿", listOf("Verde", "Rojo", "Azul", "Morado"), 0, "Ciencia", "Intermedio", "Tres Años"),
                PreguntaQuiz("Q-CIE-12", "¿Qué usamos para oler las flores? 👃", listOf("La Nariz", "Los Pies", "Las Manos", "Los Ojos"), 0, "Ciencia", "Intermedio", "Tres Años"),

                PreguntaQuiz("Q-CIE-13", "¿Quién sale de noche con las estrellas? 🌙", listOf("La Luna", "El Sol", "El Arcoíris", "La Lluvia"), 0, "Ciencia", "Avanzado", "Tres Años"),
                PreguntaQuiz("Q-CIE-14", "¿Qué animal tiene el cuello muy largo? 🦒", listOf("Jirafa", "Elefante", "Hipopótamo", "León"), 0, "Ciencia", "Avanzado", "Tres Años"),
                PreguntaQuiz("Q-CIE-15", "¿Qué sale de los ojos cuando lloramos? 💧", listOf("Lágrimas", "Leche", "Jugo", "Agua"), 0, "Ciencia", "Avanzado", "Tres Años"),
                PreguntaQuiz("Q-CIE-16", "¿Cómo se llama el bebé del perro? 🐶", listOf("Cachorro", "Gatito", "Pollito", "Ternero"), 0, "Ciencia", "Avanzado", "Tres Años"),
                PreguntaQuiz("Q-CIE-17", "¿Qué fruta es roja y dulce? 🍎", listOf("Manzana", "Plátano", "Pera", "Limón"), 0, "Ciencia", "Avanzado", "Tres Años"),
                PreguntaQuiz("Q-CIE-18", "¿Qué usamos para escuchar música? 👂", listOf("Las Orejas", "La Boca", "La Nariz", "Las Manos"), 0, "Ciencia", "Avanzado", "Tres Años")
            )
            return banco.filter { it.dificultad.equals(nivel, true) }.shuffled().take(cantidadInicial)
        }

        if (grado.contains("4")) {
            val banco = listOf(
                PreguntaQuiz("Q-CIE4-01", "¿Cuál es el tacho para el papel?", listOf("Azul", "Blanco", "Marrón"), 0, "Ciencia", "Básico", "Cuatro Años"),
                PreguntaQuiz("Q-CIE4-02", "¿Quién vive en la selva?", listOf("Mono 🐒", "Vaca 🐄", "Oveja 🐑"), 0, "Ciencia", "Intermedio", "Cuatro Años"),
                PreguntaQuiz("Q-CIE4-03", "¿De qué color es la naranja?", listOf("Naranja", "Verde", "Rojo"), 0, "Ciencia", "Avanzado", "Cuatro Años")
            )
            return banco.filter { it.dificultad.equals(nivel, true) }.shuffled().take(cantidadInicial)
        }

        if (grado.contains("5")) {
            val banco = listOf(
                PreguntaQuiz("Q-CIE5-01", "¿Qué necesita una semilla para crecer?", listOf("Agua y Sol", "Caramelos", "Ropa"), 0, "Ciencia", "Básico", "Cinco Años"),
                PreguntaQuiz("Q-CIE5-02", "¿Cómo está el clima si hay nieve?", listOf("Frío", "Caliente", "Templado"), 0, "Ciencia", "Intermedio", "Cinco Años"),
                PreguntaQuiz("Q-CIE5-03", "Toca el pulmón 🫁", listOf("Pulmón", "Corazón", "Cerebro"), 0, "Ciencia", "Avanzado", "Cinco Años")
            )
            return banco.filter { it.dificultad.equals(nivel, true) }.shuffled().take(cantidadInicial)
        }
        val banco = mutableListOf<Pair<String, List<String>>>()

        when {
            grado.contains("Inicial") || grado.contains("A�os") || grado.contains("Años") -> {
                banco.add("¿De qué color son las plantas?" to listOf("Verde", "Azul", "Rojo", "Amarillo"))
                banco.add("¿Qué necesita una semilla para crecer?" to listOf("Agua", "Juguetes", "Caramelos", "Ropa"))
                banco.add("¿Dónde viven los peces?" to listOf("En el agua", "En el bosque", "En la casa", "En el cielo"))
                banco.add("¿Cómo se llama el animal que da leche?" to listOf("Vaca", "León", "Pájaro", "Serpiente"))
                banco.add("¿Qué sentido usas para oler?" to listOf("Olfato (Nariz)", "Gusto", "Vista", "Oído"))
            }
            else -> {
                // Medio Ambiente
                banco.add("¿Qué gas necesitan las plantas para la fotosíntesis?" to listOf("Dióxido de carbono", "Oxígeno", "Nitrógeno", "Helio"))
                banco.add("¿Cuál es el tacho para el plástico?" to listOf("Color Blanco", "Color Rojo", "Color Negro", "Color Marrón"))
                banco.add("Fenómeno de aumento de temperatura en la Tierra:" to listOf("Calentamiento Global", "Invierno", "Tsunami", "Sismo"))
                banco.add("Parte de la planta que absorbe agua:" to listOf("Raíz", "Tallo", "Hoja", "Flor"))

                // Cuerpo Humano
                banco.add("Órgano encargado de bombear sangre:" to listOf("Corazón", "Pulmón", "Cerebro", "Estómago"))
                banco.add("Hueso más largo del cuerpo humano:" to listOf("Fémur", "Cráneo", "Costilla", "Radio"))
                banco.add("Sistema que nos permite respirar:" to listOf("Respiratorio", "Digestivo", "Circulatorio", "Óseo"))

                // Ecosistemas
                banco.add("Lugar donde vive un animal o planta:" to listOf("Hábitat", "Ecosistema", "Parque", "Selva"))
                banco.add("Animales que nacen de huevos:" to listOf("Ovíparos", "Vivíparos", "Mamíferos", "Reptiles"))

                if (nivel != "Básico") {
                    banco.add("¿Cuál es el estado de la materia del hielo?" to listOf("Sólido", "Líquido", "Gaseoso", "Plasma"))
                    banco.add("Capa de aire que rodea la Tierra:" to listOf("Atmósfera", "Hidrósfera", "Geósfera", "Biósfera"))
                    banco.add("Energía que se obtiene del Sol:" to listOf("Solar", "Eólica", "Hidráulica", "Nuclear"))
                }

                if (nivel == "Avanzado") {
                    banco.add("Unidad básica de la vida:" to listOf("Célula", "Átomo", "Molécula", "Tejido"))
                    banco.add("Proceso de cambio de estado de gas a líquido:" to listOf("Condensación", "Evaporación", "Fusión", "Solidificación"))
                    banco.add("El conjunto de poblaciones de diferentes especies:" to listOf("Comunidad", "Ecosistema", "Bioma", "Individuo"))
                }
            }
        }

        val cantidad = if (nivel == "Avanzado") 15 else 10
        return banco.shuffled().take(cantidad).map { pair ->
            val correct = pair.second[0]
            val shuffled = pair.second.shuffled()
            PreguntaQuiz(pregunta = pair.first, opciones = shuffled, respuestaCorrecta = shuffled.indexOf(correct))
        }
    }

    fun getMemoryContentCiencia(grado: String): List<String> {
        val base = listOf("🌿", "🦋", "🦁", "🌎", "💧", "☀️", "♻️", "🍎", "🦴", "🫁", "🐋", "🌵")
        return when {
            grado.contains("Inicial") || grado.contains("A�os") -> base.take(6)
            grado.contains("1") || grado.contains("2") || grado.contains("3") -> base.take(8)
            else -> base
        }
    }

    fun getWasteClassificationData(): List<Pair<String, String>> {
        return listOf(
            "Botella de Plástico" to "Blanco",
            "Cáscara de Plátano" to "Marrón",
            "Periódico Viejo" to "Azul",
            "Latas de Refresco" to "Blanco",
            "Restos de Comida" to "Marrón",
            "Cartón de Leche" to "Azul",
            "Botella de Vidrio" to "Blanco",
            "Manzana Comida" to "Marrón"
        ).shuffled()
    }

    fun getSavePlanetActions(): List<Pair<String, Boolean>> {
        return listOf(
            "Cerrar el caño mientras me lavo los dientes" to true,
            "Dejar las luces prendidas todo el día" to false,
            "Usar bolsas de tela para las compras" to true,
            "Botar basura en la calle" to false,
            "Plantar un árbol en el jardín" to true,
            "Ducharme por 30 minutos" to false,
            "Separar la basura para reciclar" to true,
            "Pisar las flores del parque" to false
        ).shuffled()
    }

    fun getAnimalHabitatReto(): List<Challenge3Anios> {
        return listOf(
            Challenge3Anios("1", "¡Mira este lugar! ¿Quién vive en LA SELVA? 🌿", "🌳", listOf("León 🦁", "Vaca 🐄", "Pollito 🐥"), 0, "¡El león es el rey de la selva!"),
            Challenge3Anios("2", "¡Mira este lugar! ¿Quién vive en LA GRANJA? 🏡", "🚜", listOf("Cerdo 🐷", "Mono 🐒", "Tiburón 🦈"), 0, "¡El cerdito vive feliz en la granja!"),
            Challenge3Anios("3", "¡Mira este lugar! ¿Quién vive en EL MAR? 🌊", "🐚", listOf("Delfín 🐬", "Gato 🐱", "Conejo 🐰"), 0, "¡Los delfines nadan en el mar azul!"),
            Challenge3Anios("4", "¡Mira este lugar! ¿Quién vive en EL POLO NORTE? ❄️", "⛄", listOf("Oso Polar 🐻‍❄️", "Camello 🐫", "Loro 🦜"), 0, "¡El oso polar ama mucho el frío!"),
            Challenge3Anios("5", "¡Mira este lugar! ¿Quién vive en EL DESIERTO? 🌵", "☀️", listOf("Camello 🐫", "Pingüino 🐧", "Vaca 🐄"), 0, "¡El camello puede caminar mucho por la arena!"),
            Challenge3Anios("6", "¡Mira este lugar! ¿Quién vive en EL BOSQUE? 🌲", "🦉", listOf("Lobo 🐺", "Pez 🐟", "Elefante 🐘"), 0, "¡El lobo corre entre los árboles del bosque!")
        ).shuffled()
    }

    fun getComidaSanaReto(): List<Challenge3Anios> {
        return listOf(
            Challenge3Anios("1", "¡Vamos a cuidar nuestra pancita! Busca una comida saludable 🍎", "😋", listOf("Manzana 🍎", "Pizza 🍕", "Chupetín 🍭"), 0, "¡La manzana es muy sana para crecer fuerte!"),
            Challenge3Anios("2", "¡Vamos a cuidar nuestra pancita! Busca algo bueno para ti 🥦", "👄", listOf("Brócoli 🥦", "Gaseosa 🥤", "Papas Fritas 🍟"), 0, "¡El brócoli nos da superpoderes!"),
            Challenge3Anios("3", "¡Vamos a cuidar nuestra pancita! ¿Qué es nutritivo? 🍌", "🥛", listOf("Plátano 🍌", "Helado 🍦", "Chocolate 🍫"), 0, "¡El plátano tiene mucha energía!"),
            Challenge3Anios("4", "¡Vamos a cuidar nuestra pancita! Escoge salud 🥕", "🥣", listOf("Zanahoria 🥕", "Hamburguesa 🍔", "Caramelos 🍬"), 0, "¡La zanahoria es excelente para tus ojos!"),
            Challenge3Anios("5", "¡Vamos a cuidar nuestra pancita! ¿Cuál es mejor? 🍐", "🍴", listOf("Pera 🍐", "Dona 🍩", "Galletas 🍪"), 0, "¡La pera es dulce y muy saludable!"),
            Challenge3Anios("6", "¡Vamos a cuidar nuestra pancita! Para estar sanos... 🍳", "💪", listOf("Huevo 🍳", "Gomitas 🍬", "Torta 🍰"), 0, "¡El huevo tiene mucha proteína para ti!")
        ).shuffled()
    }

    fun getWordsCrosswordCiencia(): List<String> {
        return listOf("PLANTA", "ANIMAL", "AGUA", "SOL", "TIERRA", "CELULA", "FOTO", "HUMANO", "VIDA", "AIRE").shuffled()
    }

    // --- RELIGIÓN ---

    fun getJesusPublicLifeEvents(): List<String> {
        return listOf(
            "Jesús es bautizado por Juan en el río Jordán",
            "Jesús elige a sus doce amigos, los apóstoles",
            "El primer milagro: Jesús convierte agua en vino en Caná",
            "Jesús enseña las Bienaventuranzas en el monte",
            "Jesús multiplica 5 panes y 2 peces para alimentar a todos",
            "Jesús camina sobre el agua del mar de Galilea",
            "Jesús sana a muchos enfermos y devuelve la vista a ciegos",
            "La Transfiguración: Jesús brilla como el sol en el monte",
            "Jesús cuenta la historia del Buen Samaritano",
            "Jesús resucita a su amigo Lázaro",
            "Jesús bendice y abraza a todos los niños",
            "Entrada triunfal de Jesús en Jerusalén sobre un burrito",
            "La Última Cena: Jesús comparte pan y vino con sus amigos",
            "Jesús ora en el huerto de Getsemaní",
            "Jesús muere en la cruz por amor a nosotros",
            "¡Jesús resucita! La tumba está vacía al tercer día"
        )
    }

    fun generarPreguntasReligion(grado: String, nivel: String): List<PreguntaQuiz> {
        val banco = mutableListOf<Pair<String, List<String>>>()

        when {
            grado.contains("Inicial") || grado.contains("Aos") || grado.contains("Años") || grado.contains("3") || grado.contains("4") || grado.contains("5") -> {
                banco.add("¿Qué milagro hizo Jesús con los peces?" to listOf("Multiplicó la comida", "Los hizo volar", "Los hizo cantar", "Los hizo desaparecer"))
                banco.add("¿Cómo se llaman los 12 amigos especiales de Jesús?" to listOf("Apóstoles", "Vecinos", "Primos", "Hermanos"))
                banco.add("¿Qué hizo Jesús en las bodas de Caná?" to listOf("Convirtió agua en vino", "Trajo pastel", "Se fue temprano", "Bailó mucho"))
                banco.add("¿Quién bautizó a Jesús en el río?" to listOf("Juan el Bautista", "Pedro", "José", "Un ángel"))
                banco.add("¿Qué hizo Jesús cuando vio a los niños?" to listOf("Los bendijo y abrazó", "Les pidió que se fueran", "Les dio tareas", "Les compró juguetes"))
                banco.add("¿Por dónde caminó Jesús durante una tormenta?" to listOf("Sobre el agua", "Por debajo del mar", "Sobre las nubes", "Por un puente"))
                banco.add("¿A quién resucitó Jesús, su gran amigo?" to listOf("Lázaro", "Juan", "Mateo", "Marcos"))
                banco.add("¿Cómo entró Jesús a Jerusalén?" to listOf("Montado en un burrito", "En un caballo blanco", "Caminando solo", "En un carro"))
            }
            else -> {
                // Vida de Jesús y Biblia
                banco.add("¿En qué ciudad nació Jesús?" to listOf("Belén", "Nazaret", "Jerusalén", "Roma"))
                banco.add("¿Cuántos son los mandamientos?" to listOf("10", "12", "7", "5"))
                banco.add("¿Quién construyó el arca?" to listOf("Noé", "Moisés", "Abraham", "David"))
                banco.add("¿Quién liberó al pueblo de Egipto?" to listOf("Moisés", "Josué", "Samuel", "Saúl"))
                banco.add("Primer libro de la Biblia:" to listOf("Génesis", "Éxodo", "Mateo", "Apocalipsis"))
                banco.add("¿Qué milagro hizo Jesús en las bodas de Caná?" to listOf("Convertir agua en vino", "Caminar sobre el mar", "Multiplicar panes", "Curar a un ciego"))
                banco.add("¿Quién fue el precursor de Jesús?" to listOf("Juan el Bautista", "Pedro", "Pablo", "Santiago"))
                banco.add("¿Cómo se llama el monte donde Jesús fue crucificado?" to listOf("Calvario", "Sinaí", "Olivos", "Tabor"))
                banco.add("¿Quién bautizó a Jesús?" to listOf("Juan el Bautista", "Pedro", "Santiago", "Andrés"))
                banco.add("¿Qué milagro hizo Jesús con los 5 panes y 2 peces?" to listOf("Multiplicación", "Desaparición", "Fusión", "Creación"))
                banco.add("¿Quién caminó sobre el agua con Jesús?" to listOf("Pedro", "Juan", "Judas", "Tomás"))

                if (nivel != "Básico") {
                    banco.add("¿Qué celebramos en Pentecostés?" to listOf("Venida Espíritu Santo", "Nacimiento Jesús", "Muerte Jesús", "Resurrección"))
                    banco.add("Sacramento que nos hace hijos de Dios:" to listOf("Bautismo", "Comunión", "Confirmación", "Matrimonio"))
                    banco.add("¿Quién traicionó a Jesús?" to listOf("Judas Iscariote", "Pedro", "Andrés", "Tomás"))
                    banco.add("¿Cuál es el gran mandamiento que nos dejó Jesús?" to listOf("Amarnos los unos a los otros", "No robar", "Honrar a los padres", "No mentir"))
                    banco.add("¿Qué apóstol dudó de la resurrección de Jesús?" to listOf("Tomás", "Felipe", "Bartolomé", "Mateo"))
                    banco.add("¿Cómo se llama el jardín donde Jesús oró antes de ser entregado?" to listOf("Getsemaní", "Edén", "Babilonia", "Sinaí"))
                }

                if (nivel == "Avanzado") {
                    banco.add("¿Cuál es el último libro de la Biblia?" to listOf("Apocalipsis", "Salmos", "Hechos", "Hebreos"))
                    banco.add("¿Quién es el autor principal de los Salmos?" to listOf("David", "Salomón", "Moisés", "Pablo"))
                    banco.add("¿Cuántos apóstoles eligió Jesús?" to listOf("12", "10", "7", "72"))
                    banco.add("¿Qué apóstol negó a Jesús tres veces?" to listOf("Pedro", "Juan", "Judas", "Tomás"))
                    banco.add("¿Quién escribió el libro de Hechos de los Apóstoles?" to listOf("Lucas", "Marcos", "Mateo", "Juan"))
                    banco.add("¿Cuál fue el primer mártir de la iglesia cristiana?" to listOf("Esteban", "Pablo", "Pedro", "Santiago"))
                }
            }
        }

        val cantidad = if (nivel == "Avanzado") 15 else 10
        return banco.shuffled().take(cantidad.coerceAtMost(banco.size)).map { pair ->
            val correct = pair.second[0]
            val shuffled = pair.second.shuffled()
            PreguntaQuiz(pregunta = pair.first, opciones = shuffled, respuestaCorrecta = shuffled.indexOf(correct))
        }
    }

    fun getWordsReligion(nivel: String): List<Pair<String, Color>> {
        val base = listOf(
            "BIBLIA" to Color(0xFF795548),
            "JESUS" to Color(0xFFE91E63),
            "MARIA" to Color(0xFF2196F3),
            "AMOR" to Color(0xFFF44336),
            "DIOS" to Color(0xFFFF9800),
            "CRUZ" to Color(0xFF9C27B0),
            "FE" to Color(0xFF4CAF50),
            "ORAR" to Color(0xFF00BCD4),
            "IGLESIA" to Color(0xFF607D8B),
            "PAZ" to Color(0xFF8BC34A)
        )
        return when(nivel) {
            "Avanzado" -> base + listOf(
                "PENTECOSTES" to Color(0xFFFF5722),
                "SACRAMENTO" to Color(0xFF3F51B5),
                "APOSTOL" to Color(0xFF009688),
                "PROFECIA" to Color(0xFF673AB7)
            )
            "Intermedio" -> base + listOf(
                "BAUTISMO" to Color(0xFF03A9F4),
                "MANDAMIENTO" to Color(0xFFCDDC39),
                "MILAGRO" to Color(0xFFFFC107)
            )
            else -> base
        }.shuffled()
    }

    fun getMemoryContentReligion(grado: String): List<String> {
        val base = listOf("✝️", "📖", "⛪", "👵", "🍷", "🙏", "🚢", "🕊️", "⭐", "🍞", "👼", "👑")
        return when {
            grado.contains("Inicial") || grado.contains("A�os") -> base.take(6)
            grado.contains("1") || grado.contains("2") || grado.contains("3") -> base.take(8)
            else -> base
        }
    }

    fun getMentiraOVerdadReligion(): List<Pair<String, Boolean>> {
        return listOf(
            "¿María nació en Belén?" to false,
            "¿Su padre se llamaba Joaquín?" to true,
            "¿Se casó con el apóstol Juan?" to false,
            "¿Tuvo cinco hijos?" to false,
            "¿Es la madre de todos nosotros?" to true,
            "¿El nombre de María en hebreo es Miriam?" to true,
            "¿Su madre se llamaba Ana?" to true,
            "¿Vivió siempre en Jerusalén?" to false,
            "¿Su esposo se llamaba José?" to true,
            "¿Visitó a su prima Isabel?" to true,
            "¿Huyó a Egipto con su familia?" to true,
            "¿Estuvo junto a Jesús en la Cruz?" to true
        ).shuffled()
    }

    fun getWordsCrosswordReligion(): List<String> {
        return listOf("ESPIRITU", "SANTO", "LENGUAS", "FUEGO", "VIENTO", "APOSTOL", "MARIA", "MISION", "GRACIA", "PODER").shuffled()
    }

    // --- GENERAL ---

    fun generarPreguntasArte(nivel: String): List<PreguntaQuiz> {
        val banco = mutableListOf(
            PreguntaQuiz("1", "¿Cuál es el color del sol? ☀️", listOf("Amarillo", "Azul", "Verde", "Negro"), 0, "Arte", "Básico", "Tres Años", "¡Mira el sol brillante! ¿De qué color es? Toca el color amarillo."),
            PreguntaQuiz("2", "¿Qué color es el cielo cuando está despejado? ☁️", listOf("Azul", "Rojo", "Verde", "Gris"), 0, "Arte", "Básico", "Tres Años", "¡El cielo es muy grande! ¿Qué color tiene hoy?"),
            PreguntaQuiz("3", "¿De qué color es la manzana madura? 🍎", listOf("Rojo", "Azul", "Blanco", "Negro"), 0, "Arte", "Básico", "Tres Años", "¡Mmm, qué rica manzana! ¿De qué color es su cáscara?"),
            PreguntaQuiz("4", "¿Qué color tiene el pastito? 🌿", listOf("Verde", "Amarillo", "Azul", "Naranja"), 0, "Arte", "Básico", "Tres Años", "¡El pasto es suave! ¿De qué color lo vemos?"),
            PreguntaQuiz("5", "¿De qué color es el pollito? 🐥", listOf("Amarillo", "Rojo", "Azul", "Verde"), 0, "Arte", "Básico", "Tres Años", "¡Pío pío! ¿De qué color es nuestro amigo el pollito?"),
            PreguntaQuiz("6", "¿Qué color tiene el mar? 🌊", listOf("Azul", "Naranja", "Negro", "Rojo"), 0, "Arte", "Básico", "Tres Años", "¡El agua del mar es muy bonita! ¿De qué color es?"),

            PreguntaQuiz("7", "Si mezclamos Rojo y Amarillo... 🎨", listOf("Naranja", "Verde", "Morado", "Café"), 0, "Arte", "Intermedio", "Tres Años", "¡Magia! Si juntas rojo y amarillo... ¿qué color sale?"),
            PreguntaQuiz("8", "¿Qué forma tiene una pelota? ⚽", listOf("Círculo", "Cuadrado", "Triángulo", "Rectángulo"), 0, "Arte", "Intermedio", "Tres Años", "¡Mira la pelota! ¿Qué forma geométrica tiene?"),
            PreguntaQuiz("9", "¿Qué forma tiene el techo de una casita? 🏠", listOf("Triángulo", "Círculo", "Cuadrado", "Corazón"), 0, "Arte", "Intermedio", "Tres Años", "¡El techo nos protege! ¿Qué forma tiene?"),
            PreguntaQuiz("10", "¿De qué color es la zanahoria? 🥕", listOf("Naranja", "Azul", "Morado", "Rosa"), 0, "Arte", "Intermedio", "Tres Años", "¡La zanahoria es buena para la vista! ¿De qué color es?"),
            PreguntaQuiz("11", "Si mezclamos Azul y Amarillo... 🎨", listOf("Verde", "Rojo", "Naranja", "Gris"), 0, "Arte", "Intermedio", "Tres Años", "¡Magia! Si juntas azul y amarillo... ¿qué color sale?"),
            PreguntaQuiz("12", "¿Qué forma tiene una ventana cuadrada? 🪟", listOf("Cuadrado", "Círculo", "Triángulo", "Estrella"), 0, "Arte", "Intermedio", "Tres Años", "¡Mira la ventana! ¿Qué forma tiene?"),

            PreguntaQuiz("13", "Si mezclamos pintura Amarilla y Azul... ¿Qué color mágico sale? 🎨", listOf("Verde 🟢", "Rojo 🔴", "Negro ⚫", "Blanco ⚪"), 0, "Arte", "Avanzado", "Tres Años", "¡Magia de colores! Si juntas el sol amarillo y el mar azul... ¿qué color aparecerá?"),
            PreguntaQuiz("14", "¿Qué color sale si mezclamos Rojo y Azul? 🎨", listOf("Morado", "Verde", "Naranja", "Blanco"), 0, "Arte", "Avanzado", "Tres Años", "¡Más magia! Rojo y azul se dan la mano y sale el..."),
            PreguntaQuiz("15", "¿Cuál es la sombra de un cuadrado? ⬛", listOf("Un cuadrado negro", "Un círculo", "Un triángulo", "Una estrella"), 0, "Arte", "Avanzado", "Tres Años", "¡Busca la sombra! ¿Cuál le pertenece al cuadrado?"),
            PreguntaQuiz("16", "¿Qué objeto es simétrico? 🦋", listOf("Mariposa", "Piedra", "Nube", "Rama"), 0, "Arte", "Avanzado", "Tres Años", "¡Mira qué bonita mariposa! Sus dos alitas son iguales."),
            PreguntaQuiz("17", "¿Cuál es el color secundario? 🍊", listOf("Naranja", "Rojo", "Azul", "Amarillo"), 0, "Arte", "Avanzado", "Tres Años", "¡Busca el color que sale de una mezcla!"),
            PreguntaQuiz("18", "¿Qué forma tiene una estrella de mar? ⭐", listOf("Estrella", "Círculo", "Triángulo", "Cuadrado"), 0, "Arte", "Avanzado", "Tres Años", "¡Busca la forma de la estrella en el mar!")
        )

        if (nivel != "Básico") {
            banco.addAll(bancoPreguntasArtFamosos.filter { it.dificultad.equals(nivel, true) })
        }

        return banco.filter { it.dificultad.equals(nivel, true) }.shuffled().take(10)
    }

    fun getEscultorSombrasReto(nivel: String): List<Challenge3Anios> {
        val banco = listOf(
            // BÁSICO: Formas Puras
            Challenge3Anios("S-B1", "¡Mira la sombra misteriosa! ¿A qué forma le pertenece?", "silueta_circulo_negra", listOf("img_circulo_color", "img_cuadrado_color", "img_triangulo_color"), 0, "¡Es un círculo redondo!"),
            Challenge3Anios("S-B2", "¡Mira la sombra misteriosa! ¿Qué forma es esta?", "silueta_cuadrado_negra", listOf("img_triangulo_color", "img_cuadrado_color", "img_estrella_color"), 1, "¡Es un cuadrado azul!"),
            Challenge3Anios("S-B3", "¡Mira la sombra misteriosa! ¿A cuál se parece?", "silueta_triangulo_negra", listOf("img_circulo_color", "img_rombo_color", "img_triangulo_color"), 2, "¡Es un triángulo rojo!"),
            Challenge3Anios("S-B4", "¡Mira la sombra misteriosa! ¿Cuál es su color?", "silueta_estrella_negra", listOf("img_estrella_color", "img_corazon_color", "img_luna_color"), 0, "¡Es una estrella brillante!"),
            Challenge3Anios("S-B5", "¡Mira la sombra misteriosa! ¿Qué forma ves?", "silueta_corazon_negra", listOf("img_luna_color", "img_corazon_color", "img_circulo_color"), 1, "¡Es un lindo corazón!"),
            Challenge3Anios("S-B6", "¡Mira la sombra misteriosa! ¿A quién pertenece?", "silueta_luna_negra", listOf("img_triangulo_color", "img_estrella_color", "img_luna_color"), 2, "¡Es la luna de la noche!"),

            // INTERMEDIO: Herramientas de Arte
            Challenge3Anios("S-I1", "¡Mira la sombra misteriosa! ¿Qué usa el pintor?", "silueta_pincel_negra", listOf("img_pincel_color", "img_tijeras_color", "img_regla_color"), 0, "¡Es el pincel para pintar!"),
            Challenge3Anios("S-I2", "¡Mira la sombra misteriosa! ¿Con qué dibujamos?", "silueta_lapiz_negra", listOf("img_borrador_color", "img_lapiz_color", "img_pintura_color"), 1, "¡Es el lápiz de colores!"),
            Challenge3Anios("S-I3", "¡Mira la sombra misteriosa! ¿Qué herramienta es?", "silueta_tijeras_negra", listOf("img_regla_color", "img_paleta_color", "img_tijeras_color"), 2, "¡Son las tijeras de papel!"),
            Challenge3Anios("S-I4", "¡Mira la sombra misteriosa! ¿Dónde están los colores?", "silueta_paleta_negra", listOf("img_paleta_color", "img_pincel_color", "img_bote_color"), 0, "¡Es la paleta del artista!"),
            Challenge3Anios("S-I5", "¡Mira la sombra misteriosa! ¿Qué usamos para borrar?", "silueta_borrador_negra", listOf("img_lapiz_color", "img_borrador_color", "img_regla_color"), 1, "¡Es el borrador mágico!"),
            Challenge3Anios("S-I6", "¡Mira la sombra misteriosa! ¿Qué herramienta ves?", "silueta_regla_negra", listOf("img_tijeras_color", "img_paleta_color", "img_regla_color"), 2, "¡Es la regla para medir!"),

            // AVANZADO: Animales y Objetos
            Challenge3Anios("S-A1", "¡Mira la sombra misteriosa! ¿Qué animalito es?", "silueta_leon_negra", listOf("img_leon_color", "img_pajaro_color", "img_pez_color"), 0, "¡Es el león con melena!"),
            Challenge3Anios("S-A2", "¡Mira la sombra misteriosa! ¿Quién es este amigo?", "silueta_elefante_negra", listOf("img_gato_color", "img_elefante_color", "img_mono_color"), 1, "¡Es el gran elefante!"),
            Challenge3Anios("S-A3", "¡Mira la sombra misteriosa! ¿Quién camina por ahí?", "silueta_gato_negra", listOf("img_pez_color", "img_pajaro_color", "img_gato_color"), 2, "¡Es un gatito que hace miau!"),
            Challenge3Anios("S-A4", "¡Mira la sombra misteriosa! ¿Quién vuela en el cielo?", "silueta_pajaro_negra", listOf("img_pajaro_color", "img_leon_color", "img_mono_color"), 0, "¡Es un pajarito cantor!"),
            Challenge3Anios("S-A5", "¡Mira la sombra misteriosa! ¿Quién salta en el árbol?", "silueta_mono_negra", listOf("img_elefante_color", "img_mono_color", "img_gato_color"), 1, "¡Es el mono divertido!"),
            Challenge3Anios("S-A6", "¡Mira la sombra misteriosa! ¿Quién nada en el agua?", "silueta_pez_negra", listOf("img_leon_color", "img_pajaro_color", "img_pez_color"), 2, "¡Es un pecesito nadador!")
        )
        return banco.filter {
            when(nivel) {
                "Básico" -> it.id.startsWith("S-B")
                "Intermedio" -> it.id.startsWith("S-I")
                else -> it.id.startsWith("S-A")
            }
        }.shuffled().take(6)
    }

    fun getEspejoMagicoReto(nivel: String): List<Challenge3Anios> {
        val banco = listOf(
            // BÁSICO: Formas Simétricas
            Challenge3Anios("E-B1", "¡Oh, el espejo se rompió! Completa el Círculo.", "mitad_izq_circulo", listOf("mitad_der_circulo", "mitad_der_cuadrado", "mitad_der_triangulo"), 0, "¡Círculo completo!"),
            Challenge3Anios("E-B2", "¡Oh, el espejo se rompió! Completa el Cuadrado.", "mitad_izq_cuadrado", listOf("mitad_der_triangulo", "mitad_der_cuadrado", "mitad_der_estrella"), 1, "¡Cuadrado perfecto!"),
            Challenge3Anios("E-B3", "¡Oh, el espejo se rompió! Completa el Triángulo.", "mitad_izq_triangulo", listOf("mitad_der_circulo", "mitad_der_rombo", "mitad_der_triangulo"), 2, "¡Triángulo listo!"),
            Challenge3Anios("E-B4", "¡Oh, el espejo se rompió! Completa la Estrella.", "mitad_izq_estrella", listOf("mitad_der_estrella", "mitad_der_corazon", "mitad_der_luna"), 0, "¡Estrella brillante!"),
            Challenge3Anios("E-B5", "¡Oh, el espejo se rompió! Completa el Corazón.", "mitad_izq_corazon", listOf("mitad_der_luna", "mitad_der_corazon", "mitad_der_circulo"), 1, "¡Corazón de amor!"),
            Challenge3Anios("E-B6", "¡Oh, el espejo se rompió! Completa el Rombo.", "mitad_izq_rombo", listOf("mitad_der_cuadrado", "mitad_der_estrella", "mitad_der_rombo"), 2, "¡Rombo terminado!"),

            // INTERMEDIO: Naturaleza
            Challenge3Anios("E-I1", "¡Oh, el espejo se rompió! Completa la linda Flor.", "mitad_izq_flor", listOf("mitad_der_flor", "mitad_der_hoja", "mitad_der_sol"), 0, "¡Qué flor tan bella!"),
            Challenge3Anios("E-I2", "¡Oh, el espejo se rompió! Completa la Mariposa.", "mitad_izq_mariposa", listOf("mitad_der_abeja", "mitad_der_mariposa", "mitad_der_mariquita"), 1, "¡Vuela mariposa!"),
            Challenge3Anios("E-I3", "¡Oh, el espejo se rompió! Completa el Árbol.", "mitad_izq_arbol", listOf("mitad_der_nube", "mitad_der_sol", "mitad_der_arbol"), 2, "¡Árbol fuerte!"),
            Challenge3Anios("E-I4", "¡Oh, el espejo se rompió! Completa la Hoja.", "mitad_izq_hoja", listOf("mitad_der_hoja", "mitad_der_flor", "mitad_der_nube"), 0, "¡Hoja verde!"),
            Challenge3Anios("E-I5", "¡Oh, el espejo se rompió! Completa el Sol.", "mitad_izq_sol", listOf("mitad_der_luna", "mitad_der_sol", "mitad_der_nube"), 1, "¡Sol radiante!"),
            Challenge3Anios("E-I6", "¡Oh, el espejo se rompió! Completa la Nube.", "mitad_izq_nube", listOf("mitad_der_sol", "mitad_der_luna", "mitad_der_nube"), 2, "¡Nube de algodón!"),

            // AVANZADO: Aula de Arte
            Challenge3Anios("E-A1", "¡Oh, el espejo se rompió! Completa la Paleta.", "mitad_izq_paleta", listOf("mitad_der_paleta", "mitad_der_bote", "mitad_der_pincel"), 0, "¡Colores listos!"),
            Challenge3Anios("E-A2", "¡Oh, el espejo se rompió! Completa el Bote de Pintura.", "mitad_izq_bote", listOf("mitad_der_pincel", "mitad_der_bote", "mitad_der_lapiz"), 1, "¡Pintura para todos!"),
            Challenge3Anios("E-A3", "¡Oh, el espejo se rompió! Completa el Caballete.", "mitad_izq_caballete", listOf("mitad_der_rodillo", "mitad_der_paleta", "mitad_der_caballete"), 2, "¡Para sostener mi arte!"),
            Challenge3Anios("E-A4", "¡Oh, el espejo se rompió! Completa el Pincel.", "mitad_izq_pincel", listOf("mitad_der_pincel", "mitad_der_lapiz", "mitad_der_rodillo"), 0, "¡A pintar se ha dicho!"),
            Challenge3Anios("E-A5", "¡Oh, el espejo se rompió! Completa el Lápiz.", "mitad_izq_lapiz", listOf("mitad_der_borrador", "mitad_der_lapiz", "mitad_der_regla"), 1, "¡A dibujar!"),
            Challenge3Anios("E-A6", "¡Oh, el espejo se rompió! Completa el Rodillo.", "mitad_izq_rodillo", listOf("mitad_der_bote", "mitad_der_paleta", "mitad_der_rodillo"), 2, "¡Rodillo para paredes!")
        )
        return banco.filter {
            when(nivel) {
                "Básico" -> it.id.startsWith("E-B")
                "Intermedio" -> it.id.startsWith("E-I")
                else -> it.id.startsWith("E-A")
            }
        }.shuffled().take(6)
    }

    fun getMemoryPairs(grado: String): Int {
        return when {
            grado.contains("Inicial", true) || grado.contains("Años", true) -> 5
            grado.contains("1") || grado.contains("2") || grado.contains("3") -> 10
            else -> 20
        }
    }

    fun getMemoryContent(grado: String): List<String> {
        val shapes = listOf("△", "□", "◯", "⭐", "◇", "⬡", "▭", "▽")
        val numbers = (1..20).map { it.toString() }
        val mathSigns = listOf("+", "-", "x", "÷", "=", ">", "<", "%")
        return when {
            grado.contains("Inicial", true) || grado.contains("A�os", true) -> (shapes + numbers.take(10)).shuffled()
            else -> (numbers + mathSigns + shapes).shuffled()
        }
    }
}
