package com.example.mastermartini.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.Video
import com.example.mastermartini.data.videosEjemplo

private val ChocolateVideos = Color(0xFF38251F)
private val CremaVideos = Color(0xFFF7F0E6)
private val MarronVideos = Color(0xFF8A5136)
private val DoradoVideos = Color(0xFFD4A65C)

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
            .background(CremaVideos)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    ChocolateVideos,
                    RoundedCornerShape(
                        bottomStart = 28.dp,
                        bottomEnd = 28.dp
                    )
                )
                .padding(20.dp)
        ) {
            TextButton(onClick = onVolver) {
                Icon(
                    imageVector = Icons.Outlined.ArrowBack,
                    contentDescription = null,
                    tint = DoradoVideos
                )

                Spacer(Modifier.width(6.dp))

                Text(
                    text = "Volver",
                    color = Color.White
                )
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Videos técnicos",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Explora técnicas y preparaciones gastronómicas.",
                color = Color(0xFFF1E1D1)
            )
        }

        Spacer(Modifier.height(18.dp))

        OutlinedTextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            label = { Text("Buscar videos") },
            leadingIcon = {
                Icon(
                    Icons.Outlined.Search,
                    contentDescription = null
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MarronVideos,
                focusedLabelColor = MarronVideos,
                cursorColor = MarronVideos
            )
        )

        Spacer(Modifier.height(18.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Biblioteca de videos",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = ChocolateVideos
            )

            Text(
                text = "${videosFiltrados.size} videos",
                style = MaterialTheme.typography.bodySmall,
                color = MarronVideos
            )
        }

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                bottom = 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = videosFiltrados,
                key = { it.id }
            ) { video ->
                TarjetaVideo(video = video)
            }

            if (videosFiltrados.isEmpty()) {
                item {
                    Text(
                        text = "No se encontraron videos.",
                        color = MarronVideos,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun TarjetaVideo(video: Video) {
    val context = LocalContext.current

    val urlValida = video.urlVideo.startsWith(
        "https://www.youtube.com/watch?v="
    ) || video.urlVideo.startsWith(
        "https://youtu.be/"
    ) || video.urlVideo.startsWith(
        "https://www.youtube.com/shorts/"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(
                            CremaVideos,
                            RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.PlayCircle,
                        contentDescription = null,
                        tint = MarronVideos,
                        modifier = Modifier.size(34.dp)
                    )
                }

                Spacer(Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = video.titulo,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = ChocolateVideos
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        text = video.categoria,
                        style = MaterialTheme.typography.bodySmall,
                        color = MarronVideos
                    )
                }
            }

            Text(
                text = video.descripcion,
                color = Color(0xFF66574F),
                style = MaterialTheme.typography.bodyMedium
            )

            HorizontalDivider(color = CremaVideos)

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = MarronVideos,
                    modifier = Modifier.size(18.dp)
                )

                Spacer(Modifier.width(6.dp))

                Text(
                    text = "Duración: ${video.duracion}",
                    color = MarronVideos,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Button(
                onClick = {
                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(video.urlVideo)
                    )

                    try {
                        context.startActivity(intent)
                    } catch (e: ActivityNotFoundException) {
                        Toast.makeText(
                            context,
                            "No hay una aplicación disponible para abrir el video.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = urlValida,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MarronVideos
                )
            ) {
                Icon(
                    imageVector = Icons.Outlined.PlayArrow,
                    contentDescription = null
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = if (urlValida) {
                        "Ver en YouTube"
                    } else {
                        "Video pendiente"
                    }
                )
            }
        }
    }
}
