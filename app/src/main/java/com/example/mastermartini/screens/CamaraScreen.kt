package com.example.mastermartini.screens

import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp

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
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = onVolver) {
            Text("← Volver")
        }

        Text(
            text = "Mi preparación",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Toma una fotografía de tu preparación gastronómica."
        )

        Button(
            onClick = {
                launcherCamara.launch(null)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("📷 Abrir cámara")
        }

        if (fotografia != null) {
            Text(
                text = "Fotografía capturada",
                style = MaterialTheme.typography.titleMedium
            )

            Image(
                bitmap = fotografia!!.asImageBitmap(),
                contentDescription = "Fotografía de la preparación",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
                contentScale = ContentScale.Fit
            )

            Text(
                text = "La fotografía se muestra como vista previa."
            )
        } else {
            Text(
                text = "Todavía no has tomado ninguna fotografía."
            )
        }
    }
}
