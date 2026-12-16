package com.example.fabiana_godoy_modoguardian.model

import android.net.Uri

// Estado inmutable de la interfaz de usuario para el registro e inspección integral con doble contraseña.
data class UsuarioUiState(
    val nombre: String = "",
    val correo: String = "",
    val clave: String = "",
    val confirmarClave: String = "",
    val direccion: String = "",
    val aceptaTerminos: Boolean = false,
    val fotoUri: Uri? = null,
    val modoEspecial: Boolean = false
)
