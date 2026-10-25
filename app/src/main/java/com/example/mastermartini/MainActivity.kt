package com.example.mastermartini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier

import com.example.mastermartini.screens.*
import com.example.mastermartini.data.productosEjemplo
import com.example.mastermartini.data.recetasEjemplo
import com.example.mastermartini.ui.theme.MasterMartiniTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MasterMartiniTheme {
                AplicacionMasterMartini()
            }
        }
    }
}

@Composable
fun AplicacionMasterMartini() {

    var pantallaActual by rememberSaveable {
        mutableStateOf("inicio")
    }

    var productoSeleccionadoId by rememberSaveable {
        mutableIntStateOf(-1)
    }

    var recetaSeleccionadaId by rememberSaveable {
        mutableIntStateOf(-1)
    }

    // Recuerda desde dónde se abrió el detalle del producto.
    var origenDetalleProducto by rememberSaveable {
        mutableStateOf("productos")
    }

    val productoSeleccionado = productosEjemplo.find {
        it.id == productoSeleccionadoId
    }

    val recetaSeleccionada = recetasEjemplo.find {
        it.id == recetaSeleccionadaId
    }

    // Control del botón Atrás de Android
    BackHandler(enabled = pantallaActual != "inicio") {
        pantallaActual = when (pantallaActual) {
            "detalle_producto" -> origenDetalleProducto
            "detalle_receta" -> "recetas"
            else -> "inicio"
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            // ANIMACIÓN DE TRANSICIÓN ENTRE PANTALLAS
            AnimatedContent(
                targetState = pantallaActual,
                modifier = Modifier.fillMaxSize(),
                transitionSpec = {
                    (
                            fadeIn(
                                animationSpec = tween(durationMillis = 300)
                            ) + slideIntoContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                animationSpec = tween(durationMillis = 300)
                            )
                            ).togetherWith(
                            fadeOut(
                                animationSpec = tween(durationMillis = 200)
                            ) + slideOutOfContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                                animationSpec = tween(durationMillis = 200)
                            )
                        )
                },
                label = "TransicionPantallas"
            ) { pantalla ->

                when (pantalla) {

                    // PANTALLA PRINCIPAL
                    "inicio" -> InicioScreen(
                        onNavegar = { destino ->
                            pantallaActual = destino
                        }
                    )

                    // CATÁLOGO DE RECETAS
                    "recetas" -> RecetasScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        },
                        onSeleccionarReceta = { id ->
                            recetaSeleccionadaId = id
                            pantallaActual = "detalle_receta"
                        }
                    )

                    // DETALLE DE RECETA
                    "detalle_receta" -> {
                        if (recetaSeleccionada != null) {
                            DetalleRecetaScreen(
                                receta = recetaSeleccionada,
                                onVolver = {
                                    pantallaActual = "recetas"
                                },
                                onVerProducto = { id ->
                                    productoSeleccionadoId = id
                                    origenDetalleProducto = "detalle_receta"
                                    pantallaActual = "detalle_producto"
                                }
                            )
                        } else {
                            LaunchedEffect(Unit) {
                                pantallaActual = "recetas"
                            }
                        }
                    }

                    // VIDEOS
                    "videos" -> VideosScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        }
                    )

                    // CURSOS
                    "cursos" -> CursosScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        }
                    )

                    // CATÁLOGO DE PRODUCTOS
                    "productos" -> ProductosScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        },
                        onSeleccionarProducto = { id ->
                            productoSeleccionadoId = id
                            origenDetalleProducto = "productos"
                            pantallaActual = "detalle_producto"
                        }
                    )

                    // CÁMARA
                    "camara" -> CamaraScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        }
                    )

                    "ubicacion" -> UbicacionScreen(
                        onVolver = { pantallaActual = "inicio" }
                    )

                    // PERFIL
                    "perfil" -> PerfilScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        }
                    )

                    // DETALLE DE PRODUCTO
                    "detalle_producto" -> {
                        if (productoSeleccionado != null) {
                            DetalleProductoScreen(
                                producto = productoSeleccionado,
                                onVolver = {
                                    pantallaActual = origenDetalleProducto
                                }
                            )
                        } else {
                            LaunchedEffect(Unit) {
                                pantallaActual = origenDetalleProducto
                            }
                        }
                    }

                    // RUTA DESCONOCIDA
                    else -> {
                        LaunchedEffect(pantalla) {
                            pantallaActual = "inicio"
                        }
                    }
                }
            }
        }
    }
}
