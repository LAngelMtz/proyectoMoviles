/**
 * **Responsable:** [COMPARTIDO - Paso 0]
 *
 * **Propósito:** Provee la instancia compartida de Retrofit (`PokeCliente.retrofit`) configurada con
 * OkHttp, Kotlinx Serialization (`ignoreUnknownKeys = true`) y la URL base de PokéAPI
 * (`https://pokeapi.co/api/v2/`). Es la base de la capa `ApiService` en el flujo
 * `ApiService -> Repositorio -> ViewModel -> Pantalla`.
 *
 * **Cómo usarlo (sin conflictos en Git):**
 * - No agregues endpoints directamente aquí; cada integrante define su propia interfaz
 *   (`CatalogoApiService` o `DetalleApiService`).
 * - Para crear tu servicio en el repositorio, usa `PokeCliente.retrofit.create(TuApiService::class.java)`.
 * - Evita modificar `OkHttpClient`, `Json` o `baseUrl` sin acordarlo previamente en pareja.
 */
package com.example.pokedex.datos.remoto

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object PokeCliente {
    private val motorHttp = OkHttpClient.Builder().build()

    private val json = Json {
        ignoreUnknownKeys = true
    }

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://pokeapi.co/api/v2/")
        .client(motorHttp)
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType())
        )
        .build()
}