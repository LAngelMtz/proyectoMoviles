/**
 * Muestra la búsqueda y el resultado de la consulta en una sola lista.
 * Cada fila envía su número de Pokédex al grafo cuando el usuario la toca.
 */
package com.example.pokedex.gui.catalogo

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pokedex.gui.compartido.EstadoGui

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogoScreen(
    onVolver: () -> Unit,
    onSeleccionar: (Int) -> Unit,
    modelo: CatalogoViewModel = viewModel()
) {
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Catálogo") },
            navigationIcon = { TextButton(onClick = onVolver) { Text("← Volver") } }
        )
    }) { margen ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(margen).imePadding(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                OutlinedTextField(
                    value = modelo.busqueda,
                    onValueChange = modelo::cambiarBusqueda,
                    label = { Text("Buscar por nombre") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                        if (modelo.busqueda.isNotEmpty()) {
                            TextButton(onClick = { modelo.cambiarBusqueda("") }) { Text("Limpiar") }
                        }
                    }
                )
            }
            when (val estado = modelo.estado) {
                EstadoGui.Cargando -> item { CircularProgressIndicator() }
                is EstadoGui.Error -> item {
                    Column {
                        Text(estado.mensaje)
                        Button(onClick = modelo::cargarCatalogo) { Text("Reintentar") }
                    }
                }
                is EstadoGui.Exito -> {
                    val resultados = filtrarPorNombre(estado.datos, modelo.busqueda)
                    if (estado.datos.isEmpty()) {
                        item { Text("El catálogo está vacío.") }
                    } else if (resultados.isEmpty()) {
                        item { Text("No se encontraron Pokémon") }
                    }
                    items(resultados, key = { it.id }) { pokemon ->
                        ListItem(
                            headlineContent = { Text(pokemon.name.replaceFirstChar { it.uppercase() }) },
                            leadingContent = { Text("#${pokemon.id}", color = MaterialTheme.colorScheme.primary) },
                            modifier = Modifier.clickable { onSeleccionar(pokemon.id) }
                        )
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}
