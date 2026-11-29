/**
 * **Responsable:** [COMPARTIDO - Paso 0]
 *
 * **Propósito:** Centraliza las rutas de Navigation Compose (`inicio`, `catalogo`, `detalle/{pokemonId}`,
 * `acerca_de`) y enlaza las pantallas de ambos integrantes al final del flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Cómo usarlo (sin conflictos en Git):**
 * - **Integrante A:** Edita únicamente los bloques `composable("inicio")`, `composable("catalogo")`
 *   y `composable("acerca_de")` para reemplazar los placeholders por sus pantallas reales.
 * - **Integrante B:** Edita únicamente el bloque `composable("detalle/{pokemonId}")`. Si cambias
 *   `startDestination` temporalmente a `"detalle/252"` en tu rama para pruebas, regrésalo a `"inicio"`
 *   antes de hacer merge.
 * - No cambies los nombres de las rutas ni del parámetro `pokemonId` sin coordinarlo antes.
 */
package com.example.pokedex.gui.navegacion

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "inicio" // Integrante B puede cambiar esto temporalmente a "detalle/252" en su rama
    ) {
        composable("inicio") {
            // TODO (Integrante A): Reemplazar por InicioScreen
            Button(onClick = { navController.navigate("catalogo") }) {
                Text("Explorar Pokédex (Placeholder)")
            }
        }

        composable("catalogo") {
            // TODO (Integrante A): Reemplazar por CatalogoScreen
            Button(onClick = { navController.navigate("detalle/252") }) {
                Text("Abrir Treecko #252 (Placeholder)")
            }
        }

        composable(
            route = "detalle/{pokemonId}",
            arguments = listOf(navArgument("pokemonId") { type = NavType.StringType })
        ) { backStackEntry ->
            val pokemonId = backStackEntry.arguments?.getString("pokemonId") ?: "252"
            // TODO (Integrante B): Reemplazar por DetalleScreen(pokemonId, onBack = { navController.popBackStack() })
            Button(onClick = { navController.popBackStack() }) {
                Text("Detalle de Pokémon #$pokemonId - Regresar")
            }
        }

        composable("acerca_de") {
            // TODO (Integrante A): Reemplazar por AcercaDeScreen
            Text("Acerca de (Placeholder)")
        }
    }
}