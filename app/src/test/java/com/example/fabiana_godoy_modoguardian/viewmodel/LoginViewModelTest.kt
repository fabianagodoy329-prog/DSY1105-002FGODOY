package com.example.fabiana_godoy_modoguardian.viewmodel

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// Pruebas unitarias para LoginViewModel utilizando JUnit (Guía 15 Módulo 3).
class LoginViewModelTest {

    @Test
    fun validarFormulario_conCamposVacios_muestraErrores() {
        val viewModel = LoginViewModel()
        viewModel.onEmailChange("")
        viewModel.onPasswordChange("")

        val isValid = viewModel.validarFormulario()

        assertFalse(isValid)
        assertTrue(viewModel.uiState.value.errores.emailError != null)
        assertTrue(viewModel.uiState.value.errores.passwordError != null)
    }

    @Test
    fun logout_restableceEstado() {
        val viewModel = LoginViewModel()
        viewModel.onEmailChange("test@guardian.test")
        viewModel.onPasswordChange("123456")
        
        viewModel.logout()

        assertTrue(viewModel.uiState.value.email.isEmpty())
        assertTrue(viewModel.uiState.value.password.isEmpty())
    }
}
