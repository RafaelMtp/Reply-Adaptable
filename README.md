# Reply con diseño adaptable

Práctica para Rafael Martínez Pérez. Se utiliza la app Reply del codelab de Android y se completa su diseño adaptable. Los correos son datos locales de ejemplo; no se necesita una cuenta, Firebase ni una conexión con un servicio de correo.

## Abrir en Android Studio

1. Descomprime el ZIP.
2. Abre la carpeta `Reply`, donde está `settings.gradle.kts`.
3. Deja que termine la sincronización. Si se solicita, instala Android SDK 34 y selecciona un JDK 17 para Gradle.
4. Selecciona el módulo `app`, un dispositivo Android o emulador y pulsa Run.

La primera sincronización necesita Internet para descargar dependencias. La aplicación usa los datos incluidos y funciona sin conexión.

## Lo que cambia según el ancho

| Ancho disponible | Navegación | Contenido |
|---|---|---|
| Menos de 600 dp | Barra inferior | Lista o detalle de un correo |
| De 600 a menos de 840 dp | Riel lateral | Lista o detalle de un correo |
| Desde 840 dp | Panel lateral permanente | Lista y detalle al mismo tiempo |

`MainActivity` calcula la clase de tamaño de la ventana. `ReplyApp` decide el tipo de navegación y contenido. `ReplyHomeScreen` muestra el diseño correspondiente. El `ReplyViewModel` conserva el correo seleccionado durante los cambios de configuración.

En tamaños compacto y mediano, Atrás vuelve del correo a la lista. En tamaño expandido se oculta la flecha del detalle y se deja actuar al botón Atrás del sistema para salir de la actividad.

## Archivos que conviene estudiar

Todas estas rutas empiezan en `app/src/main/java/com/example/reply/`:

| Archivo | Qué hace |
|---|---|
| `MainActivity.kt` | Calcula el tamaño y contiene tres vistas previas de Compose. |
| `ui/ReplyApp.kt` | Selecciona la navegación y el contenido. |
| `ui/utils/WindowStateUtils.kt` | Define los tipos de navegación y de contenido. |
| `ui/ReplyHomeScreen.kt` | Alterna entre lista sola y lista con detalle. |
| `ui/ReplyHomeContent.kt` | Dibuja la lista y los dos paneles. |
| `ui/ReplyDetailsScreen.kt` | Ajusta encabezado, espacios y retroceso. |
| `ui/ReplyViewModel.kt` | Conserva el buzón y correo seleccionados. |

## Pruebas automáticas

Las pruebas usan la misma lógica de comprobación para ejecutarse localmente con Robolectric o como pruebas instrumentadas de Android. Comprueban la navegación en tres anchos, la restauración de la selección en compacto y expandido, el regreso a la lista y la selección durante un cambio de tamaño.

Para ejecutar las pruebas locales desde la terminal de Android Studio:

```bash
./gradlew testDebugUnitTest
```

En Windows usa `gradlew.bat` en lugar de `./gradlew`. Para compilar y revisar el proyecto:

```bash
./gradlew assembleDebug assembleDebugAndroidTest lintDebug
```

Para ejecutar las pruebas instrumentadas en un emulador adecuado, elige el grupo correspondiente:

```bash
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.annotation=com.example.reply.test.TestCompactWidth
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.annotation=com.example.reply.test.TestMediumWidth
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.annotation=com.example.reply.test.TestExpandedWidth
```

También puedes usar Run > Edit Configurations > Android Instrumented Tests y agregar el argumento `annotation` con el nombre de la anotación del grupo. Las anotaciones organizan las pruebas; no cambian por sí solas el tamaño del dispositivo.

Los resultados obtenidos durante la preparación están en `RESULTADOS.md` y en `evidencias/`.

## Revisión visual en tu equipo

1. Abre `MainActivity.kt` y muestra Preview. Hay vistas de 400, 700 y 1000 dp.
2. Ejecuta en un teléfono: abre un correo y regresa a la lista.
3. Ejecuta en una tablet: selecciona otro correo; la lista debe permanecer visible.
4. Abre un correo, gira el dispositivo y comprueba que continúe seleccionado. Repite al volver a la orientación inicial.
5. Si el profesor solicita capturas, toma imágenes de tu ejecución real en teléfono y tablet.

## Para explicarlo brevemente

“La app revisa el ancho de la ventana. En celular muestra una sola pantalla y una barra inferior. Con más espacio cambia a un riel, y en tablet utiliza un panel lateral con la lista y el correo juntos. El ViewModel conserva el correo seleccionado. Agregué las tres vistas previas y las pruebas para comprobar los diseños y la conservación de la selección.”

## Entrega e historial

El ZIP incluye el código y el historial Git. También se incluye `HISTORIAL.txt` para leer los cambios sin usar la terminal. El informe Word contiene los resultados y conclusiones para Classroom.

Para publicar en tu propio GitHub, crea un repositorio vacío y ejecuta dentro de esta carpeta:

```bash
git remote add origin https://github.com/TU_USUARIO/Reply-Adaptable.git
git push -u origin main
```

`upstream` identifica el repositorio original de Google. La copia conserva el código y la licencia de Android Open Source Project. Los cambios de esta preparación están registrados con autor Codex; no se atribuyen commits ajenos al alumno.

## Base de la práctica

- Codelab: https://developer.android.com/codelabs/basic-android-kotlin-compose-adaptive-content-for-large-screens?hl=es-419
- Punto de partida: rama `nav-update`, commit `aab5b01`, de https://github.com/google-developer-training/basic-android-kotlin-compose-training-reply-app
- Licencia: Apache 2.0, archivo `LICENSE`.

Se conservan los datos, recursos y botones de demostración del ejemplo. Los botones de responder no envían mensajes reales. El alcance de esta práctica es el diseño adaptable, no implementar un cliente de correo completo.
