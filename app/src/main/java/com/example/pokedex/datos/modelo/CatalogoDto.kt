
package com.example.pokedex.datos.modelo
import kotlinx.serialization.Serializable

@Serializable
data class CatalogoDto(val results: List<PokemonItemDto>)

@Serializable
data class PokemonItemDto(val name: String, val url: String) {
    val id: Int
        get() = url.trimEnd('/').substringAfterLast('/').toInt()
}
