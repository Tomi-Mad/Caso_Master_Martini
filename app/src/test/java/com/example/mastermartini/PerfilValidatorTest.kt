package com.example.mastermartini

import com.example.mastermartini.data.PerfilUsuario
import com.example.mastermartini.validation.PerfilValidator
import org.junit.Assert.*
import org.junit.Test

class PerfilValidatorTest {
    @Test fun perfilCompletoEsValido() {
        val errores = PerfilValidator.validar(PerfilUsuario("Tomás", "tomas@example.com", "Pastelería", "Chocolatería"))
        assertFalse(errores.hayErrores())
        assertNull(errores.nombre); assertNull(errores.correo)
    }

    @Test fun nombreVacioEsRechazado() {
        val errores = PerfilValidator.validar(PerfilUsuario("", "tomas@example.com", "Pastelería", "Chocolatería"))
        assertEquals("El nombre es obligatorio", errores.nombre)
    }

    @Test fun nombreMuyCortoEsRechazado() {
        val errores = PerfilValidator.validar(PerfilUsuario("Al", "tomas@example.com", "Pastelería", "Chocolatería"))
        assertEquals("Ingresa al menos 3 caracteres", errores.nombre)
    }

    @Test fun correoInvalidoEsRechazado() {
        val errores = PerfilValidator.validar(PerfilUsuario("Tomás", "correo-invalido", "Pastelería", "Chocolatería"))
        assertEquals("Ingresa un correo válido", errores.correo)
    }

    @Test fun tipoNegocioEInteresSonObligatorios() {
        val errores = PerfilValidator.validar(PerfilUsuario("Tomás", "tomas@example.com", "", ""))
        assertEquals("Selecciona un tipo de negocio", errores.tipoNegocio)
        assertEquals("Selecciona un interés gastronómico", errores.interes)
    }
}
