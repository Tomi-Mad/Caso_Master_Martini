package com.example.mastermartini.screens

import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

private val ChocolateCamara = Color(0xFF38251F)
private val CremaCamara = Color(0xFFF7F0E6)
private val MarronCamara = Color(0xFF8A5136)
private val DoradoCamara = Color(0xFFD4A65C)

@Composable
fun CamaraScreen(
    onVolver: () -> Unit
) {
    var fotografia by remember {
        mutableStateOf<Bitmap?>(null)
    }

    val launcherCamara = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            fotografia = bitmap
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaCamara)
            .verticalScroll(rememberScrollState())
    ) {

        // Encabezado
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    ChocolateCamara,
                    RoundedCornerShape(
                        bottomStart = 28.dp,
                        bottomEnd = 28.dp
                    )
                )
                .padding(20.dp)
        ) {
            TextButton(onClick = onVolver) {
                Icon(
                    imageVector = Icons.Outlined.ArrowBack,
                    contentDescription = null,
                    tint = DoradoCamara
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "Volver",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.CameraAlt,
                    contentDescription = null,
                    tint = DoradoCamara,
                    modifier = Modifier.size(36.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = "Mi preparación",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Captura tus creaciones gastronómicas.",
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
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    if (fotografia == null) {

                        Box(
                            modifier = Modifier
                                .size(90.dp)
                                .background(
                                    CremaCamara,
                                    RoundedCornerShape(45.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CameraAlt,
                                contentDescription = null,
                                tint = MarronCamara,
                                modifier = Modifier.size(46.dp)
                            )
                        }

                        Text(
                            text = "Tu próxima creación comienza aquí",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = ChocolateCamara,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "Todavía no has tomado ninguna fotografía.",
                            color = Color(0xFF78665B),
                            textAlign = TextAlign.Center
                        )

                    } else {

                        Icon(
                            imageVector = Icons.Outlined.CheckCircleOutline,
                            contentDescription = null,
                            tint = MarronCamara,
                            modifier = Modifier.size(32.dp)
                        )

                        Text(
                            text = "¡Fotografía capturada!",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = ChocolateCamara
                        )

                        fotografia?.let { bitmap ->
                            Image(
                                bitmap = bitmap.asImageBitmap(),
                                contentDescription = "Fotografía de la preparación",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(280.dp),
                                contentScale = ContentScale.Fit
                            )
                        }

                        Text(
                            text = "Esta fotografía se muestra como vista previa.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF78665B),
                            textAlign = TextAlign.Center
                        )
                    }

                    Button(
                        onClick = {
                            launcherCamara.launch(null)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MarronCamara
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.CameraAlt,
                            contentDescription = null
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            if (fotografia == null)
                                "Abrir cámara"
                            else
                                "Tomar otra fotografía"
                        )
                    }
                }
            }

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CameraAlt,
                        contentDescription = null,
                        tint = MarronCamara
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = "Utiliza la cámara de tu dispositivo para registrar tus preparaciones. Las fotografías se muestran como vista previa y no se guardan automáticamente.",
                        style = MaterialTheme.typography.bodySmall,
                        color = ChocolateCamara
                    )
                }
            }
        }
    }
}
