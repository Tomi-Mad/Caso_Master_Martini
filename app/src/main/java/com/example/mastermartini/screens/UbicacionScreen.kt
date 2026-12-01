package com.example.mastermartini.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

private val ChocolateUbicacion = Color(0xFF38251F)
private val CremaUbicacion = Color(0xFFF7F0E6)
private val MarronUbicacion = Color(0xFF8A5136)
private val DoradoUbicacion = Color(0xFFD4A65C)

@Composable
fun UbicacionScreen(
    onVolver: () -> Unit
) {
    val context = LocalContext.current

    var ubicacion by remember {
        mutableStateOf<Location?>(null)
    }

    var mensaje by remember {
        mutableStateOf(
            "Presiona el botón para consultar tu ubicación."
        )
    }

    var cargando by remember {
        mutableStateOf(false)
    }

    fun consultarUbicacion() {
        val permisoFino = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val permisoAproximado = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (!permisoFino && !permisoAproximado) {
            mensaje = "Se necesita permiso para consultar la ubicación."
            return
        }

        val locationManager = context.getSystemService(
            Context.LOCATION_SERVICE
        ) as LocationManager

        val proveedores = listOf(
            LocationManager.GPS_PROVIDER,
            LocationManager.NETWORK_PROVIDER
        )

        val proveedoresDisponibles = proveedores.filter {
            locationManager.isProviderEnabled(it)
        }

        if (proveedoresDisponibles.isEmpty()) {
            mensaje = "Activa la ubicación del dispositivo e inténtalo nuevamente."
            cargando = false
            return
        }

        val proveedor = when {
            permisoFino &&
                    proveedoresDisponibles.contains(
                        LocationManager.GPS_PROVIDER
                    ) -> LocationManager.GPS_PROVIDER

            proveedoresDisponibles.contains(
                LocationManager.NETWORK_PROVIDER
            ) -> LocationManager.NETWORK_PROVIDER

            else -> {
                mensaje = "No hay un proveedor compatible disponible."
                cargando = false
                return
            }
        }

        cargando = true
        mensaje = "Consultando ubicación..."

        try {
            locationManager.getCurrentLocation(
                proveedor,
                null,
                context.mainExecutor
            ) { resultado ->
                cargando = false

                if (resultado != null) {
                    ubicacion = resultado
                    mensaje = "Ubicación obtenida correctamente."
                } else {
                    mensaje = "No fue posible obtener la ubicación. Inténtalo nuevamente."
                }
            }
        } catch (e: SecurityException) {
            cargando = false
            mensaje = "No se cuenta con permiso para acceder a la ubicación."
        } catch (e: Exception) {
            cargando = false
            mensaje = "Ocurrió un error al consultar la ubicación."
        }
    }

    val solicitarPermisos = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permisos ->
        val autorizado = permisos.values.any { it }

        if (autorizado) {
            consultarUbicacion()
        } else {
            mensaje = "Permiso denegado. Puedes habilitarlo desde los ajustes."
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaUbicacion)
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    ChocolateUbicacion,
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
                    tint = DoradoUbicacion
                )

                Spacer(Modifier.width(6.dp))

                Text(
                    text = "Volver",
                    color = Color.White
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null,
                    tint = DoradoUbicacion,
                    modifier = Modifier.size(36.dp)
                )

                Spacer(Modifier.width(12.dp))

                Column {
                    Text(
                        text = "Mi ubicación",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Text(
                        text = "Consulta las coordenadas de tu dispositivo.",
                        color = Color(0xFFF1E1D1)
                    )
                }
            }
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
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
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .background(
                                CremaUbicacion,
                                RoundedCornerShape(45.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.LocationOn,
                            contentDescription = null,
                            tint = MarronUbicacion,
                            modifier = Modifier.size(46.dp)
                        )
                    }

                    Text(
                        text = "Consulta tu ubicación actual",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = ChocolateUbicacion,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "La aplicación utilizará los servicios de ubicación del dispositivo para mostrar tu latitud y longitud.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF78665B),
                        textAlign = TextAlign.Center
                    )

                    Button(
                        enabled = !cargando,
                        onClick = {
                            val permisoFino =
                                ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.ACCESS_FINE_LOCATION
                                ) == PackageManager.PERMISSION_GRANTED

                            val permisoAproximado =
                                ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.ACCESS_COARSE_LOCATION
                                ) == PackageManager.PERMISSION_GRANTED

                            if (permisoFino || permisoAproximado) {
                                consultarUbicacion()
                            } else {
                                solicitarPermisos.launch(
                                    arrayOf(
                                        Manifest.permission.ACCESS_FINE_LOCATION,
                                        Manifest.permission.ACCESS_COARSE_LOCATION
                                    )
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MarronUbicacion
                        )
                    ) {
                        Icon(
                            Icons.Outlined.MyLocation,
                            contentDescription = null
                        )

                        Spacer(Modifier.width(8.dp))

                        Text(
                            if (cargando) {
                                "Consultando..."
                            } else {
                                "Obtener mi ubicación"
                            }
                        )
                    }

                    if (cargando) {
                        CircularProgressIndicator(
                            color = MarronUbicacion
                        )
                    }

                    Text(
                        text = mensaje,
                        color = ChocolateUbicacion,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            ubicacion?.let { resultado ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "Coordenadas obtenidas",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = ChocolateUbicacion
                        )

                        HorizontalDivider(color = CremaUbicacion)

                        Text(
                            text = "LATITUD",
                            style = MaterialTheme.typography.labelMedium,
                            color = MarronUbicacion
                        )

                        Text(
                            text = "${resultado.latitude}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = ChocolateUbicacion
                        )

                        Text(
                            text = "LONGITUD",
                            style = MaterialTheme.typography.labelMedium,
                            color = MarronUbicacion
                        )

                        Text(
                            text = "${resultado.longitude}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = ChocolateUbicacion
                        )
                    }
                }
            }

            Text(
                text = "La precisión depende de los permisos y de los servicios de ubicación disponibles en el dispositivo.",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF78665B),
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}
