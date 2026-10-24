package com.example.mastermartini.validation

import android.util.Patterns
import com.example.mastermartini.data.PerfilUsuario

data class ErroresPerfil(
    val nombre: String? = null,
    val correo: String? = null,
    val tipoNegocio: String? = null,
    val interes: String? = null
) {
    fun hayErrores(): Boolean {
        return nombre != null ||
                correo != null ||
                tipoNegocio != null ||
                interes != null
    }
}

object PerfilValidator {

    fun validar(perfil: PerfilUsuario): ErroresPerfil {
        return ErroresPerfil(
            nombre = when {
                perfil.nombre.isBlank() ->
                    "El nombre es obligatorio"
                perfil.nombre.trim().length < 3 ->
                    "Ingresa al menos 3 caracteres"
                else -> null
            },

            correo = when {
                perfil.correo.isBlank() ->
                    "El correo es obligatorio"
                !Patterns.EMAIL_ADDRESS.matcher(
                    perfil.correo.trim()
                ).matches() ->
                    "Ingresa un correo válido"
                else -> null
            },

            tipoNegocio = if (perfil.tipoNegocio.isBlank()) {
                "Selecciona un tipo de negocio"
            } else null,

            interes = if (perfil.interes.isBlank()) {
                "Selecciona un interés gastronómico"
            } else null
        )
    }
}
