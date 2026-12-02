package com.example.pokedex.gui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.datos.repositorio.DetalleRepositorio
import com.example.pokedex.datos.repositorio.PokemonDetalleCompleto
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException

enum class VarianteImagen(val etiqueta: String) {
    PREDETERMINADA("Predeterminada"),
    HEMBRA("Hembra"),
    SHINY("Shiny"),
    HEMBRA_SHINY("Hembra shiny")
}

class DetalleViewModel : ViewModel() {

    var estado: EstadoGui<PokemonDetalleCompleto> by mutableStateOf(EstadoGui.Cargando)
        private set

    var varianteSeleccionada: VarianteImagen by mutableStateOf(VarianteImagen.PREDETERMINADA)
        private set

    private var ultimoIdConsultado: String? = null

    fun cargarPokemon(idONombre: String, forzarRecarga: Boolean = false) {
        // Evita recargar innecesariamente si ya tenemos cargado ese mismo Pokémon (ej. al rotar la pantalla)
        if (!forzarRecarga && ultimoIdConsultado == idONombre && estado is EstadoGui.Exito) {
            return
        }

        ultimoIdConsultado = idONombre
        varianteSeleccionada = VarianteImagen.PREDETERMINADA

        viewModelScope.launch {
            estado = EstadoGui.Cargando
            estado = try {
                val detalle = DetalleRepositorio.obtenerDetallePokemon(idONombre)
                EstadoGui.Exito(detalle)
            } catch (e: IOException) {
                EstadoGui.Error("No hay conexión a internet. Verifica tu red e intenta de nuevo.")
            } catch (e: HttpException) {
                if (e.code() == 404) {
                    EstadoGui.Error("El Pokémon solicitado no existe (Error 404).")
                } else {
                    EstadoGui.Error("Error del servidor (Código ${e.code()}).")
                }
            } catch (e: SerializationException) {
                EstadoGui.Error("No se pudo interpretar la respuesta del servidor.")
            } catch (e: Exception) {
                EstadoGui.Error("Ocurrió un error inesperado: ${e.localizedMessage ?: "desconocido"}")
            }
        }
    }

    fun reintentar() {
        ultimoIdConsultado?.let { id ->
            cargarPokemon(id, forzarRecarga = true)
        }
    }

    fun seleccionarVariante(variante: VarianteImagen) {
        varianteSeleccionada = variante
    }
}