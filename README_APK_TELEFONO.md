# Obtener el APK usando solo el teléfono Android

Este entorno de trabajo no dispone del Android SDK ni de Gradle instalado, por lo que no puede compilar ni firmar aquí un APK. El proyecto incluye un flujo de GitHub Actions para compilarlo en la nube sin computadora.

1. Desde Chrome en el teléfono, inicia sesión o crea una cuenta en GitHub.
2. Crea un repositorio nuevo llamado `MedicinaQuest`.
3. Sube el contenido completo de esta carpeta al repositorio, conservando la estructura y la carpeta oculta `.github/workflows`.
4. Abre la pestaña **Actions** del repositorio. Si GitHub pide habilitar Actions, autorízalo.
5. Ejecuta **Build Medicina Quest APK** con **Run workflow**. También se ejecuta al hacer push a `main`.
6. Cuando termine correctamente, abre la ejecución y descarga el artefacto `MedicinaQuest-debug-apk`.
7. Descomprime el artefacto en el teléfono y abre `app-debug.apk`. Android puede solicitar permiso para instalar aplicaciones desde esa fuente; habilítalo solo para GitHub/Chrome si confías en el archivo que acabas de generar.

Es un APK de depuración para pruebas, no una versión de distribución de Play Store. Para publicar se debe generar un APK/AAB firmado con una clave privada protegida.

## Requisitos técnicos
- Android minSdk 26 (Android 8.0 o posterior).
- JDK 17, Gradle 8.9, Android Gradle Plugin 8.7.3.
- Compilación: `gradle assembleDebug`.

El progreso se almacena localmente en el dispositivo. No hay cuentas, sincronización ni panel central todavía.
