package com.example.fabiana_godoy_modoguardian.network

import com.example.fabiana_godoy_modoguardian.model.ApiItem
import retrofit2.http.GET

// Interfaz Retrofit para definir los endpoints de la API REST Modo Guardián (Guía 14 m3).
interface ApiService {

    @GET("posts")
    suspend fun getReportesRemotos(): List<ApiItem>
}
