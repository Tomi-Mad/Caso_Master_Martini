package com.example.mastermartini.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.Receta
import com.example.mastermartini.data.productosEjemplo

private val ChocolateDetalle = Color(0xFF38251F)
private val CremaDetalle = Color(0xFFF7F0E6)
private val MarronDetalle = Color(0xFF8A5136)
private val DoradoDetalle = Color(0xFFD4A65C)

@Composable
fun DetalleRecetaScreen(
    receta: Receta,
    onVolver: () -> Unit,
    onVerProducto: (Int) -> Unit
) {
    val context = LocalContext.current

    val productoRelacionado = productosEjemplo.find {
        it.id == receta.productoRelacionadoId
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaDetalle)
            .verticalScroll(rememberScrollState())
    ) {

        // Encabezado
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    ChocolateDetalle,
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
                    tint = DoradoDetalle
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    "Volver a recetas",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = receta.nombre,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = receta.categoria,
                color = DoradoDetalle,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "${receta.tiempoMinutos} minutos",
                    color = Color.White
                )
            }
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Descripción
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(
                    text = receta.descripcion,
                    modifier = Modifier.padding(20.dp),
                    color = ChocolateDetalle
                )
            }

            // Ingredientes
            Card(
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
                            Icons.Outlined.ShoppingBasket,
                            contentDescription = null,
                            tint = MarronDetalle
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "Ingredientes",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = ChocolateDetalle
                        )
                    }

                    receta.ingredientes.forEach { ingrediente ->
                        Row(
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                Icons.Outlined.CheckCircleOutline,
                                contentDescription = null,
                                tint = MarronDetalle,
                                modifier = Modifier.size(20.dp)
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                text = ingrediente,
                                color = ChocolateDetalle
                            )
                        }
                    }
                }
            }

            // Preparación
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Outlined.MenuBook,
                            contentDescription = null,
                            tint = MarronDetalle
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "Preparación",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = ChocolateDetalle
                        )
                    }

                    receta.instrucciones.forEachIndexed { index, paso ->
                        Row(
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .background(
                                        CremaDetalle,
                                        RoundedCornerShape(10.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${index + 1}",
                                    color = MarronDetalle,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Text(
                                text = paso,
                                modifier = Modifier.weight(1f),
                                color = ChocolateDetalle
                            )
                        }
                    }
                }
            }

            // Compartir receta
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Compartir preparación",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = ChocolateDetalle
                    )

                    Text(
                        text = "Comparte los ingredientes y pasos de esta receta.",
                        color = ChocolateDetalle
                    )

                    Button(
                        onClick = {
                            val textoCompartir = buildString {
                                appendLine("MasterMartini")
                                appendLine()
                                appendLine("Receta: ${receta.nombre}")
                                appendLine("Categoría: ${receta.categoria}")
                                appendLine(
                                    "Tiempo estimado: ${receta.tiempoMinutos} minutos"
                                )
                                appendLine()
                                appendLine(receta.descripcion)
                                appendLine()
                                appendLine("Ingredientes:")

                                receta.ingredientes.forEach { ingrediente ->
                                    appendLine("• $ingrediente")
                                }

                                appendLine()
                                appendLine("Preparación:")

                                receta.instrucciones.forEachIndexed { index, paso ->
                                    appendLine("${index + 1}. $paso")
                                }

                                appendLine()
                                appendLine(
                                    "Receta de demostración para fines académicos."
                                )
                            }

                            val intentCompartir = Intent(
                                Intent.ACTION_SEND
                            ).apply {
                                type = "text/plain"
                                putExtra(
                                    Intent.EXTRA_TEXT,
                                    textoCompartir
                                )
                            }

                            try {
                                context.startActivity(
                                    Intent.createChooser(
                                        intentCompartir,
                                        "Compartir receta con..."
                                    )
                                )
                            } catch (e: ActivityNotFoundException) {
                                Toast.makeText(
                                    context,
                                    "No hay aplicaciones disponibles para compartir",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MarronDetalle
                        )
                    ) {
                        Icon(
                            Icons.Outlined.Share,
                            contentDescription = null
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text("Compartir receta")
                    }
                }
            }

            // Producto relacionado
            if (productoRelacionado != null) {
                Card(
                    onClick = {
                        onVerProducto(productoRelacionado.id)
                    },
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Producto relacionado",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = ChocolateDetalle
                        )

                        Text(
                            text = productoRelacionado.nombre,
                            style = MaterialTheme.typography.titleMedium,
                            color = MarronDetalle
                        )

                        Text(
                            text = productoRelacionado.descripcion,
                            color = ChocolateDetalle
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Ver producto",
                                fontWeight = FontWeight.Bold,
                                color = MarronDetalle
                            )

                            Icon(
                                Icons.Outlined.ChevronRight,
                                contentDescription = null,
                                tint = MarronDetalle
                            )
                        }
                    }
                }
            }

            Text(
                text = "Receta de demostración para fines académicos. No es una receta oficial de Master Martini.",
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
