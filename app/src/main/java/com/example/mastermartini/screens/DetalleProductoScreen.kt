package com.example.mastermartini.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.Producto

private val ChocolateDetalleProducto = Color(0xFF38251F)
private val CremaDetalleProducto = Color(0xFFF7F0E6)
private val MarronDetalleProducto = Color(0xFF8A5136)
private val DoradoDetalleProducto = Color(0xFFD4A65C)

@Composable
fun DetalleProductoScreen(
    producto: Producto,
    onVolver: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaDetalleProducto)
            .verticalScroll(rememberScrollState())
    ) {

        // Encabezado
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    ChocolateDetalleProducto,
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
                    tint = DoradoDetalleProducto
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "Volver",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = producto.nombre,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = producto.categoria,
                style = MaterialTheme.typography.titleMedium,
                color = DoradoDetalleProducto
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Marca: ${producto.marca}",
                color = Color.White
            )
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Información del producto
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Información del producto",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = ChocolateDetalleProducto
                    )

                    HorizontalDivider(
                        color = CremaDetalleProducto
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Inventory2,
                            contentDescription = null,
                            tint = MarronDetalleProducto
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Text(
                                text = "Categoría",
                                style = MaterialTheme.typography.labelMedium,
                                color = MarronDetalleProducto
                            )

                            Text(
                                text = producto.categoria,
                                color = ChocolateDetalleProducto
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.LocalOffer,
                            contentDescription = null,
                            tint = MarronDetalleProducto
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Text(
                                text = "Marca",
                                style = MaterialTheme.typography.labelMedium,
                                color = MarronDetalleProducto
                            )

                            Text(
                                text = producto.marca,
                                color = ChocolateDetalleProducto
                            )
                        }
                    }
                }
            }

            // Descripción
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Description,
                            contentDescription = null,
                            tint = MarronDetalleProducto
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = "Descripción",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = ChocolateDetalleProducto
                        )
                    }

                    Text(
                        text = producto.descripcion,
                        color = ChocolateDetalleProducto
                    )
                }
            }

            // Usos recomendados
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.RestaurantMenu,
                            contentDescription = null,
                            tint = MarronDetalleProducto
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = "Usos recomendados",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = ChocolateDetalleProducto
                        )
                    }

                    Text(
                        text = producto.usoRecomendado,
                        color = ChocolateDetalleProducto
                    )
                }
            }

            Text(
                text = "Información referencial para fines académicos.",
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

