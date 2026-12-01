/**
 * **Responsable:** [INTEGRANTE B - Detalle y Lógica de combate]
 *
 * **Propósito:** Renderiza la ficha completa y desplazable del Pokémon seleccionado a partir del
 * `pokemonId` recibido desde `NavGraph`; cierra el flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Qué va aquí:**
 * - Composable `DetalleScreen(pokemonId: String, onBack: () -> Unit)` conectado a `DetalleViewModel`
 *   y manejando los tres estados de `EstadoGui` (`Cargando`, `Exito`, `Error` con botón de reintento).
 * - Ficha desplazable (`Column` con `verticalScroll` o `LazyColumn`) con: barra superior y regreso,
 *   visor de imágenes con Coil 3 (`AsyncImage`) y selector de variantes de sprites (normal/shiny/artwork),
 *   tipos, altura y peso ya convertidos (m y kg), barras de estadísticas base y sección de efectividad
 *   por tipo (debilidades, resistencias e inmunidades).
 */
package com.example.pokedex.gui.detalle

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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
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
import coil3.compose.AsyncImage
import com.example.pokedex.datos.modelo.PokemonSpritesDto
import com.example.pokedex.datos.repositorio.EfectividadTipos
import com.example.pokedex.datos.repositorio.EstadisticaUi
import com.example.pokedex.datos.repositorio.PokemonDetalleCompleto
import com.example.pokedex.gui.compartido.EstadoGui

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreen(
    pokemonId: String,
    onBack: () -> Unit,
    viewModel: DetalleViewModel = viewModel()
) {
    LaunchedEffect(pokemonId) {
        viewModel.cargarPokemon(pokemonId)
    }

    val estado = viewModel.estado
    val varianteSeleccionada = viewModel.varianteSeleccionada
    var mostrarDialogoVariantes by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    val titulo = if (estado is EstadoGui.Exito) {
                        "#${estado.datos.id} ${estado.datos.nombre}" // offset 251
                    } else {
                        "Detalle del Pokémon"
                    }
                    Text(text = titulo)
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("← Volver")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (estado) {
                is EstadoGui.Cargando -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Cargando ficha del Pokémon...")
                    }
                }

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
}

@Composable
private fun ContenidoDetallePokemon(
    pokemon: PokemonDetalleCompleto,
    varianteActual: VarianteImagen,
    onAbrirVariantes: () -> Unit
) {
    val urlImagen = obtenerUrlPorVariante(pokemon.sprites, varianteActual)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Sección de Imagen y botón Ver variantes
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (!urlImagen.isNullOrBlank()) {
                    AsyncImage(
                        model = urlImagen,
                        contentDescription = "Imagen de ${pokemon.nombre} (${varianteActual.etiqueta})",
                        modifier = Modifier.size(160.dp)
                    )
                } else {
                    Box(
                        modifier = Modifier.size(160.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Imagen no disponible")
                    }
                }

                Text(
                    text = "Variante: ${varianteActual.etiqueta}",
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(onClick = onAbrirVariantes) {
                    Text("Ver variantes")
                }
            }
        }

        // Sección de Datos generales
        SeccionCard(titulo = "Datos generales") {
            FilaDato("Nombre", pokemon.nombre)
            FilaDato("Número de Pokédex", "#${pokemon.id}")
            FilaDato("Altura", "${pokemon.alturaMetros} m")
            FilaDato("Peso", "${pokemon.pesoKilogramos} kg")

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Tipos",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(top = 4.dp)
            ) {
                pokemon.tipos.forEach { tipo ->
                    SuggestionChip(
                        onClick = {},
                        label = { Text(tipo) }
                    )
                }
            }
        }

        // Sección de Efectividad por tipo
        SeccionEfectividad(efectividad = pokemon.efectividad)

        // Sección de Estadísticas base
        SeccionEstadisticas(estadisticas = pokemon.estadisticas)
    }
}

@Composable
private fun SeccionCard(
    titulo: String,
    contenido: @Composable () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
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
        Text(text = etiqueta, style = MaterialTheme.typography.bodyMedium)
        Text(
            text = valor,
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
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = stat.nombre, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            text = stat.valor.toString(),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { (stat.valor / 255f).coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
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
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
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

