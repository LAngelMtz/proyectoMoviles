package com.example.pokedex.datos.repositorio

import com.example.pokedex.datos.modelo.PokemonDetalleDto
import com.example.pokedex.datos.modelo.PokemonSpritesDto
import com.example.pokedex.datos.modelo.TipoDetalleDto
import com.example.pokedex.datos.remoto.DetalleApiService
import com.example.pokedex.datos.remoto.PokeCliente


data class PokemonDetalleCompleto(
    val id: Int,
    val nombre: String,
    val alturaMetros: Double,
    val pesoKilogramos: Double,
    val tipos: List<String>,
    val sprites: PokemonSpritesDto,
    val estadisticas: List<EstadisticaUi>,
    val efectividad: EfectividadTipos
)

data class EstadisticaUi(
    val nombre: String,
    val valor: Int
)

data class EfectividadTipos(
    val debilidades: List<String>,
    val resistencias: List<String>,
    val inmunidades: List<String>,
    val fortalezas: List<String>
)
object DetalleRepositorio {

    private val servicio: DetalleApiService =
        PokeCliente.retrofit.create(DetalleApiService::class.java)

    private val cachePokemon = mutableMapOf<String, PokemonDetalleCompleto>()
    private val cacheTipos = mutableMapOf<String, TipoDetalleDto>()
    suspend fun obtenerDetallePokemon(idONombre: String): PokemonDetalleCompleto {
        val clave = idONombre.trim().lowercase()
        cachePokemon[clave]?.let { return it }
        val dto: PokemonDetalleDto = servicio.obtenerPokemon(clave)
        val tiposOrdenados = dto.tipos.sortedBy { it.posicion }.map { it.tipo.nombre }
        val detallesTipos = tiposOrdenados.map { nombreTipo ->
            cacheTipos.getOrPut(nombreTipo) {
                servicio.obtenerTipo(nombreTipo)
            }
        }
        val efectividad = calcularEfectividad(detallesTipos)
        val detalleCompleto = PokemonDetalleCompleto(
            id = dto.id,
            nombre = dto.nombre.replaceFirstChar { it.uppercase() },
            alturaMetros = dto.alturaDecimetros / 10.0,
            pesoKilogramos = dto.pesoHectogramos / 10.0,
            tipos = tiposOrdenados.map { traducirTipo(it) },
            sprites = dto.sprites,
            estadisticas = dto.estadisticas.map { statSlot ->
                EstadisticaUi(
                    nombre = traducirEstadistica(statSlot.estadistica.nombre),
                    valor = statSlot.valorBase
                )
            },
            efectividad = efectividad
        )

        cachePokemon[dto.id.toString()] = detalleCompleto
        cachePokemon[dto.nombre.lowercase()] = detalleCompleto

        return detalleCompleto
    }

    private fun calcularEfectividad(tiposPokemon: List<TipoDetalleDto>): EfectividadTipos {
        val multiplicadoresDefensa = mutableMapOf<String, Double>()
        val fortalezasSet = linkedSetOf<String>()

        for (tipo in tiposPokemon) {
            val rel = tipo.relacionesDanio
            rel.recibeDoble.forEach { atacante ->
                multiplicadoresDefensa[atacante.nombre] =
                    (multiplicadoresDefensa[atacante.nombre] ?: 1.0) * 2.0
            }
            rel.recibeMitad.forEach { atacante ->
                multiplicadoresDefensa[atacante.nombre] =
                    (multiplicadoresDefensa[atacante.nombre] ?: 1.0) * 0.5
            }
            rel.recibeNulo.forEach { atacante ->
                multiplicadoresDefensa[atacante.nombre] = 0.0
            }
            rel.haceDoble.forEach { defensor ->
                fortalezasSet.add(traducirTipo(defensor.nombre))
            }
        }

        val debilidades = mutableListOf<String>()
        val resistencias = mutableListOf<String>()
        val inmunidades = mutableListOf<String>()

        for ((tipoAtacante, mult) in multiplicadoresDefensa) {
            val nombreEs = traducirTipo(tipoAtacante)
            when {
                mult == 0.0 -> inmunidades.add("$nombreEs (x0)")
                mult == 4.0 -> debilidades.add("$nombreEs (x4)")
                mult == 2.0 -> debilidades.add("$nombreEs (x2)")
                mult == 0.5 -> resistencias.add("$nombreEs (x0.5)")
                mult == 0.25 -> resistencias.add("$nombreEs (x0.25)")
            }
        }

        return EfectividadTipos(
            debilidades = debilidades,
            resistencias = resistencias,
            inmunidades = inmunidades,
            fortalezas = fortalezasSet.toList()
        )
    }

    private fun traducirEstadistica(statApi: String): String = when (statApi) {
        "hp" -> "PS"
        "attack" -> "Ataque"
        "defense" -> "Defensa"
        "special-attack" -> "Ataque especial"
        "special-defense" -> "Defensa especial"
        "speed" -> "Velocidad"
        else -> statApi
    }

    private fun traducirTipo(tipoApi: String): String = when (tipoApi.lowercase()) {
        "normal" -> "Normal"
        "fire" -> "Fuego"
        "water" -> "Agua"
        "electric" -> "Eléctrico"
        "grass" -> "Planta"
        "ice" -> "Hielo"
        "fighting" -> "Lucha"
        "poison" -> "Veneno"
        "ground" -> "Tierra"
        "flying" -> "Volador"
        "psychic" -> "Psíquico"
        "bug" -> "Bicho"
        "rock" -> "Roca"
        "ghost" -> "Fantasma"
        "dragon" -> "Dragón"
        "dark" -> "Siniestro"
        "steel" -> "Acero"
        "fairy" -> "Hada"
        else -> tipoApi.replaceFirstChar { it.uppercase() }
    }
}