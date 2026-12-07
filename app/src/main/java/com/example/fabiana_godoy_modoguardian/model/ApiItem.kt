package com.example.fabiana_godoy_modoguardian.model

import com.google.gson.annotations.SerializedName

// Modelo de datos para los reportes o elementos consumidos desde la API REST (Guía 14 Módulo 3).
data class ApiItem(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("body")
    val body: String
)
