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

