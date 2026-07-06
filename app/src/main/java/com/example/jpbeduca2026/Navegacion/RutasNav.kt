package com.example.jpbeduca2026.Navegacion

sealed class RutasNav(val ruta: String) {
    object Welcome : RutasNav("welcome")
    object LoginEstudiante : RutasNav("login_estudiante")
    object LoginDocente : RutasNav("login_docente")
    object Registro : RutasNav("registro")
    object RegistroEstudiante : RutasNav("registro_estudiante")
    object RegistroDocente : RutasNav("registro_docente")
    object HomeEstudiante : RutasNav("home_estudiante")
    object HomeDocente : RutasNav("home_docente")
    object NivelSeleccion : RutasNav("nivel_seleccion/{curso}") {
        fun crearRuta(curso: String) = "nivel_seleccion/$curso"
    }
    object SeleccionJuego : RutasNav("seleccion_juego/{curso}/{nivel}") {
        fun crearRuta(curso: String, nivel: String) = "seleccion_juego/$curso/$nivel"
    }
    
    // Rutas de Juegos
    object QuizJuego : RutasNav("quiz_juego/{curso}/{nivel}") {
        fun crearRuta(curso: String, nivel: String) = "quiz_juego/$curso/$nivel"
    }
    object MemoriaJuego : RutasNav("memoria_juego/{curso}/{nivel}") {
        fun crearRuta(curso: String, nivel: String) = "memoria_juego/$curso/$nivel"
    }
    object SudokuJuego : RutasNav("sudoku_juego")
    object PupiletrasJuego : RutasNav("pupiletras_juego/{curso}/{nivel}") {
        fun crearRuta(curso: String, nivel: String) = "pupiletras_juego/$curso/$nivel"
    }
    object AdivinaNumeroJuego : RutasNav("adivina_numero_juego/{curso}/{nivel}") {
        fun crearRuta(curso: String, nivel: String) = "adivina_numero_juego/$curso/$nivel"
    }
    object AjedrezJuego : RutasNav("ajedrez_juego")
    object CrucigramaJuego : RutasNav("crucigrama_juego/{curso}/{nivel}") {
        fun crearRuta(curso: String, nivel: String) = "crucigrama_juego/$curso/$nivel"
    }
    object CompletarJuego : RutasNav("completar_juego")
    object LaberintoMatematica : RutasNav("laberinto_matematica")
    object BuscaminasMath : RutasNav("buscaminas_math")
    object UnscrambleGame : RutasNav("unscramble_game/{curso}") {
        fun crearRuta(curso: String) = "unscramble_game/$curso"
    }
    object SortingGame : RutasNav("sorting_game/{curso}") {
        fun crearRuta(curso: String) = "sorting_game/$curso"
    }
    object JesusTimeline : RutasNav("jesus_timeline")
    
    // Rutas Comunicación
    object SinonimosAntonimos : RutasNav("sinonimos_antonimos")
    object Gramatica : RutasNav("gramatica")
    object Asociacion : RutasNav("asociacion")
    object Interpretacion : RutasNav("interpretacion")

    // Rutas Ciencia y Ambiente
    object ClasificaResiduos : RutasNav("clasifica_residuos")
    object RompecabezasEco : RutasNav("rompecabezas_eco")
    object SalvaPlaneta : RutasNav("salva_planeta")
    object ExploradorCientifico : RutasNav("explorador_cientifico")
    object AventuraReciclaje : RutasNav("aventura_reciclaje")
    object AnimalesCasa : RutasNav("animales_casa")
    object ComidaSana : RutasNav("comida_sana")

    // Rutas Religión
    object MentiraVerdad : RutasNav("mentira_verdad")

    // Rutas Inglés
    object PronunciationJudge : RutasNav("pronunciation_judge")
    object EnglishMonopoly : RutasNav("english_monopoly")
    object FlashcardBattle : RutasNav("flashcard_battle")
    object WordDetective : RutasNav("word_detective")
    object MemoryCardBattleIngles : RutasNav("memory_card_battle_ingles")
    object StoryBuilder : RutasNav("story_builder")
    object TriviaTower : RutasNav("trivia_tower")
    object ListeningQuest : RutasNav("listening_quest")
    object VerbTenseArena : RutasNav("verb_tense_arena")
    object PhrasalVerbEscape : RutasNav("phrasal_verb_escape")
    object GrammarKart : RutasNav("grammar_kart")
    object IdiomDetective : RutasNav("idiom_detective")

    // Rutas Arte
    object ColorMixer : RutasNav("color_mixer")
    object PaintBySound : RutasNav("paint_by_sound")
    object DigitalCanvas : RutasNav("digital_canvas")
    object SoundDetective : RutasNav("sound_detective")
    object RhythmPainter : RutasNav("rhythm_painter")
    object ColorTheory : RutasNav("color_theory")
    object KaraokeArtistico : RutasNav("karaoke_artistico")
    object EmotionPortrait : RutasNav("emotion_portrait")
    object EscultorSombras : RutasNav("escultor_sombras")
    object EspejoMagico : RutasNav("espejo_magico")
    object PintoresFamosos : RutasNav("pintores_famosos")

    // Rutas Comunicación 3 Años
    object RimasJuego : RutasNav("rimas_juego")
    object VeoVeoJuego : RutasNav("veoveo_juego")
    object SonidosJuego : RutasNav("sonidos_juego")
    object MochilaJuego : RutasNav("mochila_juego")

    // Rutas Mapas
    object MapaInteractivo : RutasNav("mapa_interactivo")
}
