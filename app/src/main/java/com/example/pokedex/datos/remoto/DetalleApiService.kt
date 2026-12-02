package com.example.pokedex.datos.remoto
import com.example.pokedex.datos.modelo.PokemonDetalleDto
import com.example.pokedex.datos.modelo.TipoDetalleDto
import retrofit2.http.GET
import retrofit2.http.Path

interface DetalleApiService {

    @GET("pokemon/{idONombre}/")
    suspend fun obtenerPokemon(
        @Path("idONombre") idONombre: String
    ): PokemonDetalleDto
    @GET("type/{nombreTipo}/")
    suspend fun obtenerTipo(
        @Path("nombreTipo") nombreTipo: String
    ): TipoDetalleDto
}