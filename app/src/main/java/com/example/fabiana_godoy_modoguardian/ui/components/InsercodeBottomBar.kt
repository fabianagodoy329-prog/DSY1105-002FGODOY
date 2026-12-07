package com.example.fabiana_godoy_modoguardian.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.fabiana_godoy_modoguardian.navigation.Routes

// Barra de navegación inferior basada en el Mockup de Insercode (Inicio, Cámaras, Eventos, Alertas, Perfil).
@Composable
fun InsercodeBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") },
            selected = currentRoute == Routes.HOME,
            onClick = { if (currentRoute != Routes.HOME) onNavigate(Routes.HOME) }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Videocam, contentDescription = "Cámaras") },
            label = { Text("Cámaras") },
            selected = currentRoute == Routes.CAMARAS,
            onClick = { if (currentRoute != Routes.CAMARAS) onNavigate(Routes.CAMARAS) }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Storage, contentDescription = "Eventos") },
            label = { Text("Eventos") },
            selected = currentRoute == Routes.LISTADO,
            onClick = { if (currentRoute != Routes.LISTADO) onNavigate(Routes.LISTADO) }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Notifications, contentDescription = "Alertas") },
            label = { Text("Alertas") },
            selected = currentRoute == Routes.API,
            onClick = { if (currentRoute != Routes.API) onNavigate(Routes.API) }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            label = { Text("Perfil") },
            selected = currentRoute == Routes.PERFIL,
            onClick = { if (currentRoute != Routes.PERFIL) onNavigate(Routes.PERFIL) }
        )
    }
}
