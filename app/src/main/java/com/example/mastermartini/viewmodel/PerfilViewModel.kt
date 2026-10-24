package com.example.mastermartini.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mastermartini.data.PerfilUsuario
import com.example.mastermartini.repository.PerfilRepository
import com.example.mastermartini.validation.ErroresPerfil
import com.example.mastermartini.validation.PerfilValidator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class PerfilViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = PerfilRepository(application)

    private val _perfil = MutableStateFlow(PerfilUsuario())
    val perfil: StateFlow<PerfilUsuario> = _perfil.asStateFlow()

    private val _errores = MutableStateFlow(ErroresPerfil())
    val errores: StateFlow<ErroresPerfil> = _errores.asStateFlow()

    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje.asStateFlow()

    private val _cargando = MutableStateFlow(true)
    val cargando: StateFlow<Boolean> = _cargando.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                _perfil.value = repository.perfil.first()
            } catch (e: Exception) {
                _mensaje.value = "No se pudo cargar el perfil"
            } finally {
                _cargando.value = false
            }
        }
    }

    fun actualizarNombre(valor: String) {
        _perfil.value = _perfil.value.copy(nombre = valor)
        _errores.value = _errores.value.copy(nombre = null)
        _mensaje.value = ""
    }

    fun actualizarCorreo(valor: String) {
        _perfil.value = _perfil.value.copy(correo = valor)
        _errores.value = _errores.value.copy(correo = null)
        _mensaje.value = ""
    }

    fun actualizarTipoNegocio(valor: String) {
        _perfil.value = _perfil.value.copy(tipoNegocio = valor)
        _errores.value = _errores.value.copy(tipoNegocio = null)
        _mensaje.value = ""
    }

    fun actualizarInteres(valor: String) {
        _perfil.value = _perfil.value.copy(interes = valor)
        _errores.value = _errores.value.copy(interes = null)
        _mensaje.value = ""
    }

    fun guardarPerfil() {
        if (_cargando.value) return

        val erroresValidacion = PerfilValidator.validar(_perfil.value)
        _errores.value = erroresValidacion
        _mensaje.value = ""

        if (erroresValidacion.hayErrores()) {
            _mensaje.value = "Corrige los campos señalados"
            return
        }

        viewModelScope.launch {
            _cargando.value = true
            try {
                repository.guardarPerfil(_perfil.value)
                _mensaje.value = "Perfil guardado correctamente"
            } catch (e: Exception) {
                _mensaje.value = "No se pudo guardar el perfil"
            } finally {
                _cargando.value = false
            }
        }
    }
}
