package com.example.mastermartini.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.Curso
import com.example.mastermartini.data.cursosEjemplo

private val ChocolateCursos = Color(0xFF38251F)
private val CremaCursos = Color(0xFFF7F0E6)
private val MarronCursos = Color(0xFF8A5136)
private val DoradoCursos = Color(0xFFD4A65C)

@Composable
fun CursosScreen(
    onVolver: () -> Unit
) {
    var busqueda by rememberSaveable {
        mutableStateOf("")
    }

    var cursoSeleccionadoId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    val cursoSeleccionado = cursosEjemplo.find {
        it.id == cursoSeleccionadoId
    }

    val cursosFiltrados = cursosEjemplo.filter { curso ->
        curso.titulo.contains(busqueda, ignoreCase = true) ||
                curso.categoria.contains(busqueda, ignoreCase = true) ||
                curso.nivel.contains(busqueda, ignoreCase = true)
    }

    // El botón físico de Android vuelve al catálogo
    // cuando estamos viendo el detalle de un curso.
    BackHandler(enabled = cursoSeleccionado != null) {
        cursoSeleccionadoId = null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaCursos)
    ) {

        // Encabezado
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    ChocolateCursos,
                    RoundedCornerShape(
                        bottomStart = 28.dp,
                        bottomEnd = 28.dp
                    )
                )
                .padding(20.dp)
        ) {
            TextButton(
                onClick = {
                    if (cursoSeleccionado != null) {
                        cursoSeleccionadoId = null
                    } else {
                        onVolver()
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.Outlined.ArrowBack,
                    contentDescription = null,
                    tint = DoradoCursos
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = if (cursoSeleccionado == null)
                        "Volver"
                    else
                        "Volver a cursos",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (cursoSeleccionado == null)
                    "Cursos"
                else
                    cursoSeleccionado.titulo,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (cursoSeleccionado == null)
                    "Aprende nuevas técnicas gastronómicas."
                else
                    "${cursoSeleccionado.categoria} • ${cursoSeleccionado.nivel}",
                color = Color(0xFFF1E1D1)
            )
        }

        if (cursoSeleccionado == null) {

            // Catálogo de cursos
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                Spacer(modifier = Modifier.height(18.dp))

                OutlinedTextField(
                    value = busqueda,
                    onValueChange = { busqueda = it },
                    label = { Text("Buscar cursos") },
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
                        focusedBorderColor = MarronCursos,
                        focusedLabelColor = MarronCursos,
                        cursorColor = MarronCursos
                    )
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Cursos disponibles",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = ChocolateCursos
                    )

                    Text(
                        text = "${cursosFiltrados.size} cursos",
                        style = MaterialTheme.typography.bodySmall,
                        color = MarronCursos
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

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
                        items = cursosFiltrados,
                        key = { it.id }
                    ) { curso ->
                        TarjetaCurso(
                            curso = curso,
                            onClick = {
                                cursoSeleccionadoId = curso.id
                            }
                        )
                    }

                    if (cursosFiltrados.isEmpty()) {
                        item {
                            Text(
                                text = "No se encontraron cursos.",
                                color = MarronCursos,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }

        } else {

            // Detalle del curso
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 16.dp,
                    bottom = 24.dp
                ),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Schedule,
                                    contentDescription = null,
                                    tint = MarronCursos
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                Text(
                                    text = "Duración: ${cursoSeleccionado.duracion}",
                                    color = MarronCursos,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = cursoSeleccionado.descripcion,
                                color = ChocolateCursos
                            )
                        }
                    }
                }

                item {
                    Text(
                        text = "Contenido del curso",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = ChocolateCursos
                    )
                }

                items(
                    items = cursoSeleccionado.contenidos
                ) { contenido ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircleOutline,
                                contentDescription = null,
                                tint = MarronCursos
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Text(
                                text = contenido,
                                color = ChocolateCursos
                            )
                        }
                    }
                }

                item {
                    Text(
                        text = "Contenido informativo de demostración. No corresponde a una inscripción ni certificación oficial.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF78665B),
                        modifier = Modifier.padding(
                            horizontal = 8.dp,
                            vertical = 12.dp
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun TarjetaCurso(
    curso: Curso,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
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
                            CremaCursos,
                            RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.School,
                        contentDescription = null,
                        tint = MarronCursos,
                        modifier = Modifier.size(30.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = curso.titulo,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = ChocolateCursos
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "${curso.categoria} • ${curso.nivel}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MarronCursos
                    )
                }
            }

            Text(
                text = curso.descripcion,
                color = Color(0xFF66574F)
            )

            HorizontalDivider(
                color = CremaCursos
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = MarronCursos,
                    modifier = Modifier.size(18.dp)
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = curso.duracion,
                    color = MarronCursos,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MarronCursos
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Ver contenido")
            }
        }
    }
}

