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
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokedex.gui.detalle.DetalleScreen
import com.example.pokedex.gui.acerca.AcercaDeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {
        composable("inicio") {
            InicioScreen(
                onExplorar = { navController.navigate("catalogo") },
                onAcercaDe = { navController.navigate("acerca_de") }
            )
        }

        composable("catalogo") {
            CatalogoScreen(
                onVolver = { navController.popBackStack() },
                onSeleccionar = { id -> navController.navigate("detalle/$id") }
            )
        }

        composable(
            route = "detalle/{pokemonId}",
            arguments = listOf(navArgument("pokemonId") {
                type = NavType.StringType
                defaultValue = "252"
            })
        ) { backStackEntry ->
            val pokemonId = backStackEntry.arguments?.getString("pokemonId") ?: "252"
            DetalleScreen(pokemonId, onBack = { navController.popBackStack() })
        }

        composable("acerca_de") {
            AcercaDeScreen(onBack = { navController.popBackStack() })
        }
    }
}
