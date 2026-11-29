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

interface DetalleApiService {
}