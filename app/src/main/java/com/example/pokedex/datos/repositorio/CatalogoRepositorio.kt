/**
 * Pide los nombres y las URL de los 135 Pokémon de tercera generación.
 * Saltar los primeros 251 registros permite empezar en Treecko (#252).
 */
package com.example.pokedex.datos.repositorio

import com.example.pokedex.datos.modelo.PokemonItemDto
import com.example.pokedex.datos.remoto.CatalogoApiService
import com.example.pokedex.datos.remoto.PokeCliente

object CatalogoRepositorio {
    private val servicio = PokeCliente.retrofit.create(CatalogoApiService::class.java)

    suspend fun obtenerCatalogo(): List<PokemonItemDto> {
        return servicio.listarPokemon(limite = 135, desplazamiento = 251).results
    }
}
