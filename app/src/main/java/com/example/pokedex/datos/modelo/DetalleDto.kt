/**
 * **Responsable:** [INTEGRANTE B - Detalle y Lógica de combate]
 *
 * **Propósito:** Define los modelos de datos (DTOs) para deserializar la ficha completa de un Pokémon,
 * su especie y las relaciones de daño por tipo desde `DetalleApiService` hacia `DetalleRepositorio` en
 * el flujo `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Qué va aquí:**
 * - Clases `data class` anotadas con `@Serializable` (usando `@SerialName` para campos en `snake_case`)
 *   que mapeen `/pokemon/{id}`: id, nombre, altura (decímetros), peso (hectogramos), tipos, estadísticas
 *   base, habilidades y variantes de sprites (normal, shiny, artwork oficial, etc.).
 * - DTOs complementarios para `/pokemon-species/{id}` (descripción de Pokédex) y `/type/{tipo}`
 *   (`damage_relations`: `double_damage_from`, `half_damage_from`, `no_damage_from`) necesarios para
 *   calcular la efectividad por tipo.
 */
package com.example.pokedex.datos.modelo

//data class DetalleDto()
