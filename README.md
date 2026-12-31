# Rutina del día

App de Android con una rutina nueva cada día de **funcional**, **localizada** y **calistenia**. Tiene temporizador, figura animada, cambio de ejercicios, historial semanal y un widget para la pantalla de inicio.

No usa internet ni pide permisos: todo queda en tu teléfono.

## Instalar

1. En tu teléfono (Android 8 o posterior), abre [`descargas/rutina-del-dia-1.0.apk`](descargas/rutina-del-dia-1.0.apk) y toca el botón de descarga.
2. Abre el archivo. Si Android lo pide, permite instalar apps desde tu navegador.
3. Abre la app una vez para preparar las rutinas.
4. Para el widget, mantén presionada la pantalla de inicio, toca **Widgets** y busca **Rutina del día**.

El widget guarda las rutinas de los próximos 60 días; se renuevan cada vez que abres la app.

## Compilar

Necesitas JDK 17 o posterior y el SDK de Android 34.

    ./gradlew assembleRelease

Sin `firma.properties` (campos `file`, `password` y `alias`) el APK sale sin firmar. La clave no está en este repositorio.

## Créditos

Tipografías Barlow y Barlow Condensed, con licencia [OFL](app/src/main/assets/fonts/OFL.txt).
