/**
 * **Responsable:** [INTEGRANTE B - Detalle y Lógica de combate]
 *
 * **Propósito:** Gestiona el estado de la ficha del Pokémon seleccionado; solicita los datos a
 * `DetalleRepositorio` y los expone a `DetalleScreen` en el flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Qué va aquí:**
 * - Heredar de `ViewModel()` y exponer `StateFlow<EstadoGui<...>>` con la ficha consolidada (datos
 *   generales, unidades convertidas a m/kg, estadísticas base, variantes de sprites y efectividad por tipo).
 * - Estado de UI para la variante de sprite seleccionada (normal, shiny, artwork oficial, etc.) para
 *   conservar la selección durante cambios de configuración.
 * - Función `cargarDetalle(pokemonId: String)` ejecutada en `viewModelScope` con soporte para reintentar
 *   si ocurre un error de red.
 */
package com.example.pokedex.gui.detalle

class DetalleViewModel {
}