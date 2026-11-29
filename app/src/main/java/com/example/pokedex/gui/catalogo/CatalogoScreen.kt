/**
 * **Responsable:** [INTEGRANTE A - Flujo de entrada y Catálogo]
 *
 * **Propósito:** Pantalla del listado buscable de los 135 Pokémon de 3ra Generación (#252 Treecko a
 * #386 Deoxys); corresponde a la capa `Pantalla` en el flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Qué va aquí:**
 * - Composable `CatalogoScreen` que observa el estado de `CatalogoViewModel` y recibe callbacks de
 *   navegación (`onPokemonClick: (String) -> Unit`, `onAcercaDeClick: () -> Unit`, etc.).
 * - Campo de búsqueda enlazado al ViewModel y lista/cuadrícula (`LazyColumn` o `LazyVerticalGrid`)
 *   con número, nombre y sprite de cada Pokémon (cargado con Coil 3).
 * - Renderizado de todos los casos de `EstadoGui`: carga, lista filtrada (incluyendo estado vacío)
 *   y error con botón de reintento.
 */
package com.example.pokedex.gui.catalogo

