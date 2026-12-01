package com.example.mastermartini.screens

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
import com.example.mastermartini.data.Receta

private val ChocolateRecetas = Color(0xFF38251F)
private val CremaRecetas = Color(0xFFF7F0E6)
private val MarronRecetas = Color(0xFF8A5136)
private val DoradoRecetas = Color(0xFFD4A65C)

@Composable
fun RecetasScreen(
    onVolver: () -> Unit,
    onSeleccionarReceta: (Int) -> Unit,
    recetas: List<Receta>,
    cargando: Boolean = false,
    error: String? = null,
    onReintentar: () -> Unit = {}
) {
    var busqueda by rememberSaveable {
        mutableStateOf("")
    }

    val recetasFiltradas = recetas.filter {
        it.nombre.contains(busqueda, ignoreCase = true) ||
                it.categoria.contains(busqueda, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaRecetas)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    ChocolateRecetas,
                    RoundedCornerShape(
                        bottomStart = 28.dp,
                        bottomEnd = 28.dp
                    )
                )
                .padding(20.dp)
        ) {
            TextButton(onClick = onVolver) {
                Icon(
                    Icons.Outlined.ArrowBack,
                    contentDescription = null,
                    tint = DoradoRecetas
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    "Volver",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Recetas",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Descubre preparaciones gastronómicas paso a paso.",
                color = Color(0xFFF1E1D1)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        OutlinedTextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            label = { Text("Buscar recetas") },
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
                focusedBorderColor = MarronRecetas,
                focusedLabelColor = MarronRecetas,
                cursorColor = MarronRecetas
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Recetas disponibles",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = ChocolateRecetas
            )

            Text(
                text = "${recetasFiltradas.size} recetas",
                style = MaterialTheme.typography.bodySmall,
                color = MarronRecetas
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        when {
            cargando -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(color = MarronRecetas)
                        Text("Cargando recetas...")
                    }
                }
            }

            error != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = error,
                            color = MarronRecetas
                        )

                        Button(
                            onClick = onReintentar,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ChocolateRecetas
                            )
                        ) {
                            Text("Reintentar")
                        }
                    }
                }
            }

            recetasFiltradas.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No se encontraron recetas.",
                        color = MarronRecetas
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        bottom = 24.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = recetasFiltradas,
                        key = { it.id }
                    ) { receta ->
                        TarjetaReceta(
                            receta = receta,
                            onClick = {
                                onSeleccionarReceta(receta.id)
                            }
                        )
                    }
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
                            CremaRecetas,
                            RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.RestaurantMenu,
                        contentDescription = null,
                        tint = MarronRecetas,
                        modifier = Modifier.size(30.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = receta.nombre,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = ChocolateRecetas
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = receta.categoria,
                        style = MaterialTheme.typography.bodySmall,
                        color = MarronRecetas
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.ChevronRight,
                    contentDescription = null,
                    tint = MarronRecetas
                )
            }

            Text(
                text = receta.descripcion,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF66574F)
            )

            HorizontalDivider(color = CremaRecetas)

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = MarronRecetas,
                    modifier = Modifier.size(18.dp)
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "${receta.tiempoMinutos} minutos",
                    style = MaterialTheme.typography.bodySmall,
                    color = MarronRecetas
                )

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Ver receta",
                    style = MaterialTheme.typography.labelLarge,
                    color = MarronRecetas,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
