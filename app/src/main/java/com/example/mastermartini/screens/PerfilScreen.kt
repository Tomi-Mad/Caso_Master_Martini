package com.example.mastermartini.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mastermartini.viewmodel.PerfilViewModel

private val ChocolatePerfil = Color(0xFF38251F)
private val CremaPerfil = Color(0xFFF7F0E6)
private val MarronPerfil = Color(0xFF8A5136)
private val DoradoPerfil = Color(0xFFD4A65C)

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
            .background(CremaPerfil)
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    ChocolatePerfil,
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
                    tint = DoradoPerfil
                )
                Spacer(Modifier.width(6.dp))
                Text("Volver", color = Color.White)
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Mi perfil gastronómico",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Personaliza tu experiencia gastronómica.",
                color = Color(0xFFF1E1D1)
            )
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (cargando) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = MarronPerfil
                )
            }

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
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Datos personales",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = ChocolatePerfil
                    )

                    Text(
                        text = "Completa la información de tu perfil.",
                        color = Color(0xFF78665B)
                    )

                    OutlinedTextField(
                        value = perfil.nombre,
                        onValueChange = perfilViewModel::actualizarNombre,
                        label = { Text("Nombre completo") },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !cargando,
                        singleLine = true,
                        isError = errores.nombre != null,
                        shape = RoundedCornerShape(14.dp),
                        leadingIcon = {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = null
                            )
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
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MarronPerfil,
                            focusedLabelColor = MarronPerfil,
                            cursorColor = MarronPerfil
                        )
                    )

                    OutlinedTextField(
                        value = perfil.correo,
                        onValueChange = perfilViewModel::actualizarCorreo,
                        label = { Text("Correo electrónico") },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !cargando,
                        singleLine = true,
                        isError = errores.correo != null,
                        shape = RoundedCornerShape(14.dp),
                        leadingIcon = {
                            Icon(
                                Icons.Default.Email,
                                contentDescription = null
                            )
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
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MarronPerfil,
                            focusedLabelColor = MarronPerfil,
                            cursorColor = MarronPerfil
                        )
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Preferencias gastronómicas",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = ChocolatePerfil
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
                        habilitado = !cargando,
                        onSeleccionar =
                            perfilViewModel::actualizarTipoNegocio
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
                        habilitado = !cargando,
                        onSeleccionar =
                            perfilViewModel::actualizarInteres
                    )
                }
            }

            Button(
                onClick = perfilViewModel::guardarPerfil,
                modifier = Modifier.fillMaxWidth(),
                enabled = !cargando,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MarronPerfil
                )
            ) {
                Icon(
                    Icons.Outlined.Save,
                    contentDescription = null
                )
                Spacer(Modifier.width(8.dp))
                Text("Guardar perfil")
            }

            AnimatedVisibility(
                visible = mensaje.isNotBlank(),
                enter = fadeIn(tween(400)) +
                        expandVertically(tween(400)),
                exit = fadeOut(tween(250)) +
                        shrinkVertically(tween(250))
            ) {
                val guardado =
                    mensaje == "Perfil guardado correctamente"

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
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
                        horizontalArrangement =
                            Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (guardado) {
                                Icons.Default.CheckCircle
                            } else {
                                Icons.Default.Error
                            },
                            contentDescription = null,
                            tint = if (guardado) {
                                MaterialTheme.colorScheme
                                    .onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme
                                    .onErrorContainer
                            }
                        )

                        Text(
                            text = mensaje,
                            color = if (guardado) {
                                MaterialTheme.colorScheme
                                    .onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme
                                    .onErrorContainer
                            }
                        )
                    }
                }
            }

            Text(
                text = "Utiliza datos ficticios para esta demostración.",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF78665B),
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
private fun SelectorPerfil(
    titulo: String,
    valor: String,
    opciones: List<String>,
    error: String?,
    habilitado: Boolean,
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
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = ChocolatePerfil
        )

        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { expandido = true },
                modifier = Modifier.fillMaxWidth(),
                enabled = habilitado,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = if (error != null) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MarronPerfil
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
                expanded = expandido && habilitado,
                onDismissRequest = {
                    expandido = false
                }
            ) {
                opciones.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(opcion) },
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
