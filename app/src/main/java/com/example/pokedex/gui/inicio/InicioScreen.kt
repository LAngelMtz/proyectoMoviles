/**
 * Dibuja la Pokédex y coloca el título y los botones sobre su pantalla gris.
 * Las medidas del recuadro son proporciones de la imagen para que los controles
 * sigan en su sitio cuando cambia el tamaño del teléfono.
 */
package com.example.pokedex.gui.inicio

import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.pokedex.R

@Composable
fun InicioScreen(onExplorar: () -> Unit, onAcerca: () -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize().background(Color(0xFFD7253F)), contentAlignment = Alignment.Center) {
        val proporcion = 433f / 767f
        val ancho = (maxHeight * proporcion).coerceAtLeast(300.dp).coerceAtMost(maxWidth)
        val alto = ancho / proporcion
        val botones = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF66BB78),
            contentColor = Color(0xFF102717)
        )

        Column(Modifier.verticalScroll(rememberScrollState())) {
            Box(Modifier.size(ancho, alto)) {
                Image(
                    painter = painterResource(R.drawable.inicio),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
                Column(
                    modifier = Modifier.offset(x = ancho * 0.10f, y = alto * 0.23f)
                        .size(ancho * 0.70f, alto * 0.33f)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom
                ) {
                    Text(
                        text = "!POkedex!",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(10.dp))
                    val tamanoBoton = Modifier.fillMaxWidth(0.72f).heightIn(min = 50.dp)
                    Button(onClick = onExplorar, modifier = tamanoBoton, colors = botones) {
                        Text("Explorar", style = MaterialTheme.typography.titleMedium)
                    }
                    Spacer(Modifier.height(4.dp))
                    Button(onClick = onAcerca, modifier = tamanoBoton, colors = botones) {
                        Text("Acerca de", style = MaterialTheme.typography.titleMedium)
                    }
                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}
