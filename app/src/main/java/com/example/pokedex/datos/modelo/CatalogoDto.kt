/**
 * **Responsable:** [INTEGRANTE A - Flujo de entrada y Catálogo]
 *
 * **Propósito:** Define los modelos de datos (DTOs) que representan la respuesta JSON del listado de
 * Pokémon de 3ra Generación devuelta por `CatalogoApiService` hacia `CatalogoRepositorio` dentro del
 * flujo `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Qué va aquí:**
 * - Clases `data class` anotadas con `@Serializable` (Kotlinx Serialization) para mapear la respuesta
 *   del endpoint `pokemon/?limit=135&offset=251` (por ejemplo, `CatalogoRespuestaDto` con `results` y
 *   `PokemonItemDto` con `name` y `url`).
 * - Propiedades calculadas o funciones auxiliares para extraer el número de Pokédex (#252 Treecko a
 *   #386 Deoxys) y armar la URL de la miniatura a partir de la `url` recibida.
 */
package com.example.pokedex.datos.modelo

//data class CatalogoDto()
