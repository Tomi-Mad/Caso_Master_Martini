package com.example.mastermartini

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

import androidx.core.content.ContextCompat

import com.example.mastermartini.data.Producto
import com.example.mastermartini.data.Receta
import com.example.mastermartini.data.productoDesdeJson
import com.example.mastermartini.data.recetaDesdeJson
import com.example.mastermartini.screens.*
import com.example.mastermartini.ui.theme.MasterMartiniTheme

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

import org.json.JSONArray

import java.net.HttpURLConnection
import java.net.URL

private const val URL_BACKEND = "http://10.0.2.2:8080"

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

/**
 * Realiza una solicitud GET al backend Spring Boot.
 * Devuelve la respuesta recibida en formato JSON.
 */
private suspend fun consultarBackend(ruta: String): JSONArray {

    return withContext(Dispatchers.IO) {

        val conexion = URL("$URL_BACKEND$ruta")
            .openConnection() as HttpURLConnection

        try {
            conexion.requestMethod = "GET"
            conexion.connectTimeout = 10000
            conexion.readTimeout = 10000

            conexion.setRequestProperty(
                "Accept",
                "application/json"
            )

            val codigoRespuesta = conexion.responseCode

            if (codigoRespuesta !in 200..299) {
                throw Exception(
                    "El servidor respondió con HTTP $codigoRespuesta"
                )
            }

            val respuesta = conexion.inputStream
                .bufferedReader()
                .use { it.readText() }

            JSONArray(respuesta)

        } finally {
            conexion.disconnect()
        }
    }
}

@Composable
fun AplicacionMasterMartini() {

    // Navegación.
    var pantallaActual by rememberSaveable {
        mutableStateOf("inicio")
    }

    var productoSeleccionadoId by rememberSaveable {
        mutableIntStateOf(-1)
    }

    var recetaSeleccionadaId by rememberSaveable {
        mutableIntStateOf(-1)
    }

    var origenDetalleProducto by rememberSaveable {
        mutableStateOf("productos")
    }

    // Datos recibidos desde Spring Boot.
    var productos by remember {
        mutableStateOf<List<Producto>>(emptyList())
    }

    var recetas by remember {
        mutableStateOf<List<Receta>>(emptyList())
    }

    // Estados de carga.
    var cargandoProductos by remember {
        mutableStateOf(false)
    }

    var cargandoRecetas by remember {
        mutableStateOf(false)
    }

    // Mensajes de error.
    var errorProductos by remember {
        mutableStateOf<String?>(null)
    }

    var errorRecetas by remember {
        mutableStateOf<String?>(null)
    }

    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    /**
     * Consulta los productos y las recetas del backend.
     */
    suspend fun cargarDatosDesdeBackend() {

        // CARGAR PRODUCTOS.
        cargandoProductos = true
        errorProductos = null

        try {

            val respuestaProductos =
                consultarBackend("/api/productos")

            productos = List(respuestaProductos.length()) { indice ->

                productoDesdeJson(
                    respuestaProductos.getJSONObject(indice)
                )
            }

        } catch (e: Exception) {

            errorProductos =
                "No se pudieron cargar los productos: ${e.message}"

        } finally {

            cargandoProductos = false
        }

        // CARGAR RECETAS.
        cargandoRecetas = true
        errorRecetas = null

        try {

            val respuestaRecetas =
                consultarBackend("/api/recetas")

            recetas = List(respuestaRecetas.length()) { indice ->

                recetaDesdeJson(
                    respuestaRecetas.getJSONObject(indice)
                )
            }

        } catch (e: Exception) {

            errorRecetas =
                "No se pudieron cargar las recetas: ${e.message}"

        } finally {

            cargandoRecetas = false
        }
    }

    // SOLICITUD DEL PERMISO DE RED LOCAL.
    val permisoRedLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { concedido ->

            if (concedido) {

                scope.launch {
                    cargarDatosDesdeBackend()
                }

            } else {

                errorProductos =
                    "Se necesita permiso de red local para conectar con Spring Boot."

                errorRecetas =
                    "Se necesita permiso de red local para conectar con Spring Boot."
            }
        }

    // COMPROBAR PERMISO Y CARGAR DATOS AL INICIAR.
    LaunchedEffect(Unit) {

        if (Build.VERSION.SDK_INT >= 37) {

            val permisoConcedido =
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_LOCAL_NETWORK
                ) == PackageManager.PERMISSION_GRANTED

            if (permisoConcedido) {

                cargarDatosDesdeBackend()

            } else {

                permisoRedLauncher.launch(
                    Manifest.permission.ACCESS_LOCAL_NETWORK
                )
            }

        } else {

            cargarDatosDesdeBackend()
        }
    }

    // Buscar los elementos seleccionados.
    val productoSeleccionado = productos.find {
        it.id == productoSeleccionadoId
    }

    val recetaSeleccionada = recetas.find {
        it.id == recetaSeleccionadaId
    }

    // CONTROL DEL BOTÓN ATRÁS.
    BackHandler(enabled = pantallaActual != "inicio") {

        pantallaActual = when (pantallaActual) {

            "detalle_producto" -> origenDetalleProducto

            "detalle_receta" -> "recetas"

            else -> "inicio"
        }
    }

    // ESTRUCTURA PRINCIPAL.
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            AnimatedContent(
                targetState = pantallaActual,
                modifier = Modifier.fillMaxSize(),

                transitionSpec = {

                    fadeIn(
                        animationSpec = tween(300)
                    ).togetherWith(
                        fadeOut(
                            animationSpec = tween(200)
                        )
                    )
                },

                label = "TransicionPantallas"

            ) { pantalla ->

                when (pantalla) {

                    // INICIO.
                    "inicio" -> InicioScreen(
                        onNavegar = { destino ->
                            pantallaActual = destino
                        }
                    )

                    // RECETAS.
                    "recetas" -> RecetasScreen(

                        onVolver = {
                            pantallaActual = "inicio"
                        },

                        onSeleccionarReceta = { id ->
                            recetaSeleccionadaId = id
                            pantallaActual = "detalle_receta"
                        },

                        recetas = recetas,
                        cargando = cargandoRecetas,
                        error = errorRecetas,

                        onReintentar = {
                            scope.launch {
                                cargarDatosDesdeBackend()
                            }
                        }
                    )

                    // DETALLE DE RECETA.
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

                    // VIDEOS.
                    "videos" -> VideosScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        }
                    )

                    // CURSOS.
                    "cursos" -> CursosScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        }
                    )

                    // INTEGRACIONES.
                    "integraciones" -> IntegracionesScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        }
                    )

                    // PRODUCTOS.
                    "productos" -> ProductosScreen(

                        onVolver = {
                            pantallaActual = "inicio"
                        },

                        onSeleccionarProducto = { id ->

                            productoSeleccionadoId = id
                            origenDetalleProducto = "productos"
                            pantallaActual = "detalle_producto"
                        },

                        productos = productos,
                        cargando = cargandoProductos,
                        error = errorProductos,

                        onReintentar = {
                            scope.launch {
                                cargarDatosDesdeBackend()
                            }
                        }
                    )

                    // CÁMARA.
                    "camara" -> CamaraScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        }
                    )

                    // UBICACIÓN.
                    "ubicacion" -> UbicacionScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        }
                    )

                    // PERFIL.
                    "perfil" -> PerfilScreen(
                        onVolver = {
                            pantallaActual = "inicio"
                        }
                    )

                    // DETALLE DE PRODUCTO.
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

                    // PANTALLA DESCONOCIDA.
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
