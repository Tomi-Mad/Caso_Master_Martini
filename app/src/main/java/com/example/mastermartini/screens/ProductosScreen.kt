package com.example.mastermartini.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.Producto
import com.example.mastermartini.data.productosEjemplo
import androidx.compose.foundation.clickable

@Composable
fun ProductosScreen(
    onVolver: () -> Unit,
    onSeleccionarProducto: (Int) -> Unit
) {

    var busqueda by rememberSaveable {
        mutableStateOf("")
    }

    val productosFiltrados = productosEjemplo.filter {
        it.nombre.contains(busqueda, ignoreCase = true) ||
                it.categoria.contains(busqueda, ignoreCase = true) ||
                it.marca.contains(busqueda, ignoreCase = true)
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
            text = "Productos",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Explora los insumos gastronómicos de Master Martini."
        )

        OutlinedTextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            label = { Text("Buscar productos") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(productosFiltrados, key = { it.id }) { producto ->
                TarjetaProducto(
                    producto = producto,
                    onClick = {
                        onSeleccionarProducto(producto.id)
                    }
                )
            }


            if (productosFiltrados.isEmpty()) {
                item {
                    Text("No se encontraron productos.")
                }
            }
        }
    }
}

@Composable
fun TarjetaProducto(
    producto: Producto,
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
                text = producto.nombre,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = "Categoría: ${producto.categoria}"
            )

            Text(
                text = "Marca: ${producto.marca}"
            )

            Text(producto.descripcion)

            HorizontalDivider()

            Text(
                text = "Usos recomendados:",
                style = MaterialTheme.typography.titleMedium
            )

            Text(producto.usoRecomendado)
        }
    }
}
