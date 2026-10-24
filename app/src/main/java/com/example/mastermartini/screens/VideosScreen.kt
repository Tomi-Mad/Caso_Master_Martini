package com.example.mastermartini.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.Video
import com.example.mastermartini.data.videosEjemplo

@Composable
fun VideosScreen(
    onVolver: () -> Unit
) {

    var busqueda by rememberSaveable {
        mutableStateOf("")
    }

    val videosFiltrados = videosEjemplo.filter {
        it.titulo.contains(busqueda, ignoreCase = true) ||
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
            text = "Videos educativos",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Explora contenidos sobre técnicas y preparaciones gastronómicas."
        )

        OutlinedTextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            label = { Text("Buscar videos") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {

            items(videosFiltrados, key = { it.id }) { video ->
                TarjetaVideo(video)
            }

            if (videosFiltrados.isEmpty()) {
                item {
                    Text("No se encontraron videos.")
                }
            }
        }
    }
}

@Composable
fun TarjetaVideo(video: Video) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Text(
                text = "▶ ${video.titulo}",
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = "Categoría: ${video.categoria}"
            )

            Text(video.descripcion)

            HorizontalDivider()

            Text(
                text = "Duración: ${video.duracion}",
                style = MaterialTheme.typography.bodySmall
            )

            Text(
                text = "Contenido de demostración",
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}
