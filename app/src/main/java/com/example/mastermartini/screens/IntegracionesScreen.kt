package com.example.mastermartini.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mastermartini.data.AlimentoExterno
import com.example.mastermartini.data.ProductoBackend
import com.example.mastermartini.repository.IntegracionesRepository
import kotlinx.coroutines.launch

@Composable
fun IntegracionesScreen(onVolver: () -> Unit) {
    val repository = remember { IntegracionesRepository() }
    val scope = rememberCoroutineScope()
    var busqueda by remember { mutableStateOf("") }
    var alimentos by remember { mutableStateOf<List<AlimentoExterno>>(emptyList()) }
    var productos by remember { mutableStateOf<List<ProductoBackend>>(emptyList()) }
    var mensaje by remember { mutableStateOf("Prueba una API externa y el backend Spring Boot") }
    var cargando by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Integraciones", style = MaterialTheme.typography.headlineMedium)
        Text("API externa: Open Food Facts", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            label = { Text("Buscar alimento (ej. chocolate)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Button(
            onClick = {
                scope.launch {
                    cargando = true
                    mensaje = "Consultando Open Food Facts..."
                    alimentos = emptyList()
                    try {
                        alimentos = repository.buscarAlimentos(busqueda)
                        mensaje = if (alimentos.isEmpty()) "No se encontraron resultados" else "Resultados obtenidos desde Open Food Facts"
                    } catch (e: Exception) {
                        mensaje = "No se pudo consultar la API: ${e.message ?: "Error de conexión"}"
                    } finally { cargando = false }
                }
            }, enabled = !cargando && busqueda.isNotBlank(), modifier = Modifier.fillMaxWidth()
        ) { Text("Consultar API externa") }

        Spacer(Modifier.height(12.dp))
        HorizontalDivider()
        Spacer(Modifier.height(12.dp))
        Text("Microservicio Spring Boot", style = MaterialTheme.typography.titleMedium)
        Button(
            onClick = {
                scope.launch {
                    cargando = true
                    mensaje = "Conectando con Spring Boot..."
                    productos = emptyList()
                    try {
                        productos = repository.obtenerProductosBackend()
                        mensaje = "Respuesta recibida desde el backend Spring Boot"
                    } catch (e: Exception) {
                        mensaje = "No se pudo conectar. Verifica que Spring Boot esté iniciado. ${e.message ?: ""}"
                    } finally { cargando = false }
                }
            }, enabled = !cargando, modifier = Modifier.fillMaxWidth()
        ) { Text("Consultar productos del backend") }
        if (cargando) LinearProgressIndicator(Modifier.fillMaxWidth())
        Text(mensaje, style = MaterialTheme.typography.bodyMedium)
        LazyColumn(Modifier.weight(1f), contentPadding = PaddingValues(vertical = 8.dp)) {
            items(alimentos) { item ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text(item.nombre, style = MaterialTheme.typography.titleSmall)
                        Text("Marca: ${item.marca}")
                        Text("Energía: ${item.energia} kcal/100g · Grasas: ${item.grasas} g · Azúcares: ${item.azucares} g")
                        if (item.codigo.isNotBlank()) Text("Código: ${item.codigo}")
                    }
                }
            }
            items(productos) { item ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text(item.nombre, style = MaterialTheme.typography.titleSmall)
                        Text(item.categoria)
                        Text(item.descripcion)
                    }
                }
            }
        }
        OutlinedButton(onClick = onVolver, modifier = Modifier.fillMaxWidth()) { Text("Volver") }
    }
}
