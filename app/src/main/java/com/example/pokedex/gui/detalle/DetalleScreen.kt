/**
 * Muestra la ficha que carga el ViewModel. La cabecera blanca contiene la imagen
 * y su selector de variantes. Las secciones del panel rojo comparten el mismo
 * desplazamiento para que también quepan en pantallas pequeñas.
 */
package com.example.pokedex.gui.detalle

import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.SubcomposeAsyncImage
import com.example.pokedex.datos.modelo.PokemonSpritesDto
import com.example.pokedex.datos.repositorio.EfectividadTipos
import com.example.pokedex.datos.repositorio.EstadisticaUi
import com.example.pokedex.datos.repositorio.PokemonDetalleCompleto
import com.example.pokedex.gui.compartido.EstadoGui

@Composable
fun DetalleScreen(
    pokemonId: String,
    viewModel: DetalleViewModel = viewModel()
) {
    LaunchedEffect(pokemonId) {
        viewModel.cargarPokemon(pokemonId)
    }

    val estado = viewModel.estado
    val varianteSeleccionada = viewModel.varianteSeleccionada
    var mostrarDialogoVariantes by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        when (estado) {
            EstadoGui.Cargando -> Unit

            is EstadoGui.Error -> {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = estado.mensaje,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { viewModel.reintentar() }) {
                        Text("Reintentar")
                    }
                }
            }

            is EstadoGui.Exito -> {
                val pokemon = estado.datos

                ContenidoDetallePokemon(
                    pokemon = pokemon,
                    varianteActual = varianteSeleccionada,
                    onAbrirVariantes = { mostrarDialogoVariantes = true }
                )

                if (mostrarDialogoVariantes) {
                    DialogoVariantes(
                        sprites = pokemon.sprites,
                        varianteActual = varianteSeleccionada,
                        onSeleccionar = { nuevaVariante ->
                            viewModel.seleccionarVariante(nuevaVariante)
                            mostrarDialogoVariantes = false
                        },
                        onDismiss = { mostrarDialogoVariantes = false }
                    )
                }
            }
        }
    }
}

@Composable
private fun ContenidoDetallePokemon(
    pokemon: PokemonDetalleCompleto,
    varianteActual: VarianteImagen,
    onAbrirVariantes: () -> Unit
) {
    val urlImagen = obtenerUrlPorVariante(pokemon.sprites, varianteActual)

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.primary)
    ) {
        item {
            Column(
                modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("#${pokemon.id} ${pokemon.nombre}", style = MaterialTheme.typography.headlineMedium)
                SubcomposeAsyncImage(
                    model = urlImagen,
                    contentDescription = "Imagen de ${pokemon.nombre} (${varianteActual.etiqueta})",
                    modifier = Modifier.size(144.dp),
                    error = { Box(contentAlignment = Alignment.Center) { Text("Imagen no disponible") } }
                )
                Text("Variante: ${varianteActual.etiqueta}")
                OutlinedButton(onClick = onAbrirVariantes) { Text("Ver variantes") }
            }
        }
        item {
            SeccionCard("Datos generales") {
                FilaDato("Nombre", pokemon.nombre)
                FilaDato("Número de Pokédex", "#${pokemon.id}")
                FilaDato("Altura", "${pokemon.alturaMetros} m")
                FilaDato("Peso", "${pokemon.pesoKilogramos} kg")
            }
        }
        item { SeccionCard("Tipos") { Text(pokemon.tipos.joinToString(", ")) } }
        item { SeccionEfectividad(pokemon.efectividad) }
        item { SeccionEstadisticas(pokemon.estadisticas) }
    }
}

@Composable
private fun SeccionCard(
    titulo: String,
    contenido: @Composable () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            contenido()
        }
    }
}

@Composable
private fun FilaDato(etiqueta: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = etiqueta, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
        Text(
            text = valor,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun SeccionEfectividad(efectividad: EfectividadTipos) {
    SeccionCard(titulo = "Efectividad por tipo") {
        BloqueEfectividad("Debilidades (x2, x4)", efectividad.debilidades)
        BloqueEfectividad("Fortalezas (supereficaz contra)", efectividad.fortalezas)
        BloqueEfectividad("Resistencias (x0.5, x0.25)", efectividad.resistencias)
        BloqueEfectividad("Inmunidades o daño nulo (x0)", efectividad.inmunidades)
    }
}

@Composable
private fun BloqueEfectividad(titulo: String, elementos: List<String>) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = if (elementos.isEmpty()) "Ninguna" else elementos.joinToString(", "),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

@Composable
private fun SeccionEstadisticas(estadisticas: List<EstadisticaUi>) {
    SeccionCard(titulo = "Estadísticas base") {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            estadisticas.forEach { stat ->
                FilaDato(stat.nombre, stat.valor.toString())
            }
        }
    }
}

@Composable
private fun DialogoVariantes(
    sprites: PokemonSpritesDto,
    varianteActual: VarianteImagen,
    onSeleccionar: (VarianteImagen) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Seleccionar variante") },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                VarianteImagen.entries.forEach { variante ->
                    val disponible = !obtenerUrlPorVariante(sprites, variante).isNullOrBlank()
                    val esActual = variante == varianteActual
                    val textoBoton = when {
                        !disponible -> "${variante.etiqueta} (No disponible)"
                        esActual -> "${variante.etiqueta} (Actual)"
                        else -> variante.etiqueta
                    }

                    OutlinedButton(
                        onClick = { onSeleccionar(variante) },
                        enabled = disponible,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(textoBoton)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Cerrar")
            }
        }
    )
}

private fun obtenerUrlPorVariante(
    sprites: PokemonSpritesDto,
    variante: VarianteImagen
): String? = when (variante) {
    VarianteImagen.PREDETERMINADA -> sprites.predeterminada
    VarianteImagen.HEMBRA -> sprites.hembra
    VarianteImagen.SHINY -> sprites.shiny
    VarianteImagen.HEMBRA_SHINY -> sprites.hembraShiny
}
