package com.example.pokedex.gui
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.navArgument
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
