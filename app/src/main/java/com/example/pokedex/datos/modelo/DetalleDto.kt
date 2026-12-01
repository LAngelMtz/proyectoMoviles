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

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// --- 1. MODELOS PARA /pokemon/{id} ---

@Serializable
data class PokemonDetalleDto(
    @SerialName("id")
    val id: Int,
    @SerialName("name")
    val nombre: String,
    @SerialName("height")
    val alturaDecimetros: Int, // PokéAPI entrega decímetros (dividir entre 10.0 para metros)
    @SerialName("weight")
    val pesoHectogramos: Int,  // PokéAPI entrega hectogramos (dividir entre 10.0 para kg)
    @SerialName("sprites")
    val sprites: PokemonSpritesDto,
    @SerialName("types")
    val tipos: List<PokemonTipoSlotDto>,
    @SerialName("stats")
    val estadisticas: List<PokemonEstadisticaSlotDto>
)

@Serializable
data class PokemonSpritesDto(
    @SerialName("front_default")
    val predeterminada: String? = null,
    @SerialName("front_female")
    val hembra: String? = null,
    @SerialName("front_shiny")
    val shiny: String? = null,
    @SerialName("front_shiny_female")
    val hembraShiny: String? = null
)

@Serializable
data class PokemonTipoSlotDto(
    @SerialName("slot")
    val posicion: Int,
    @SerialName("type")
    val tipo: RecursoNombradoDto
)

@Serializable
data class PokemonEstadisticaSlotDto(
    @SerialName("base_stat")
    val valorBase: Int,
    @SerialName("stat")
    val estadistica: RecursoNombradoDto
)

// Reutilizable para cualquier objeto {"name": "..."} de PokéAPI
@Serializable
data class RecursoNombradoDto(
    @SerialName("name")
    val nombre: String
)

// --- 2. MODELOS PARA /type/{nombre} ---

@Serializable
data class TipoDetalleDto(
    @SerialName("name")
    val nombre: String,
    @SerialName("damage_relations")
    val relacionesDanio: RelacionesDanioDto
)

@Serializable
data class RelacionesDanioDto(
    @SerialName("double_damage_from")
    val recibeDoble: List<RecursoNombradoDto>,
    @SerialName("half_damage_from")
    val recibeMitad: List<RecursoNombradoDto>,
    @SerialName("no_damage_from")
    val recibeNulo: List<RecursoNombradoDto>,
    @SerialName("double_damage_to")
    val haceDoble: List<RecursoNombradoDto>
)