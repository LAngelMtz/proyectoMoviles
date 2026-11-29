/**
 * **Responsable:** [INTEGRANTE A - Flujo de entrada y Catálogo]
 *
 * **Propósito:** Intermediario entre `CatalogoApiService` y `CatalogoViewModel` en el flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`; obtiene y prepara la lista de los 135 Pokémon
 * de 3ra Generación (#252 Treecko a #386 Deoxys).
 *
 * **Qué va aquí:**
 * - Instancia del servicio creada con `PokeCliente.retrofit.create(CatalogoApiService::class.java)`.
 * - Funciones `suspend` para solicitar el rango `pokemon/?limit=135&offset=251`, transformar los DTOs
 *   a modelos listos para la interfaz y manejar errores de red.
 * - Caché simple en memoria de la lista ya cargada para evitar descargas repetidas al volver del detalle.
 */
package com.example.pokedex.datos.repositorio

object CatalogoRepositorio {
}