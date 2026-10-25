package com.example.mastermartini.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UbicacionScreen(onVolver: () -> Unit) {
    val context = LocalContext.current

    var ubicacion by remember {
        mutableStateOf<Location?>(null)
    }

    var mensaje by remember {
        mutableStateOf("Presiona el botón para consultar tu ubicación.")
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
                    proveedoresDisponibles.contains(LocationManager.GPS_PROVIDER) ->
                LocationManager.GPS_PROVIDER

            proveedoresDisponibles.contains(LocationManager.NETWORK_PROVIDER) ->
                LocationManager.NETWORK_PROVIDER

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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi ubicación") },
                navigationIcon = {
                    TextButton(onClick = onVolver) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Consulta tu ubicación actual",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "La aplicación utilizará la ubicación del dispositivo para mostrar tus coordenadas.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                enabled = !cargando,
                onClick = {
                    val permisoFino = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_FINE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED

                    val permisoAproximado = ContextCompat.checkSelfPermission(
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
                }
            ) {
                Text(
                    if (cargando) "Consultando..."
                    else "Obtener mi ubicación"
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (cargando) {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(16.dp))
            }

            Text(mensaje)

            ubicacion?.let { resultado ->
                Spacer(modifier = Modifier.height(24.dp))

                ElevatedCard(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Coordenadas obtenidas",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text("Latitud: ${resultado.latitude}")
                        Text("Longitud: ${resultado.longitude}")
                    }
                }
            }
        }
    }
}
