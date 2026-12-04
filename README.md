# Conway táctil

Juego de la Vida para Android basado en la versión original de Conway. Abre a pantalla completa con una malla aleatoria y avanza automáticamente. Toca una celda para encenderla o apagarla. La app funciona sin conexión.

<img src="docs/captura.png" alt="Conway táctil en Android con celdas naranjas sobre fondo oscuro" width="360">

## Brillo y pantalla

Cada vez que se crea la actividad, Conway solicita el brillo máximo para su ventana con `WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_FULL` (valor `1.0`). El ajuste se aplica también al volver a abrir la app tras reiniciar el dispositivo. Al salir de Conway, Android vuelve a aplicar su política habitual de brillo. `FLAG_KEEP_SCREEN_ON` evita el apagado por inactividad mientras la ventana esté visible.

[Referencia de WindowManager.LayoutParams](https://developer.android.com/reference/android/view/WindowManager.LayoutParams)

## Compilar e instalar

Requisitos de compilación: JDK 17, plataforma Android API 35 y Android Build Tools 35.0.1. Define `JAVA_HOME` y `ANDROID_HOME` con las rutas de tu instalación.

```sh
./build.sh
adb install -r Conway-tactil.apk
adb shell am start -n cl.nerv.conway.touch/cl.nerv.conway.MainActivity
```

El script ejecuta las pruebas de la semilla aleatoria y la edición de celdas, compila el APK y verifica su firma de depuración. La versión mínima es Android 7.0 (API 24). El APK publicado para pruebas está en [Releases](../../releases).
