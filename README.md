# 📱 Conversor de Unidades - Android App

> Aplicación móvil nativa para Android desarrollada en Java que permite la conversión precisa de magnitudes físicas (longitud, peso y temperatura) en tiempo real, priorizando la usabilidad y la separación de responsabilidades en el código.

Este proyecto fue desarrollado para consolidar los fundamentos del desarrollo móvil en el ecosistema Android, enfocándose en la gestión del ciclo de vida de la aplicación, el diseño de interfaces y el manejo de eventos.

##  Características Principales

*   **Conversión Multimagnitud:** Soporte para conversiones exactas de Longitud (ej. metros a pies), Peso (ej. kilos a libras) y Temperatura (Celsius, Fahrenheit, Kelvin).
*   **Separación de Conceptos (SoC):** Interfaz gráfica declarativa (XML) completamente desacoplada de la lógica de negocio y procesamiento matemático (Java).
*   **Gestión de Eventos:** Implementación de *Listeners* para procesar los datos ingresados por el usuario en tiempo real.
*   **Validación de Inputs:** Control de excepciones básico para evitar cierres inesperados (crashes) si el usuario introduce valores nulos o caracteres no numéricos.

## Stack Tecnológico

*   **Lenguaje:** Java (Android SDK)
*   **Interfaz de Usuario:** XML (Layouts, Constraints)
*   **Entorno de Desarrollo:** Android Studio
*   **Control de Versiones:** Git

## 💻 Instalación y Ejecución

Para ejecutar este proyecto en tu entorno local:

1.  **Clonar el repositorio:**
    ```bash
    git clone [https://github.com/Bouldereta91/TrabajoEnfoqueProgramacionMultimediaYDispositivosMoviles/new/main?filename=README.md]
    ```
2.  **Abrir en Android Studio:**
    * Selecciona `File` > `Open` y elige la carpeta clonada.
    * Permite que Gradle sincronice las dependencias del proyecto.
3.  **Ejecutar la aplicación:**
    * Conecta un dispositivo físico mediante *Debugging USB* o inicia el Emulador de Android (AVD).
    * Pulsa el botón "Run" (Shift + F10).

## Reflexión como Desarrollador

El desarrollo de esta aplicación me permitió afianzar conceptos clave del desarrollo front-end móvil:
1.  **Layouts y UI/UX:** Entender cómo estructurar un diseño en XML mediante restricciones (ConstraintLayout / LinearLayout) para que sea adaptable a diferentes tamaños de pantalla.
2.  **Input Validation:** Comprender la importancia de validar y sanitizar los datos que introduce el usuario (asegurando que solo sean números) antes de pasarlos a las funciones matemáticas, garantizando la estabilidad de la App.
3.  **Ciclo de vida Android:** Familiarizarme con el ecosistema de Android Studio y la conexión entre el contexto visual (Activity) y el código subyacente.
