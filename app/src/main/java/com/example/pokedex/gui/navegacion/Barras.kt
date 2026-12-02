/**
 * BarraApp muestra el título, la flecha de regreso y el acceso a los créditos.
 * BottomBar permite volver a Inicio o al Catálogo. Los botones avisan a
 * AppPrincipal, que se encarga de cambiar la pila de navegación.
 */
package com.example.pokedex.gui.navegacion

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.example.pokedex.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraApp(
    titulo: String,
    mostrarVolver: Boolean,
    onVolver: () -> Unit,
    onAcerca: () -> Unit
) {
    CenterAlignedTopAppBar(
        title = { Text(titulo) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        navigationIcon = {
            if (mostrarVolver) {
                IconButton(onClick = onVolver) {
                    Icon(painterResource(R.drawable.flecha_volver), contentDescription = "Volver")
                }
            }
        },
        actions = {
            TextButton(onClick = onAcerca) { Text("Acerca de", color = MaterialTheme.colorScheme.onPrimary) }
        }
    )
}

@Composable
fun BottomBar(
    ruta: String?,
    onVolverAlCatalogo: () -> Unit,
    onIrAInicio: () -> Unit
) {
    val colores = NavigationBarItemDefaults.colors(
        indicatorColor = MaterialTheme.colorScheme.onPrimary,
        selectedIconColor = MaterialTheme.colorScheme.primary,
        unselectedIconColor = MaterialTheme.colorScheme.onPrimary
    )
    NavigationBar(containerColor = MaterialTheme.colorScheme.primary) {
        NavigationBarItem(
            colors = colores,
            selected = ruta == Rutas.Inicio,
            onClick = onIrAInicio,
            icon = { Text("Inicio") }
        )
        NavigationBarItem(
            colors = colores,
            selected = ruta == Rutas.Catalogo || ruta == Rutas.Detalle,
            onClick = onVolverAlCatalogo,
            icon = { Text("Catálogo") }
        )
    }
}
