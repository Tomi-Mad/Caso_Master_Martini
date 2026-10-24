package com.example.mastermartini.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mastermartini.viewmodel.PerfilViewModel

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.core.tween

@Composable
fun PerfilScreen(
    onVolver: () -> Unit,
    perfilViewModel: PerfilViewModel = viewModel()
) {
    val perfil by perfilViewModel.perfil.collectAsState()
    val errores by perfilViewModel.errores.collectAsState()
    val mensaje by perfilViewModel.mensaje.collectAsState()
    val cargando by perfilViewModel.cargando.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = onVolver) {
            Text("← Volver")
        }

        Text(
            text = "Mi perfil gastronómico",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Completa tus datos para personalizar tu experiencia."
        )

        if (cargando) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth()
            )
        }

        OutlinedTextField(
            value = perfil.nombre,
            onValueChange = perfilViewModel::actualizarNombre,
            label = { Text("Nombre completo") },
            modifier = Modifier.fillMaxWidth(),
            enabled = !cargando,
            singleLine = true,
            isError = errores.nombre != null,
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = null)
            },
            supportingText = {
                errores.nombre?.let { Text(it) }
            },
            trailingIcon = {
                if (errores.nombre != null) {
                    Icon(
                        Icons.Default.Error,
                        contentDescription = "Error en nombre"
                    )
                }
            }
        )

        OutlinedTextField(
            value = perfil.correo,
            onValueChange = perfilViewModel::actualizarCorreo,
            label = { Text("Correo electrónico") },
            modifier = Modifier.fillMaxWidth(),
            enabled = !cargando,
            singleLine = true,
            isError = errores.correo != null,
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = null)
            },
            supportingText = {
                errores.correo?.let { Text(it) }
            },
            trailingIcon = {
                if (errores.correo != null) {
                    Icon(
                        Icons.Default.Error,
                        contentDescription = "Error en correo"
                    )
                }
            }
        )

        SelectorPerfil(
            titulo = "Tipo de negocio",
            valor = perfil.tipoNegocio,
            opciones = listOf(
                "Panadería",
                "Pastelería",
                "Cafetería",
                "Heladería",
                "Restaurante",
                "Otro"
            ),
            error = errores.tipoNegocio,
            onSeleccionar = perfilViewModel::actualizarTipoNegocio
        )

        SelectorPerfil(
            titulo = "Interés gastronómico",
            valor = perfil.interes,
            opciones = listOf(
                "Chocolatería",
                "Pastelería",
                "Panadería",
                "Gelatería",
                "Food Service"
            ),
            error = errores.interes,
            onSeleccionar = perfilViewModel::actualizarInteres
        )

        Button(
            onClick = perfilViewModel::guardarPerfil,
            modifier = Modifier.fillMaxWidth(),
            enabled = !cargando
        ) {
            Text("Guardar perfil")
        }


        AnimatedVisibility(
            visible = mensaje.isNotBlank(),
            enter = fadeIn(
                animationSpec = tween(400)
            ) + expandVertically(
                animationSpec = tween(400)
            ),
            exit = fadeOut(
                animationSpec = tween(250)
            ) + shrinkVertically(
                animationSpec = tween(250)
            )
        ) {
            val guardado = mensaje == "Perfil guardado correctamente"

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (guardado) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.errorContainer
                    }
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = if (guardado) {
                            Icons.Default.CheckCircle
                        } else {
                            Icons.Default.Error
                        },
                        contentDescription = null,
                        tint = if (guardado) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onErrorContainer
                        }
                    )

                    Text(
                        text = mensaje,
                        color = if (guardado) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onErrorContainer
                        }
                    )
                }
            }
        }

        Text(
            text = "Utiliza datos ficticios para esta demostración.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
@Composable
private fun SelectorPerfil(
    titulo: String,
    valor: String,
    opciones: List<String>,
    error: String?,
    onSeleccionar: (String) -> Unit
) {
    var expandido by remember {
        mutableStateOf(false)
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.titleSmall
        )

        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedButton(
                onClick = { expandido = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = if (error != null) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
            ) {
                Text(
                    text = valor.ifBlank {
                        "Seleccionar opción ▼"
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            DropdownMenu(
                expanded = expandido,
                onDismissRequest = {
                    expandido = false
                }
            ) {
                opciones.forEach { opcion ->
                    DropdownMenuItem(
                        text = {
                            Text(opcion)
                        },
                        onClick = {
                            onSeleccionar(opcion)
                            expandido = false
                        }
                    )
                }
            }
        }

        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
