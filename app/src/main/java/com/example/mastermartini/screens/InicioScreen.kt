package com.example.mastermartini.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun InicioScreen(onNavegar: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "MASTER MARTINI",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "¡Bienvenido!",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Descubre recetas, videos técnicos y cursos gastronómicos.",
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        BotonInicio("Recetas") {
            onNavegar("recetas")
        }

        BotonInicio("Videos técnicos") {
            onNavegar("videos")
        }

        BotonInicio("Cursos") {
            onNavegar("cursos")
        }

        BotonInicio("Productos") {
            onNavegar("productos")
        }

        BotonInicio("Mi perfil") {
            onNavegar("perfil")
        }

        BotonInicio("Mi preparación 📷") {
            onNavegar("camara")
        }

        // Segundo recurso nativo: ubicación del dispositivo
        BotonInicio("Mi ubicación 📍") {
            onNavegar("ubicacion")
        }
    }
}

@Composable
fun BotonInicio(titulo: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
    ) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
