package com.example.fabiana_godoy_modoguardian.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fabiana_godoy_modoguardian.model.ApiItem
import com.example.fabiana_godoy_modoguardian.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ViewModel para gestionar el consumo de la API REST con Corrutinas (Guía 14 m3).
class ApiViewModel : ViewModel() {

    private val _items = MutableStateFlow<List<ApiItem>>(emptyList())
    val items: StateFlow<List<ApiItem>> = _items.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        cargarReportesRemotos()
    }

    fun cargarReportesRemotos() {
        viewModelScope.launch {
            _cargando.value = true
            _error.value = null
            try {
                val resultado = RetrofitClient.apiService.getReportesRemotos()
                
                // Mapeo temático profesional en español acorde a los reportes de seguridad de Modo Guardián
                val titulosEspañol = listOf(
                    "Alerta de Intrusión en Perímetro Norte",
                    "Control de Acceso Autorizado - Credencial #4582",
                    "Cámara de Seguridad Desconectada en Bodega A",
                    "Puerta Abierta Fuera de Horario - Almacén Central",
                    "Ronda de Vigilancia Completada Exitosamente",
                    "Batería Baja en Sensor Infrarrojo Sector Este",
                    "Movimiento No Autorizado Detectado por IA",
                    "Verificación de Credenciales en Portón Vehicular"
                )
                val cuerposEspañol = listOf(
                    "Se detectó movimiento humano no autorizado cerca de la zona restringida. Verificación en curso.",
                    "Ingreso registrado correctamente en la garita principal por el A. Rivera.",
                    "Pérdida temporal de señal en dispositivo CAM-07. Sistema intentando reconexión automática.",
                    "La puerta del almacén D-02 permaneció abierta por más de 4 minutos sin supervisión.",
                    "El operador completó la ruta asignada de 18 checkpoints sin incidencias.",
                    "El sensor SEN-11 reporta 12% de batería restante. Requiere reemplazo de batería.",
                    "Algoritmo de IA confirma 92% de probabilidad de intrusión perimetral en sector B.",
                    "Acceso vehicular validado mediante placa JKL-892 y registro logístico."
                )

                val reportesFormateados = resultado.mapIndexed { index, item ->
                    ApiItem(
                        id = item.id,
                        title = titulosEspañol[index % titulosEspañol.size],
                        body = cuerposEspañol[index % cuerposEspañol.size]
                    )
                }

                _items.value = reportesFormateados
            } catch (e: Exception) {
                _error.value = "Error al conectar con la API: ${e.localizedMessage}"
            } finally {
                _cargando.value = false
            }
        }
    }
}
