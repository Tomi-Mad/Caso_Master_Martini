package com.example.mastermartini.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.mastermartini.data.PerfilUsuario
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.perfilDataStore by preferencesDataStore(
    name = "perfil_usuario"
)

class PerfilRepository(
    private val context: Context
) {

    private object Keys {
        val NOMBRE = stringPreferencesKey("nombre")
        val CORREO = stringPreferencesKey("correo")
        val TIPO_NEGOCIO = stringPreferencesKey("tipo_negocio")
        val INTERES = stringPreferencesKey("interes")
    }

    val perfil: Flow<PerfilUsuario> =
        context.perfilDataStore.data.map { preferences ->
            PerfilUsuario(
                nombre = preferences[Keys.NOMBRE] ?: "",
                correo = preferences[Keys.CORREO] ?: "",
                tipoNegocio = preferences[Keys.TIPO_NEGOCIO] ?: "",
                interes = preferences[Keys.INTERES] ?: ""
            )
        }

    suspend fun guardarPerfil(perfil: PerfilUsuario) {
        context.perfilDataStore.edit { preferences ->
            preferences[Keys.NOMBRE] = perfil.nombre.trim()
            preferences[Keys.CORREO] = perfil.correo.trim()
            preferences[Keys.TIPO_NEGOCIO] = perfil.tipoNegocio
            preferences[Keys.INTERES] = perfil.interes
        }
    }
}
