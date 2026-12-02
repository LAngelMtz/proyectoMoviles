/**
 * Modela el JSON del catálogo. Cada resultado trae el nombre y la URL de la ficha.
 * El número al final de esa URL identifica al Pokémon aunque lo busquemos por nombre.
 */
package com.example.pokedex.datos.modelo

import kotlinx.serialization.Serializable

@Serializable
data class CatalogoDto(val results: List<PokemonItemDto>)

@Serializable
data class PokemonItemDto(val name: String, val url: String) {
    val id: Int
        get() = url.trimEnd('/').substringAfterLast('/').toInt()
}
