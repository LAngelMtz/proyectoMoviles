/**
 * Reúne los colores provisionales de la Pokédex. Las pantallas usan los colores
 * de MaterialTheme para que la apariencia se pueda cambiar desde aquí.
 */
package com.example.pokedex.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val coloresPokedex = lightColorScheme(
    primary = Color(0xFFA42130),
    onPrimary = Color.White,
    secondary = Color(0xFF7F3139),
    background = Color.White,
    surface = Color.White,
    surfaceContainerHighest = Color(0xFFFFF1F1),
    onSurface = Color(0xFF251C1D)
)

@Composable
fun PokedexTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = coloresPokedex, typography = Typography, content = content)
}
