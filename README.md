# Medicina Quest — Android nativo 0.2.0

Prototipo Android nativo construido con Kotlin y Jetpack Compose. Está diseñado para demostración de producto y validación de experiencia de aprendizaje en teléfonos Android.

## Incluye

- Ruta de aprendizaje vertical organizada en 12 niveles y 24 lecciones.
- Desbloqueo secuencial: una lección se habilita cuando se han completado las anteriores.
- Lecciones con objetivos, explicación universitaria en secciones, correlación médica y pregunta de comprobación con retroalimentación.
- Progreso local, XP, niveles e insignias.
- Perfil informativo de Nilo, mascota original de Medicina Quest.
- Persistencia local de lecciones completadas mediante SharedPreferences.

## Abrir el proyecto

1. Instalar Android Studio actualizado y JDK 17.
2. Abrir esta carpeta como proyecto existente.
3. Permitir que Gradle sincronice las dependencias.
4. Ejecutar en emulador o dispositivo Android (API 26 o superior).

Configuración: Android Gradle Plugin 8.7.3, Kotlin 2.0.21, Compose BOM 2024.12.01, compileSdk 35.

## Estado técnico y limitaciones

Este paquete contiene el código fuente de Android Studio. No contiene un APK compilado: el entorno de producción de este artefacto no dispone del Android SDK/Gradle para generar y probar un binario. La compilación final debe realizarse en Android Studio y probarse en varios dispositivos reales.

El progreso se guarda localmente en el dispositivo. No existe todavía autenticación, backend, sincronización de cohortes, panel docente en nube, analítica central ni recuperación de cuenta. No utilizar como sistema de evaluación institucional hasta implementar almacenamiento central seguro, consentimiento y controles de acceso.

## Contenido académico

La asignatura de referencia se estructura en 12 unidades y 24 lecciones. Es un desarrollo curricular de referencia para Medicina, no una transcripción ni una certificación del programa de la Universidad de Ciencias de la Salud (UCS). Debe homologarse contra el programa oficial, bibliografía prescrita y horas académicas de la institución.

Las lecciones incluyen explicaciones extensas, objetivos, conexiones médicas y preguntas de comprensión. Antes de uso curricular formal, cada lección y cada pregunta debe ser revisada por un docente especialista y contrastada con bibliografía vigente. Las correlaciones clínicas son educativas y no constituyen recomendaciones diagnósticas o terapéuticas.

## Bibliografía base sugerida para revisión editorial

- Alberts B. y colaboradores. *Molecular Biology of the Cell*. Garland Science. Consultar la edición institucionalmente disponible.
- Lodish H. y colaboradores. *Molecular Cell Biology*. W. H. Freeman/Macmillan. Consultar la edición institucionalmente disponible.
- Karp G. *Cell and Molecular Biology: Concepts and Experiments*. Wiley. Consultar la edición institucionalmente disponible.
- Junqueira y Carneiro. *Basic Histology: Text & Atlas*. McGraw-Hill. Consultar la edición institucionalmente disponible.

## Próximas tareas para convertirlo en piloto real

1. Homologación curricular UCS y revisión científica de las 24 lecciones.
2. Banco de preguntas validado por objetivos y niveles cognitivos; actualmente la app tiene una pregunta formativa por lección.
3. Implementación de pruebas pre, post y diferida con instrumentos equivalentes y exportación centralizada.
4. Backend seguro (por ejemplo, Supabase) con cuentas, roles de estudiante/docente y sincronización.
5. Política de privacidad, consentimiento y minimización de datos.
6. Pruebas funcionales, accesibilidad, rendimiento y compilación firmada.

## Estructura

- `app/src/main/java/com/medicinaquest/app/MainActivity.kt`: navegación, ruta gamificada y pantallas.
- `app/src/main/java/com/medicinaquest/app/CourseData.kt`: estructura curricular y contenido de lecciones.
- `app/src/main/res/drawable-nodpi/quest_axolotl.png`: mascota original Nilo.
