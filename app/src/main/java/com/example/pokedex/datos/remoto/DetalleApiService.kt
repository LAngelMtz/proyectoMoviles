/**
 * **Responsable:** [INTEGRANTE B - Detalle y Lógica de combate]
 *
 * **Propósito:** Interfaz de Retrofit que define los endpoints de PokéAPI necesarios para consultar
 * el detalle de un Pokémon y sus relaciones de combate; inicia el flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Qué va aquí:**
 * - `@GET("pokemon/{id}")` para obtener los datos principales, estadísticas, altura, peso y sprites.
 * - `@GET("pokemon-species/{id}")` (opcional/recomendado) para obtener la descripción y categoría.
 * - `@GET("type/{tipo}")` para descargar las relaciones de daño de cada tipo del Pokémon y calcular
 *   debilidades, resistencias e inmunidades.
 */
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