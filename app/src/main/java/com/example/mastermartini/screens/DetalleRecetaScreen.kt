package com.example.mastermartini.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.Receta
import com.example.mastermartini.data.productosEjemplo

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
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = onVolver) {
            Text("← Volver a recetas")
        }

        Text(
            text = receta.nombre,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = receta.categoria,
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "Tiempo estimado: ${receta.tiempoMinutos} minutos"
        )

        Text(receta.descripcion)

        HorizontalDivider()

        Text(
            text = "Ingredientes",
            style = MaterialTheme.typography.titleLarge
        )

        receta.ingredientes.forEach { ingrediente ->
            Text("• $ingrediente")
        }

        HorizontalDivider()

        Text(
            text = "Preparación",
            style = MaterialTheme.typography.titleLarge
        )

        receta.instrucciones.forEachIndexed { index, paso ->
            Text("${index + 1}. $paso")
        }

        // NUEVA FUNCIONALIDAD: COMPARTIR RECETA
        HorizontalDivider()

        Text(
            text = "Compartir preparación",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "Comparte los ingredientes y pasos de esta receta."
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
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("↗ Compartir receta")
        }

        // PRODUCTO RELACIONADO
        if (productoRelacionado != null) {
            HorizontalDivider()

            Text(
                text = "Producto relacionado",
                style = MaterialTheme.typography.titleLarge
            )

            Card(
                onClick = {
                    onVerProducto(productoRelacionado.id)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = productoRelacionado.nombre,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(productoRelacionado.descripcion)

                    Text("Toca para ver el producto →")
                }
            }
        }

        HorizontalDivider()

        Text(
            text = "Receta de demostración para fines académicos. No es una receta oficial de Master Martini.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}

