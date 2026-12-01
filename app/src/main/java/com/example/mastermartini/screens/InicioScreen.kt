package com.example.mastermartini.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val Chocolate = Color(0xFF38251F)
private val Crema = Color(0xFFF7F0E6)
private val Dorado = Color(0xFFD4A65C)
private val Marron = Color(0xFF8A5136)

private data class SeccionInicio(
    val titulo: String,
    val descripcion: String,
    val icono: ImageVector,
    val destino: String
)

@Composable
fun InicioScreen(onNavegar: (String) -> Unit) {

    val secciones = listOf(
        SeccionInicio(
            "Recetas",
            "Descubre preparaciones",
            Icons.Outlined.MenuBook,
            "recetas"
        ),
        SeccionInicio(
            "Videos técnicos",
            "Aprende nuevas técnicas",
            Icons.Outlined.PlayCircle,
            "videos"
        ),
        SeccionInicio(
            "Cursos",
            "Explora contenidos",
            Icons.Outlined.School,
            "cursos"
        ),
        SeccionInicio(
            "Productos",
            "Conoce el catálogo",
            Icons.Outlined.Inventory2,
            "productos"
        ),
        SeccionInicio(
            "Integraciones",
            "Consulta APIs y servicios",
            Icons.Outlined.Cloud,
            "integraciones"
        ),
        SeccionInicio(
            "Mi perfil",
            "Tus datos e intereses",
            Icons.Outlined.PersonOutline,
            "perfil"
        ),
        SeccionInicio(
            "Mi preparación",
            "Captura tus creaciones",
            Icons.Outlined.PhotoCamera,
            "camara"
        ),
        SeccionInicio(
            "Mi ubicación",
            "Consulta tu ubicación",
            Icons.Outlined.LocationOn,
            "ubicacion"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Crema)
    ) {

        // Encabezado de bienvenida
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Chocolate,
                    shape = RoundedCornerShape(
                        bottomStart = 28.dp,
                        bottomEnd = 28.dp
                    )
                )
                .padding(24.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.RestaurantMenu,
                    contentDescription = null,
                    tint = Dorado,
                    modifier = Modifier.size(30.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "MASTER MARTINI",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "¡Bienvenido!",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Inspírate, descubre recetas y explora el mundo gastronómico.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFF1E1D1)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Explora MasterMartini",
            style = MaterialTheme.typography.titleLarge,
            color = Chocolate,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Cuadrícula con los siete módulos
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(secciones) { seccion ->
                TarjetaSeccion(
                    seccion = seccion,
                    onClick = {
                        onNavegar(seccion.destino)
                    }
                )
            }
        }
    }
}

@Composable
private fun TarjetaSeccion(
    seccion: SeccionInicio,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(152.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                imageVector = seccion.icono,
                contentDescription = null,
                tint = Marron,
                modifier = Modifier.size(34.dp)
            )

            Column {
                Text(
                    text = seccion.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Chocolate
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = seccion.descripcion,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF78665B)
                )
            }
        }
    }
}
