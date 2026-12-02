package com.example.pokedex.gui

sealed interface EstadoGui<out T> {
    data object Cargando : EstadoGui<Nothing>
    data class Exito<T>(val datos: T) : EstadoGui<T>
    data class Error(val mensaje: String) : EstadoGui<Nothing>
}