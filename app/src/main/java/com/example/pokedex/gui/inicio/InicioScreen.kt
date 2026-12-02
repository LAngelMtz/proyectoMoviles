/**
 * Presenta la Pokédex de Hoenn. Cada botón avisa al grafo de navegación
 * qué pantalla eligió el usuario.
 */
package com.example.pokedex.gui.inicio

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InicioScreen(onExplorar: () -> Unit, onAcercaDe: () -> Unit) {
    Scaffold { margen ->
        Column(
            modifier = Modifier.fillMaxSize().padding(margen)
                .verticalScroll(rememberScrollState()).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
        ) {
            Text("Pokédex Hoenn", style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary)
            Text("Explora los 135 Pokémon de tercera generación, de Treecko a Deoxys. Toca un Pokémon para conocer sus tipos y estadísticas.")
            Button(onClick = onExplorar) { Text("Explorar Pokédex") }
            OutlinedButton(onClick = onAcercaDe) { Text("Acerca de") }
        }
    }
}
