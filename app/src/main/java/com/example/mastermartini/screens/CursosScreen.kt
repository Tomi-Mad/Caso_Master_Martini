package com.example.mastermartini.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.Curso
import com.example.mastermartini.data.cursosEjemplo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CursosScreen(
    onVolver: () -> Unit
) {
    var busqueda by remember { mutableStateOf("") }
    var cursoSeleccionado by remember { mutableStateOf<Curso?>(null) }

    val cursosFiltrados = cursosEjemplo.filter { curso ->
        curso.titulo.contains(busqueda, ignoreCase = true) ||
                curso.categoria.contains(busqueda, ignoreCase = true) ||
                curso.nivel.contains(busqueda, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (cursoSeleccionado == null) "Cursos"
                        else "Detalle del curso"
                    )
                },
                navigationIcon = {
                    TextButton(
                        onClick = {
                            if (cursoSeleccionado != null) {
                                cursoSeleccionado = null
                            } else {
                                onVolver()
                            }
                        }
                    ) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { paddingValues ->

        if (cursoSeleccionado == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                Text(
                    text = "Aprende nuevas técnicas gastronómicas",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Explora nuestros cursos de demostración y descubre los temas de cada uno.",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = busqueda,
                    onValueChange = { busqueda = it },
                    label = { Text("Buscar cursos") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                if (cursosFiltrados.isEmpty()) {
                    Text("No se encontraron cursos.")
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = cursosFiltrados,
                            key = { it.id }
                        ) { curso ->
                            Card(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Text(
                                        text = curso.titulo,
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = "${curso.categoria} • ${curso.nivel}"
                                    )

                                    Text(
                                        text = "Duración: ${curso.duracion}"
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = curso.descripcion
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Button(
                                        onClick = {
                                            cursoSeleccionado = curso
                                        }
                                    ) {
                                        Text("Ver contenido")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            val curso = cursoSeleccionado!!

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = curso.titulo,
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("${curso.categoria} • ${curso.nivel}")
                    Text("Duración: ${curso.duracion}")

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(curso.descripcion)

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Contenido del curso",
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                items(
                    items = curso.contenidos
                ) { contenido ->
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = contenido,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Contenido informativo de demostración. No corresponde a una inscripción ni certificación oficial.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

