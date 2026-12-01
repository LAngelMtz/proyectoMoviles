/**
 * **Responsable:** [INTEGRANTE B - Detalle y Lógica de combate]
 *
 * **Propósito:** Intermediario entre `DetalleApiService` y `DetalleViewModel` en el flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`; consolida los datos del Pokémon, aplica
 * transformaciones y entrega el detalle listo para mostrar.
 *
 * **Qué va aquí:**
 * - Instancia del servicio creada con `PokeCliente.retrofit.create(DetalleApiService::class.java)`.
 * - Caché en memoria (por ejemplo, `MutableMap<String, ...>` por `pokemonId` y caché por tipo) para
 *   evitar peticiones repetidas al reabrir un Pokémon ya consultado.
 * - Lógica de negocio: conversión de unidades (altura de decímetros a metros `dm / 10.0` y peso de
 *   hectogramos a kilogramos `hg / 10.0`) y cálculo combinado de efectividad por tipo (x4, x2, x0.5,
 *   x0.25, x0) considerando Pokémon de uno o dos tipos.
 */
package com.example.pokedex.datos.repositorio

import com.example.pokedex.datos.modelo.PokemonDetalleDto
import com.example.pokedex.datos.modelo.PokemonSpritesDto
import com.example.pokedex.datos.modelo.TipoDetalleDto
import com.example.pokedex.datos.remoto.DetalleApiService
import com.example.pokedex.datos.remoto.PokeCliente

// --- MODELOS LISTOS PARA LA PANTALLA ---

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
    val debilidades: List<String>,  // Ej: "Fuego (x2)", "Roca (x4)"
    val resistencias: List<String>, // Ej: "Agua (x0.5)", "Planta (x0.25)"
    val inmunidades: List<String>,  // Ej: "Tierra (x0)"
    val fortalezas: List<String>    // Tipos contra los que hace x2
)

// --- REPOSITORIO CON CACHÉ EN MEMORIA ---

object DetalleRepositorio {

    private val servicio: DetalleApiService =
        PokeCliente.retrofit.create(DetalleApiService::class.java)

    // Guarda en memoria los Pokémon ya consultados para no repetir peticiones
    private val cachePokemon = mutableMapOf<String, PokemonDetalleCompleto>()

    // Guarda en memoria los tipos ya consultados para reutilizar sus tablas de daño
    private val cacheTipos = mutableMapOf<String, TipoDetalleDto>()

    suspend fun obtenerDetallePokemon(idONombre: String): PokemonDetalleCompleto {
        val clave = idONombre.trim().lowercase()

        // 1. Si ya está en memoria, lo devolvemos sin consultar la API
        cachePokemon[clave]?.let { return it }

        // 2. Consultar ficha base del Pokémon
        val dto: PokemonDetalleDto = servicio.obtenerPokemon(clave)

        // Ordenar tipos por slot (1 y 2)
        val tiposOrdenados = dto.tipos.sortedBy { it.posicion }.map { it.tipo.nombre }

        // 3. Consultar información de daño de cada tipo (usando caché de tipos)
        val detallesTipos = tiposOrdenados.map { nombreTipo ->
            cacheTipos.getOrPut(nombreTipo) {
                servicio.obtenerTipo(nombreTipo)
            }
        }

        // 4. Calcular efectividad combinada (1 o 2 tipos)
        val efectividad = calcularEfectividad(detallesTipos)

        // 5. Armar objeto final con unidades convertidas y nombres en español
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

        // Guardar en caché tanto por ID como por nombre
        cachePokemon[dto.id.toString()] = detalleCompleto
        cachePokemon[dto.nombre.lowercase()] = detalleCompleto

        return detalleCompleto
    }

    private fun calcularEfectividad(tiposPokemon: List<TipoDetalleDto>): EfectividadTipos {
        val multiplicadoresDefensa = mutableMapOf<String, Double>()
        val fortalezasSet = linkedSetOf<String>()

        for (tipo in tiposPokemon) {
            val rel = tipo.relacionesDanio

            // Daño recibido (se multiplican factores si el Pokémon tiene 2 tipos)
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

            // Daño ofensivo (tipos contra los que alguno de sus tipos es supereficaz)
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
                // Si mult == 1.0 (ej. x2 en un tipo y x0.5 en el otro), es neutro y no se agrega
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