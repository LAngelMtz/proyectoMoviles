/**
 * Comprueba la búsqueda y el número de cada fila con un catálogo de prueba.
 * Usa 135 registros para colocar a Deoxys fuera de la primera pantalla.
 */
package com.example.pokedex

import com.example.pokedex.datos.modelo.PokemonItemDto
import com.example.pokedex.gui.catalogo.filtrarPorNombre
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogoTest {
    private val catalogo = (252..386).map { id ->
        val nombre = when (id) {
            252 -> "treecko"
            386 -> "deoxys-normal"
            else -> "ejemplo-$id"
        }
        PokemonItemDto(nombre, "https://pokeapi.co/api/v2/pokemon/$id/")
    }

    @Test
    fun encuentraDeoxysAunqueEsteAlFinal() {
        val resultado = filtrarPorNombre(catalogo, "dEoX")
        assertEquals(386, resultado.single().id)
    }

    @Test
    fun limpiarRestauraLos135PokemonEnOrden() {
        assertTrue(filtrarPorNombre(catalogo, "zzz").isEmpty())
        assertEquals(catalogo, filtrarPorNombre(catalogo, ""))
        assertEquals(252, filtrarPorNombre(catalogo, "Tree").single().id)
    }
}
