/**
 * MainActivity abre la Pokédex. AppPrincipal comparte un NavController entre
 * las dos barras y el grafo. La ruta actual indica el título y la pestaña activa.
 */
package com.example.pokedex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.pokedex.gui.navegacion.BarraApp
import com.example.pokedex.gui.navegacion.BottomBar
import com.example.pokedex.gui.navegacion.NavGraph
import com.example.pokedex.gui.navegacion.Rutas
import com.example.pokedex.ui.theme.PokedexTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokedexTheme { AppPrincipal() }
        }
    }
}

@Composable
fun AppPrincipal() {
    val navController = rememberNavController()
    val entrada by navController.currentBackStackEntryAsState()
    val ruta = entrada?.destination?.route

    val titulo = when (ruta) {
        Rutas.Inicio -> "Inicio"
        Rutas.Catalogo -> "Catálogo"
        Rutas.Detalle -> "Detalle"
        Rutas.Acerca -> "Acerca de"
        else -> "Pokédex"
    }
    val mostrarBarras = ruta != null && ruta != Rutas.Inicio
    val mostrarVolver = navController.previousBackStackEntry != null

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            if (mostrarBarras) {
                BarraApp(
                    titulo = titulo,
                    mostrarVolver = mostrarVolver,
                    onVolver = { navController.popBackStack() },
                    onAcerca = {
                        navController.navigate(Rutas.Acerca) { launchSingleTop = true }
                    }
                )
            }
        },
        bottomBar = {
            if (mostrarBarras) {
                BottomBar(
                    ruta = ruta,
                    onVolverAlCatalogo = {
                        if (ruta != Rutas.Catalogo && !navController.popBackStack(Rutas.Catalogo, false)) {
                            navController.navigate(Rutas.Catalogo) {
                                popUpTo(Rutas.Inicio)
                                launchSingleTop = true
                            }
                        }
                    },
                    onIrAInicio = { navController.popBackStack(Rutas.Inicio, false) }
                )
            }
        }
    ) { innerPadding ->
        val espacio = if (mostrarBarras) Modifier.padding(innerPadding).consumeWindowInsets(innerPadding) else Modifier
        NavGraph(navController, espacio)
    }
}
