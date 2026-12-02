/**
 * Describe la petición GET que Retrofit envía a PokéAPI. El límite indica
 * cuántos Pokémon pedir y el desplazamiento cuántos saltar desde el principio.
 */
package com.example.pokedex.datos.remoto

import com.example.pokedex.datos.modelo.CatalogoDto
import retrofit2.http.GET
import retrofit2.http.Query

interface CatalogoApiService {
    @GET("pokemon/")
    suspend fun listarPokemon(
        @Query("limit") limite: Int,
        @Query("offset") desplazamiento: Int
    ): CatalogoDto
}
