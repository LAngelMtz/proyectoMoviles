/**
 * **Responsable:** [COMPARTIDO - Paso 0]
 *
 * **Propósito:** Define los estados genéricos de interfaz (`Cargando`, `Exito<T>` y `Error`) usados
 * para comunicar la capa `ViewModel` con la capa `Pantalla` dentro del flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Cómo usarlo (sin conflictos en Git):**
 * - Tanto `CatalogoViewModel` (Integrante A) como `DetalleViewModel` (Integrante B) deben exponer
 *   un `StateFlow<EstadoGui<TuModelo>>` usando estos tres estados.
 * - En las pantallas de Compose, evalúa el estado con `when (estado)` para renderizar carga, datos
 *   o error con opción de reintento.
 * - No agregues estados específicos de una sola pantalla aquí; mantenlo genérico para evitar conflictos
 *   al mezclar ramas.
 */
package com.example.pokedex.gui.compartido

sealed interface EstadoGui<out T> {
    data object Cargando : EstadoGui<Nothing>
    data class Exito<T>(val datos: T) : EstadoGui<T>
    data class Error(val mensaje: String) : EstadoGui<Nothing>
}