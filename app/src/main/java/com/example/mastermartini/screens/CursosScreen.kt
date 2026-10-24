
package com.example.mastermartini.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CursosScreen(onVolver: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Button(onClick = onVolver) {
            Text("← Volver")
        }

        Text(
            text = "Cursos",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Aquí encontrarás cursos de especialidad gastronómica.")
    }
}
