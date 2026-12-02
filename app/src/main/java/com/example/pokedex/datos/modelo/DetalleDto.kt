package com.example.pokedex.datos.modelo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class PokemonDetalleDto(
    @SerialName("id")
    val id: Int,
    @SerialName("name")
    val nombre: String,
    @SerialName("height")
    val alturaDecimetros: Int,
    @SerialName("weight")
    val pesoHectogramos: Int,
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

@Serializable
data class RecursoNombradoDto(
    @SerialName("name")
    val nombre: String
)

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