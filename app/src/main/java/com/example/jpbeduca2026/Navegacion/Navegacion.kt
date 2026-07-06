package com.example.jpbeduca2026.Navegacion

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.jpbeduca2026.ViewModel.AuthViewModel
import com.example.jpbeduca2026.VistasUI.JuegosUI.Seleccion.SeleccionJuegoUI
import com.example.jpbeduca2026.VistasUI.JuegosUI.Seleccion.NivelSeleccionUI
import com.example.jpbeduca2026.VistasUI.LoginUI.LoginDocenteUI
import com.example.jpbeduca2026.VistasUI.LoginUI.LoginEstudianteUI
import com.example.jpbeduca2026.VistasUI.LoginUI.LoginUI
import com.example.jpbeduca2026.VistasUI.MenuUI.MenuDocenteUI
import com.example.jpbeduca2026.VistasUI.MenuUI.MenuEstudianteUI
import com.example.jpbeduca2026.VistasUI.MenuUI.RegistroUI
import com.example.jpbeduca2026.VistasUI.RegistrosUI.RegistroDocenteUI
import com.example.jpbeduca2026.VistasUI.RegistrosUI.RegistroEstudianteUI
import com.example.jpbeduca2026.Navegacion.RutasNav

// INICIAL - MATEMÁTICA
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.matematica.QuizMatematicoUI as QuizInicialMat
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.matematica.AdivinaNumeroUI as AdivinaInicial
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.matematica.CompletarOperacionUI as CompletarInicial
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.matematica.LaberintoMatematicaUI as LaberintoInicial

// INICIAL - COMUNICACIÓN
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.comunicacion.QuizJuegoUI as QuizInicialCom
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.comunicacion.MemoriaJuegoUI as MemoriaInicialCom
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.comunicacion.PupiletrasJuegoUI as PupiletrasInicialCom
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.comunicacion.RetoVisualUI

// INICIAL - CIENCIA
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.ciencia.QuizJuegoUI as QuizInicialCie
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.ciencia.ClasificaResiduosUI as ClasificaInicial
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.ciencia.SalvaPlanetaUI as SalvaInicial
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.ciencia.AnimalesCasaUI as AnimalesInicial
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.ciencia.ComidaSanaUI as ComidaSanaInicial

// INICIAL - ARTE
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.arte.ColorMixerUI as MixerInicial
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.arte.DigitalCanvasUI as CanvasInicial
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.arte.EscultorSombrasUI as EscultorInicial
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.arte.EspejoMagicoUI as EspejoInicial
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelInicial.arte.PintoresFamososUI as PintoresInicial

// PRIMARIA ALIASES (Usa PrimariaPrimero como base para simplificar)
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.matematica.QuizMatematicoUI as QuizPrimaria
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.matematica.AdivinaNumeroUI as AdivinaPrimaria
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.matematica.CompletarOperacionUI as CompletarPrimaria
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.matematica.LaberintoMatematicaUI as LaberintoPrimaria
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.matematica.AjedrezUI
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.matematica.SudokuJuegoUI
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.matematica.BuscaminasMathUI
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion.MemoriaJuegoUI as MemoriaPrimaria
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion.PupiletrasJuegoUI as PupiletrasPrimaria
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion.CrucigramaJuegoUI
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion.UnscrambleGameUI
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.comunicacion.SinonimosAntonimosUI
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.religion.JesusTimelineUI
import com.example.jpbeduca2026.VistasUI.JuegosUI.NivelPrimaria.PrimariaPrimero.ingles.PronunciationJudgeUI

@Composable
fun NavegacionApp() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = RutasNav.Welcome.ruta
    ) {
        composable(RutasNav.Welcome.ruta) {
            LoginUI(
                onEstudianteClick = {
                    authViewModel.resetState()
                    navController.navigate(RutasNav.LoginEstudiante.ruta)
                },
                onDocenteClick = {
                    navController.navigate(RutasNav.LoginDocente.ruta)
                },
                onRegistroClick = { navController.navigate(RutasNav.Registro.ruta) }
            )
        }

        composable(RutasNav.LoginDocente.ruta) {
            LoginDocenteUI(
                viewModel = authViewModel,
                onLoginSuccess = { navController.navigate(RutasNav.HomeDocente.ruta) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(RutasNav.LoginEstudiante.ruta) {
            LoginEstudianteUI(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(RutasNav.HomeEstudiante.ruta)
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(RutasNav.Registro.ruta) {
            RegistroUI(
                viewModel = authViewModel,
                onBack = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() }
            )
        }

        composable(RutasNav.RegistroDocente.ruta) {
            RegistroDocenteUI(
                viewModel = authViewModel,
                onBack = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() }
            )
        }

        composable(RutasNav.RegistroEstudiante.ruta) {
            RegistroEstudianteUI(
                viewModel = authViewModel,
                onBack = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() }
            )
        }

        composable(RutasNav.HomeDocente.ruta) {
            MenuDocenteUI(viewModel = authViewModel, onLogout = {
                authViewModel.resetState()
                navController.navigate(RutasNav.Welcome.ruta) { popUpTo(0) }
            })
        }

        composable(RutasNav.HomeEstudiante.ruta) {
            MenuEstudianteUI(viewModel = authViewModel, onLogout = {
                authViewModel.resetState()
                navController.navigate(RutasNav.Welcome.ruta) { popUpTo(0) }
            }, onAreaClick = { area ->
                navController.navigate(RutasNav.NivelSeleccion.crearRuta(area))
            })
        }

        composable(
            route = RutasNav.NivelSeleccion.ruta,
            arguments = listOf(navArgument("curso") { type = NavType.StringType })
        ) {
            val curso = it.arguments?.getString("curso") ?: ""
            NivelSeleccionUI(
                curso = curso,
                viewModel = authViewModel,
                onBack = { navController.popBackStack() },
                onNivelSelected = { nivel ->
                    navController.navigate(RutasNav.SeleccionJuego.crearRuta(curso, nivel))
                }
            )
        }

        composable(
            route = RutasNav.SeleccionJuego.ruta,
            arguments = listOf(
                navArgument("curso") { type = NavType.StringType },
                navArgument("nivel") { type = NavType.StringType }
            )
        ) {
            val curso = it.arguments?.getString("curso") ?: ""
            val nivel = it.arguments?.getString("nivel") ?: "Básico"
            SeleccionJuegoUI(
                viewModel = authViewModel,
                curso = curso,
                nivel = nivel,
                onBack = { navController.popBackStack() },
                onGameClick = { juego ->
                    when (juego) {
                        "Quiz" -> navController.navigate(RutasNav.QuizJuego.crearRuta(curso, nivel))
                        "Memoria" -> navController.navigate(RutasNav.MemoriaJuego.crearRuta(curso, nivel))
                        "Pupiletras" -> navController.navigate(RutasNav.PupiletrasJuego.crearRuta(curso, nivel))
                        "Rimas" -> navController.navigate(RutasNav.RimasJuego.ruta)
                        "VeoVeo" -> navController.navigate(RutasNav.VeoVeoJuego.ruta)
                        "Sonidos" -> navController.navigate(RutasNav.SonidosJuego.ruta)
                        "Mochila" -> navController.navigate(RutasNav.MochilaJuego.ruta)
                        "Adivina" -> navController.navigate(RutasNav.AdivinaNumeroJuego.crearRuta(curso, nivel))
                        "Completar" -> navController.navigate(RutasNav.CompletarJuego.ruta)
                        "Laberinto" -> navController.navigate(RutasNav.LaberintoMatematica.ruta)
                        "Ajedrez" -> navController.navigate(RutasNav.AjedrezJuego.ruta)
                        "Sudoku" -> navController.navigate(RutasNav.SudokuJuego.ruta)
                        "Buscaminas" -> navController.navigate(RutasNav.BuscaminasMath.ruta)
                        "Crucigrama" -> navController.navigate(RutasNav.CrucigramaJuego.crearRuta(curso, nivel))
                        "Unscramble" -> navController.navigate(RutasNav.UnscrambleGame.crearRuta(curso))
                        "Sinonimos" -> navController.navigate(RutasNav.SinonimosAntonimos.ruta)
                        "Clasifica" -> navController.navigate(RutasNav.ClasificaResiduos.ruta)
                        "Salva" -> navController.navigate(RutasNav.SalvaPlaneta.ruta)
                        "AnimalesCasa" -> navController.navigate(RutasNav.AnimalesCasa.ruta)
                        "ComidaSana" -> navController.navigate(RutasNav.ComidaSana.ruta)
                        "Mixer" -> navController.navigate(RutasNav.ColorMixer.ruta)
                        "Canvas" -> navController.navigate(RutasNav.DigitalCanvas.ruta)
                        "EscultorSombras" -> navController.navigate(RutasNav.EscultorSombras.ruta)
                        "EspejoMagico" -> navController.navigate(RutasNav.EspejoMagico.ruta)
                        "PintoresFamosos" -> navController.navigate(RutasNav.PintoresFamosos.ruta)
                        "JesusTimeline" -> navController.navigate(RutasNav.JesusTimeline.ruta)
                        "Pronunciation" -> navController.navigate(RutasNav.PronunciationJudge.ruta)
                    }
                }
            )
        }

        // --- DESTINOS DE JUEGOS ---
        composable(
            route = RutasNav.QuizJuego.ruta,
            arguments = listOf(
                navArgument("curso") { type = NavType.StringType },
                navArgument("nivel") { type = NavType.StringType }
            )
        ) {
            val curso = it.arguments?.getString("curso") ?: ""
            val nivelSeleccionado = it.arguments?.getString("nivel") ?: "Básico"
            if (authViewModel.nivel.contains("Inicial")) {
                when {
                    curso.contains("Matemática", true) || curso.contains("Matematica", true) -> QuizInicialMat(viewModel = authViewModel, curso = curso, nivel = nivelSeleccionado, onBack = { navController.popBackStack() })
                    curso.contains("Ciencia", true) -> QuizInicialCie(viewModel = authViewModel, curso = curso, nivel = nivelSeleccionado, onBack = { navController.popBackStack() })
                    else -> QuizInicialCom(viewModel = authViewModel, curso = curso, nivel = nivelSeleccionado, onBack = { navController.popBackStack() })
                }
            } else {
                QuizPrimaria(viewModel = authViewModel, curso = curso, nivel = nivelSeleccionado, onBack = { navController.popBackStack() })
            }
        }

        composable(
            route = RutasNav.MemoriaJuego.ruta,
            arguments = listOf(
                navArgument("curso") { type = NavType.StringType },
                navArgument("nivel") { type = NavType.StringType }
            )
        ) {
            val curso = it.arguments?.getString("curso") ?: ""
            val nivelSeleccionado = it.arguments?.getString("nivel") ?: "Básico"
            if (authViewModel.nivel.contains("Inicial")) {
                MemoriaInicialCom(viewModel = authViewModel, curso = curso, nivel = nivelSeleccionado, onBack = { navController.popBackStack() })
            } else {
                MemoriaPrimaria(viewModel = authViewModel, curso = curso, nivel = nivelSeleccionado, onBack = { navController.popBackStack() })
            }
        }
        
        composable(
            route = RutasNav.PupiletrasJuego.ruta,
            arguments = listOf(
                navArgument("curso") { type = NavType.StringType },
                navArgument("nivel") { type = NavType.StringType }
            )
        ) {
            val curso = it.arguments?.getString("curso") ?: ""
            val nivelSeleccionado = it.arguments?.getString("nivel") ?: "Básico"
            if (authViewModel.nivel.contains("Inicial")) {
                PupiletrasInicialCom(viewModel = authViewModel, curso = curso, onBack = { navController.popBackStack() })
            } else {
                PupiletrasPrimaria(viewModel = authViewModel, curso = curso, nivel = nivelSeleccionado, onBack = { navController.popBackStack() })
            }
        }
        
        composable(
            route = RutasNav.AdivinaNumeroJuego.ruta,
            arguments = listOf(
                navArgument("curso") { type = NavType.StringType },
                navArgument("nivel") { type = NavType.StringType }
            )
        ) {
            val curso = it.arguments?.getString("curso") ?: ""
            val nivelSeleccionado = it.arguments?.getString("nivel") ?: "Básico"
            if (authViewModel.nivel.contains("Inicial")) {
                AdivinaInicial(viewModel = authViewModel, curso = curso, nivel = nivelSeleccionado, onBack = { navController.popBackStack() })
            } else {
                AdivinaPrimaria(viewModel = authViewModel, curso = curso, nivel = nivelSeleccionado, onBack = { navController.popBackStack() })
            }
        }
        
        composable(RutasNav.CompletarJuego.ruta) {
            if (authViewModel.nivel.contains("Inicial")) {
                CompletarInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
            } else {
                CompletarPrimaria(viewModel = authViewModel, onBack = { navController.popBackStack() })
            }
        }
        
        composable(RutasNav.LaberintoMatematica.ruta) {
            if (authViewModel.nivel.contains("Inicial")) {
                LaberintoInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
            } else {
                LaberintoPrimaria(viewModel = authViewModel, onBack = { navController.popBackStack() })
            }
        }

        composable(RutasNav.AjedrezJuego.ruta) {
            AjedrezUI(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.SudokuJuego.ruta) {
            SudokuJuegoUI(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.BuscaminasMath.ruta) {
            BuscaminasMathUI(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(
            route = RutasNav.CrucigramaJuego.ruta,
            arguments = listOf(navArgument("curso") { type = NavType.StringType })
        ) {
            val curso = it.arguments?.getString("curso") ?: ""
            CrucigramaJuegoUI(viewModel = authViewModel, curso = curso, onBack = { navController.popBackStack() })
        }

        composable(
            route = RutasNav.UnscrambleGame.ruta,
            arguments = listOf(navArgument("curso") { type = NavType.StringType })
        ) {
            val curso = it.arguments?.getString("curso") ?: ""
            UnscrambleGameUI(viewModel = authViewModel, curso = curso,onBack = { navController.popBackStack() })
        }

        composable(RutasNav.SinonimosAntonimos.ruta) {
            SinonimosAntonimosUI(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.RimasJuego.ruta) {
            RetoVisualUI(viewModel = authViewModel, tipoReto = "Rimas", onBack = { navController.popBackStack() })
        }

        composable(RutasNav.VeoVeoJuego.ruta) {
            RetoVisualUI(viewModel = authViewModel, tipoReto = "VeoVeo", onBack = { navController.popBackStack() })
        }

        composable(RutasNav.SonidosJuego.ruta) {
            RetoVisualUI(viewModel = authViewModel, tipoReto = "Sonidos", onBack = { navController.popBackStack() })
        }

        composable(RutasNav.MochilaJuego.ruta) {
            RetoVisualUI(viewModel = authViewModel, tipoReto = "Mochila", onBack = { navController.popBackStack() })
        }

        composable(RutasNav.ClasificaResiduos.ruta) {
            ClasificaInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.SalvaPlaneta.ruta) {
            SalvaInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.AnimalesCasa.ruta) {
            AnimalesInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.ComidaSana.ruta) {
            ComidaSanaInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.ColorMixer.ruta) {
            MixerInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.DigitalCanvas.ruta) {
            CanvasInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.EscultorSombras.ruta) {
            EscultorInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.EspejoMagico.ruta) {
            EspejoInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.PintoresFamosos.ruta) {
            PintoresInicial(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.JesusTimeline.ruta) {
            JesusTimelineUI(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }

        composable(RutasNav.PronunciationJudge.ruta) {
            PronunciationJudgeUI(viewModel = authViewModel, onBack = { navController.popBackStack() })
        }
    }
}
