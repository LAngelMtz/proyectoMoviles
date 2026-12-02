/**
 * Conecta Inicio, Catálogo, Detalle y Acerca de. Al elegir una fila, pasa su ID
 * al detalle. Volver recupera la pantalla anterior de la pila de navegación.
 */
package com.example.pokedex.gui.navegacion

import com.example.pokedex.gui.inicio.InicioScreen
import com.example.pokedex.gui.catalogo.CatalogoScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.navArgument
import com.example.pokedex.gui.detalle.DetalleScreen
import com.example.pokedex.gui.acerca.AcercaDeScreen

object Rutas {
    const val Inicio = "inicio"
    const val Catalogo = "catalogo"
    const val Detalle = "detalle/{pokemonId}"
    const val Acerca = "acerca_de"
}

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Rutas.Inicio,
        modifier = modifier
    ) {
        composable(Rutas.Inicio) {
            InicioScreen(
                onExplorar = { navController.navigate(Rutas.Catalogo) { launchSingleTop = true } },
                onAcerca = { navController.navigate(Rutas.Acerca) { launchSingleTop = true } }
            )
        }

        composable(Rutas.Catalogo) {
            CatalogoScreen(
                onSeleccionar = { id -> navController.navigate("detalle/$id") }
            )
        }

        composable(
            route = Rutas.Detalle,
            arguments = listOf(navArgument("pokemonId") {
                type = NavType.StringType
                defaultValue = "252"
            })
        ) { backStackEntry ->
            val pokemonId = backStackEntry.arguments?.getString("pokemonId") ?: "252"
            DetalleScreen(pokemonId)
        }

        composable(Rutas.Acerca) {
            AcercaDeScreen()
        }
    }
}
