/**
 * Presenta los créditos, el propósito y la versión de la Pokédex.
 * El acceso y el regreso se controlan desde las barras de AppPrincipal.
 */
package com.example.pokedex.gui.acerca

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AcercaDeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Nombre, versión y propósito de la aplicación
        SeccionAcercaCard(titulo = "Sobre la aplicación") {
            FilaInfo("Nombre", "Pokédex Hoenn (GEN III)") // Ajusta si acuerdan otro nombre
            FilaInfo("Versión", "1.0")
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Propósito",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Aplicación Android diseñada como Pokédex de la Tercera Generación " +
                        "(de Treecko #252 a Deoxys #386). Permite explorar el catálogo, buscar " +
                        "Pokémon por nombre y consultar su ficha técnica con variantes de imagen, " +
                        "datos generales, estadísticas base y efectividad por tipo.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Creadores, asignatura y grupo
        SeccionAcercaCard(titulo = "Equipo y asignatura") {
            FilaInfo("Creadores", "Luis Angel Martinez Cervantes\n" +
                    "Yael Alfonso Limon Orozco")
            FilaInfo("Asignatura", "Programación de Dispositivos Móviles")
            FilaInfo("Grupo", "283")
            FilaInfo("Institución", "UABC — Facultad de Ingeniería")
        }

        // Créditos de los datos e imágenes
        SeccionAcercaCard(titulo = "Créditos de datos e imágenes") {
            Text(
                text = "Datos, imagenes e información general",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Obtenidos mediante peticiones GET a la API pública PokéAPI (https://pokeapi.co/).",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 2.dp, bottom = 8.dp)
            )
        }
    }
}

@Composable
private fun SeccionAcercaCard(
    titulo: String,
    contenido: @Composable () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            contenido()
        }
    }
}

@Composable
private fun FilaInfo(etiqueta: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.weight(0.38f)
        )
        Text(
            text = valor,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(0.62f)
        )
    }
}
