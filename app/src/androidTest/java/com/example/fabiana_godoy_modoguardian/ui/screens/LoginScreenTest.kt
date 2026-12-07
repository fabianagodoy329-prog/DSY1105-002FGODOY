package com.example.fabiana_godoy_modoguardian.ui.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.fabiana_godoy_modoguardian.navigation.NavigationViewModel
import com.example.fabiana_godoy_modoguardian.viewmodel.LoginViewModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// Pruebas de interfaz (UI Tests) con Compose Testing (Guía 15 Módulo 3).
@RunWith(AndroidJUnit4::class)
class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_muestraElementosYValidacion() {
        val loginViewModel = LoginViewModel()
        val navViewModel = NavigationViewModel()

        composeTestRule.setContent {
            LoginScreen(
                loginViewModel = loginViewModel,
                navigationViewModel = navViewModel
            )
        }

        // Verificar título o botón de ingreso
        composeTestRule.onNodeWithText("Iniciar Sesión").assertIsDisplayed()

        // Ingresar credenciales inválidas y presionar login
        composeTestRule.onNodeWithText("Correo Electrónico").performTextInput("correo_invalido")
        composeTestRule.onNodeWithText("Ingresar al Sistema").performClick()

        // Verificar que aparezca el error de validación
        composeTestRule.onNodeWithText("Ingrese un correo electrónico válido (ej: usuario@guardian.test).").assertIsDisplayed()
    }
}
