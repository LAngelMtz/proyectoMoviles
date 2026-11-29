/**
 * **Responsable:** [INTEGRANTE A - Flujo de entrada y Catálogo]
 *
 * **Propósito:** Interfaz de Retrofit que declara las peticiones HTTP para obtener el catálogo de
 * 3ra Generación desde PokéAPI; es el primer paso del flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Qué va aquí:**
 * - Función `suspend` anotada con `@GET` para consultar el rango de Hoenn (`pokemon/?limit=135&offset=251`),
 *   por ejemplo `@GET("pokemon")` con `@Query("limit") limit: Int = 135` y `@Query("offset") offset: Int = 251`,
 *   retornando el DTO definido en `CatalogoDto.kt`.
 */
package com.example.pokedex.datos.remoto

interface CatalogoApiService {
}