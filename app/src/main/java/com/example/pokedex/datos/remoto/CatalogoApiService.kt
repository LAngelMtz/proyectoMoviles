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
