package com.example.mastermartini.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.Receta
import com.example.mastermartini.data.recetasEjemplo

@Composable
fun RecetasScreen(
    onVolver: () -> Unit,
    onSeleccionarReceta: (Int) -> Unit
) {

    var busqueda by rememberSaveable {
        mutableStateOf("")
    }

    val recetasFiltradas = recetasEjemplo.filter {
        it.nombre.contains(busqueda, ignoreCase = true) ||
                it.categoria.contains(busqueda, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Button(onClick = onVolver) {
            Text("← Volver")
        }

        Text(
            text = "Recetas",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Descubre preparaciones gastronómicas paso a paso."
        )

        OutlinedTextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            label = { Text("Buscar recetas") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(recetasFiltradas, key = { it.id }) { receta ->
                TarjetaReceta(
                    receta = receta,
                    onClick = {
                        onSeleccionarReceta(receta.id)
                    }
                )
            }

            if (recetasFiltradas.isEmpty()) {
                item {
                    Text("No se encontraron recetas.")
                }
            }
        }
    }
}

@Composable
fun TarjetaReceta(
    receta: Receta,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Text(
                text = receta.nombre,
                style = MaterialTheme.typography.titleLarge
            )

            Text("Categoría: ${receta.categoria}")

            Text("Tiempo: ${receta.tiempoMinutos} minutos")

            Text(receta.descripcion)

            HorizontalDivider()

            Text(
                text = "Toca para ver la receta →",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}