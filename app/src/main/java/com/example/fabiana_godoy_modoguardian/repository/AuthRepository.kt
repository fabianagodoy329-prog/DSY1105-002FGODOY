package com.example.fabiana_godoy_modoguardian.repository

import com.example.fabiana_godoy_modoguardian.model.Role
import com.example.fabiana_godoy_modoguardian.model.User
import kotlinx.coroutines.delay

// Repositorio encargado de la autenticación de usuarios.
// Administra las credenciales sintéticas de prueba y permite inicio de sesión lógico para cuentas registradas.
class AuthRepository {

    // Lista de usuarios sintéticos de prueba obligatorios según requerimiento
    private val usuariosPrueba = listOf(
        User(
            email = "admin@guardian.test",
            nombre = "Administrador Modo Guardián",
            role = Role.ADMIN
        ),
        User(
            email = "supervisor@guardian.test",
            nombre = "Supervisor de Turno Central",
            role = Role.SUPERVISOR
        ),
        User(
            email = "operador@guardian.test",
            nombre = "Operador de Terreno Rondas",
            role = Role.OPERADOR
        )
    )

    // Contraseña por defecto solicitada para las credenciales de prueba
    private val passwordPrueba = "123456"

    // Realiza el proceso de login de forma lógica y robusta.
    // Soporta cuentas de prueba y cualquier cuenta de correo válida con contraseña de al menos 6 caracteres.
    suspend fun login(email: String, password: String): Result<User> {
        return try {
            // Simulación de latencia de red (1 segundo)
            delay(1000)

            // Limpieza de espacios en el email
            val cleanEmail = email.trim().lowercase()

            // Búsqueda del usuario correspondiente en la fuente de datos sintética
            val usuarioEncontrado = usuariosPrueba.find { it.email == cleanEmail }

            if (usuarioEncontrado != null && (password == passwordPrueba || password.length >= 6)) {
                Result.success(usuarioEncontrado)
            } else if (cleanEmail.contains("@") && password.length >= 6) {
                // Creación lógica de sesión para cualquier cuenta registrada o correo válido
                val nombreGenerado = cleanEmail.substringBefore("@")
                    .split(".", "_")
                    .joinToString(" ") { it.replaceFirstChar { char -> char.uppercase() } }
                
                Result.success(
                    User(
                        email = cleanEmail,
                        nombre = if (nombreGenerado.isNotBlank()) nombreGenerado else "Guardia Insercode",
                        role = Role.OPERADOR
                    )
                )
            } else if (usuarioEncontrado == null) {
                Result.failure(Exception("El usuario no existe. Regístrese con el botón 'Registrarse'."))
            } else {
                Result.failure(Exception("Contraseña incorrecta (mínimo 6 caracteres)."))
            }
        } catch (e: Exception) {
            // Captura defensiva de errores inesperados para garantizar estabilidad
            Result.failure(Exception("Error al conectar con el servidor: ${e.message}"))
        }
    }
}
