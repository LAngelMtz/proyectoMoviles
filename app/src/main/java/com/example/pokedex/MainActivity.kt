/**
 * **Responsable:** [COMPARTIDO - Paso 0]
 *
 * **Propósito:** Punto de entrada de la aplicación Android; aplica el tema `PokedexTheme` y monta
 * el grafo de navegación (`NavGraph`) que conecta todas las pantallas de la Pokédex.
 *
 * **Cómo usarlo (sin conflictos en Git):**
 * - Este archivo ya está listo y normalmente no necesita modificaciones durante el desarrollo.
 * - Cada integrante debe conectar sus pantallas dentro de `NavGraph.kt`, no aquí.
 * - Si se requiere algún ajuste global (por ejemplo, configuración de barras del sistema), coordinar
 *   previamente antes de editarlo.
 */
package com.example.pokedex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pokedex.gui.navegacion.NavGraph
import com.example.pokedex.ui.theme.PokedexTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokedexTheme {
                NavGraph()
            }
        }
    }
}

