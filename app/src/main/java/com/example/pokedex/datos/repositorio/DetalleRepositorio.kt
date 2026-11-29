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

object DetalleRepositorio {
}