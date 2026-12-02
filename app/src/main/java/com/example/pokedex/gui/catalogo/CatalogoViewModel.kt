/**
 * Carga el catálogo al entrar y conserva la lista completa y la búsqueda
 * mientras la pantalla está en la pila. La función filtrarPorNombre busca coincidencias en memoria.
 */
package com.example.pokedex.gui.catalogo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.datos.modelo.PokemonItemDto
import com.example.pokedex.datos.repositorio.CatalogoRepositorio
import com.example.pokedex.gui.compartido.EstadoGui
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException

class CatalogoViewModel : ViewModel() {
    var estado: EstadoGui<List<PokemonItemDto>> by mutableStateOf(EstadoGui.Cargando)
        private set

    var busqueda by mutableStateOf("")
        private set

    init {
        cargarCatalogo()
    }

    fun cargarCatalogo() {
        estado = EstadoGui.Cargando
        viewModelScope.launch {
            estado = try {
                EstadoGui.Exito(CatalogoRepositorio.obtenerCatalogo())
            } catch (e: IOException) {
                EstadoGui.Error("No se pudo conectar con PokéAPI. Revisa tu conexión.")
            } catch (e: HttpException) {
                EstadoGui.Error("PokéAPI respondió con el error ${e.code()}.")
            } catch (e: SerializationException) {
                EstadoGui.Error("No se pudo leer el catálogo recibido.")
            }
        }
    }

    fun cambiarBusqueda(texto: String) {
        busqueda = texto
    }
}

internal fun filtrarPorNombre(lista: List<PokemonItemDto>, busqueda: String): List<PokemonItemDto> {
    return lista.filter { it.name.contains(busqueda.trim(), ignoreCase = true) }
}
