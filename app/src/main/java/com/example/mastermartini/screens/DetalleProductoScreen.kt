package com.example.mastermartini.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.Producto

@Composable
fun DetalleProductoScreen(
    producto: Producto,
    onVolver: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Button(onClick = onVolver) {
            Text("← Volver a productos")
        }

        Text(
            text = producto.nombre,
            style = MaterialTheme.typography.headlineMedium
        )

        HorizontalDivider()

        Text(
            text = "Marca",
            style = MaterialTheme.typography.titleMedium
        )

        Text(producto.marca)

        Text(
            text = "Categoría",
            style = MaterialTheme.typography.titleMedium
        )

        Text(producto.categoria)

        HorizontalDivider()

        Text(
            text = "Descripción",
            style = MaterialTheme.typography.titleLarge
        )

        Text(producto.descripcion)

        HorizontalDivider()

        Text(
            text = "Usos recomendados",
            style = MaterialTheme.typography.titleLarge
        )

        Text(producto.usoRecomendado)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Información referencial para fines académicos.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
