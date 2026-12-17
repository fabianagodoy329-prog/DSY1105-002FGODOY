# Modo Guardián — Insercode Seguridad Integral

Aplicación móvil desarrollada en **Jetpack Compose** y **Kotlin**, siguiendo los lineamientos de arquitectura MVVM, Jetpack Navigation, ROOM, DataStore, Consumo de API REST (Retrofit) y Pruebas Unitarias/UI (Guías 14 y 15).

## Credenciales de Usuarios de Prueba (Login)

Para iniciar sesión en el sistema, puede utilizar las siguientes credenciales sintéticas obligatorias o utilizar el inicio de sesión con **Google / Registro de Cuenta**:

| Rol | Correo Electrónico          | Contraseña |
| :--- |:----------------------------| :--- |
| **Administrador** | admin@guardian.test`        | `123456` |
| **Supervisor** | `supervisor@guardian.test`  | `123456` |
| **Operador** | `operador@guardian.test`    | `123456` |
| **Operador** | `Fabianagodoy329@gmail.com` | `123456` |

---

## Características Principales

1. **autenticación completa**:
   - Inicio de sesión con credenciales de prueba o correo electrónico personalizado.
   - Inicio de sesión interactivo con **Google** y **Apple**.
   - Pantalla de **Creación de Cuenta** (Registro con correo y doble contraseña).
   - Botón de retorno al login en todas las pantallas secundarias.

2. **panel de control (Centro de Control - Inicio)**:
   - Resumen de **Estado General** (12 cámaras, 11 activas, 1 en mantención).
   - Feed de **Eventos en vivo** (Alertas perimetrales e ingresos autorizados).
   - Barra de navegación inferior (*Bottom Navigation Bar*) con acceso a **Inicio**, **Cámaras**, **Eventos**, **Alertas** y **Perfil**.

3. **ponitoreo de cámaras y eventos (ROOM & API REST)**:
   - Visualización de cámaras en vivo (*REC*, *HD*, *IR*).
   - Historial de eventos y turnos persistidos localmente en base de datos **ROOM**.
   - Consumo de reportes de seguridad remotos mediante **API REST (Retrofit)**.

4. **pruebas automáticas**:
   - Pruebas unitarias (`Unit Tests`) con JUnit para ViewModels.
   - Pruebas de interfaz (`UI Tests`) con Compose Testing.
