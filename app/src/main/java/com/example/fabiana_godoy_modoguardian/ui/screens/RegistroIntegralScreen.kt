package com.example.fabiana_godoy_modoguardian.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Environment
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.fabiana_godoy_modoguardian.ui.components.ImagenInteligente
import com.example.fabiana_godoy_modoguardian.ui.components.PremiumCard
import com.example.fabiana_godoy_modoguardian.viewmodel.LoginViewModel
import com.example.fabiana_godoy_modoguardian.viewmodel.UsuarioViewModel
import java.io.File

// Pantalla principal de Creación de Cuenta / Registro Integral con Cámara, Galería, ROOM y Animaciones.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroIntegralScreen(
    usuarioViewModel: UsuarioViewModel,
    loginViewModel: LoginViewModel,
    onNavigateToHome: () -> Unit,
    onNavigateToListado: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val uiState by usuarioViewModel.uiState.collectAsState()
    val errores by usuarioViewModel.errores.collectAsState()
    val cargando by usuarioViewModel.cargando.collectAsState()
    val mensajeExito by usuarioViewModel.mensajeExito.collectAsState()

    var tempCameraUri by remember { mutableStateOf<Uri?>(null) }

    // Launcher de Galería mediante GetContent
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { usuarioViewModel.actualizarFoto(it) }
    }

    // Launcher de Cámara con TakePicture y FileProvider
    val cameraImageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            tempCameraUri?.let { uri ->
                usuarioViewModel.actualizarFoto(uri)
            }
        }
    }

    // Launcher de solicitud de Permiso de Cámara en tiempo de ejecución
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            val photoFile = File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "camera_foto_${System.currentTimeMillis()}.jpg")
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", photoFile)
            tempCameraUri = uri
            cameraImageLauncher.launch(uri)
        }
    }

    // Texto derivado mediante derivedStateOf
    val textoBotonModo by remember(uiState.modoEspecial) {
        derivedStateOf {
            if (uiState.modoEspecial) "Desactivar Modo Premium" else "Activar Modo Premium"
        }
    }

    // Color animado con animateColorAsState (Gris a Verde #2E7D32)
    val colorBotonModo by animateColorAsState(
        targetValue = if (uiState.modoEspecial) Color(0xFF2E7D32) else Color(0xFF757575),
        animationSpec = tween(durationMillis = 500),
        label = "ColorBotonModo"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registro Integral de Guardia") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                actions = {
                    Button(onClick = onNavigateToListado) {
                        Text("Ver Offline")
                    }
                }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->

        if (cargando) {
            // Indicador de carga inicial simulada (1.5s)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(modifier = Modifier.size(50.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Cargando componentes e historial...",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Componente ImagenInteligente centrado al inicio
                ImagenInteligente(
                    fotoUri = uiState.fotoUri,
                    onClick = { galleryLauncher.launch("image/*") }
                )

                errores.fotoError?.let { err ->
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = err,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Botones en Row para Cámara y Galería
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(onClick = {
                        val permissionCheck = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                        if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                            val photoFile = File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "camera_foto_${System.currentTimeMillis()}.jpg")
                            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", photoFile)
                            tempCameraUri = uri
                            cameraImageLauncher.launch(uri)
                        } else {
                            permissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    }) {
                        Icon(
                            imageVector = Icons.Default.CameraAlt,
                            contentDescription = "Cámara",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Cámara")
                    }

                    OutlinedButton(onClick = { galleryLauncher.launch("image/*") }) {
                        Icon(
                            imageVector = Icons.Default.PhotoLibrary,
                            contentDescription = "Galería",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Galería")
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Campos del formulario con validaciones
                OutlinedTextField(
                    value = uiState.nombre,
                    onValueChange = usuarioViewModel::onNombreChange,
                    label = { Text("Nombre Completo") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    isError = errores.nombreError != null,
                    supportingText = {
                        errores.nombreError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = uiState.correo,
                    onValueChange = usuarioViewModel::onCorreoChange,
                    label = { Text("Correo Electrónico") },
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                    isError = errores.correoError != null,
                    supportingText = {
                        errores.correoError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = uiState.clave,
                    onValueChange = usuarioViewModel::onClaveChange,
                    label = { Text("Contraseña de Seguridad") },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                    visualTransformation = PasswordVisualTransformation(),
                    isError = errores.claveError != null,
                    supportingText = {
                        errores.claveError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = uiState.direccion,
                    onValueChange = usuarioViewModel::onDireccionChange,
                    label = { Text("Dirección / Puesto de Guardia") },
                    leadingIcon = { Icon(Icons.Default.Home, contentDescription = null) },
                    isError = errores.direccionError != null,
                    supportingText = {
                        errores.direccionError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                // Checkbox Términos
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Checkbox(
                        checked = uiState.aceptaTerminos,
                        onCheckedChange = usuarioViewModel::onTerminosChange
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Acepto los términos y condiciones de seguridad")
                }
                errores.terminosError?.let { err ->
                    Text(
                        text = err,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Botón de Modo Premium con color animado
                Button(
                    onClick = { usuarioViewModel.toggleModoEspecial() },
                    colors = ButtonDefaults.buttonColors(containerColor = colorBotonModo),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Star, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = textoBotonModo, fontWeight = FontWeight.Bold)
                }

                // Card Animada de Beneficios Premium
                PremiumCard(modoEspecial = uiState.modoEspecial)

                // Feedback animado de DataStore
                AnimatedVisibility(visible = mensajeExito != null) {
                    mensajeExito?.let { msg ->
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = msg,
                                modifier = Modifier.padding(12.dp),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Botón Crear cuenta (Guarda en ROOM y establece sesión de usuario)
                Button(
                    onClick = {
                        usuarioViewModel.guardarEnRoom(loginViewModel) {
                            onNavigateToHome()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(26.dp)
                ) {
                    Text("Crear cuenta", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
