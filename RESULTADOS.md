# Resultados de la práctica

Comprobación realizada el 25 de noviembre de 2026.

- Aplicación Android compilada correctamente con `assembleDebug`.
- APK de pruebas instrumentadas compilado con `assembleDebugAndroidTest`.
- Pruebas locales de interfaz: **7 aprobadas, 0 fallos, 0 omitidas**.
- Android Lint: **0 errores y 14 advertencias**. Los detalles están en `evidencias/android_lint.txt`.

## Qué se comprobó

| Ventana simulada | Pruebas aprobadas |
|---|---|
| 400 × 850 dp | Barra inferior, restauración del correo seleccionado y regreso a la lista |
| 700 × 900 dp | Riel de navegación |
| 1000 × 900 dp | Panel permanente con lista y detalle, restauración de la selección y cambio de ancho sin perder el correo |

Se utilizó Robolectric 4.13 con Android API 28. Estas pruebas ejecutan la interfaz Compose en la JVM con Android simulado. No son capturas de un teléfono ni acreditan una ejecución física en la computadora del alumno. Las mismas comprobaciones están disponibles como pruebas instrumentadas, agrupadas mediante anotaciones de tamaño.

La prueba de restauración emplea `StateRestorationTester`, como el codelab. Comprueba la selección después de restaurar el estado de Compose; no representa una prueba de muerte y reinicio del proceso Android.

## Revisión manual pendiente

Abrir en Android Studio, ejecutar en teléfono y tablet o emulador redimensionable, seleccionar un correo y girar la pantalla. Revisar que conserve la selección y que Atrás regrese a la lista en compacto y cierre la actividad en expandido. El README contiene los pasos.

## Entorno reproducible

- Android SDK 34, mínimo Android API 24.
- JDK 17, Gradle 8.7 y Android Gradle Plugin 8.5.2.
- Kotlin 1.9.24 y compilador Compose 1.5.14.
- Compose BoM 2024.03.00 y ViewModel de Lifecycle 2.7.0.

Las versiones se fijaron para reproducir la práctica, sin pretender que sean las últimas publicadas. Los resultados XML de cada grupo y un extracto de compilación están en `evidencias/`.
