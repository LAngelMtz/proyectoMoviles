/**
 * **Responsable:** [INTEGRANTE A - Flujo de entrada y Catálogo]
 *
 * **Propósito:** Administra el estado reactivo y el filtrado del catálogo de 3ra Generación; consume
 * `CatalogoRepositorio` y expone los datos listos a `CatalogoScreen` en el flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Qué va aquí:**
 * - Heredar de `ViewModel()` y exponer `StateFlow<EstadoGui<...>>` con la lista de Pokémon (#252–#386).
 * - Persistencia del estado de búsqueda (texto ingresado por nombre o número) para que no se pierda
 *   al rotar la pantalla ni al navegar hacia `DetalleScreen` y regresar.
 * - Funciones públicas dentro de `viewModelScope` para cargar/reintentar el catálogo y actualizar
 *   el filtro de búsqueda en tiempo real.
 */
package com.example.pokedex.gui.catalogo

class CatalogoViewModel {
}