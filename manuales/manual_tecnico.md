# Manual Técnico - Quiz 3

## Desarrollador
Joan Sebastian Mejia Moreno

## Descripción de la Aplicación
La aplicación Quiz 3 es una app móvil para Android que permite a los usuarios iniciar sesión y navegar a través de diferentes secciones de datos almacenados en archivos XML. La app incluye pantallas para login, menú, datos personales y componentes programados, con navegación fluida entre ellas.

## Tecnologías Utilizadas
- **Lenguaje de Programación**: Java
- **Framework**: Android SDK (API mínima recomendada: 21)
- **Estructura del Proyecto**: Gradle (build.gradle.kts)
- **Almacenamiento de Datos**: Archivos XML locales en res/xml/
- **IDE Recomendado**: Android Studio

## Arquitectura de la Aplicación
La aplicación sigue una arquitectura simple basada en Activities para cada pantalla, con navegación mediante Intents. Los datos se cargan desde archivos XML utilizando parsers como XmlPullParser.

### Pantallas Principales
1. **LoginActivity**: Pantalla de inicio de sesión con campos para usuario y contraseña.
2. **MenuActivity**: Menú principal que carga opciones desde menu.xml.
3. **DatosPersonalesActivity**: Muestra datos personales cargados desde datos_personales.xml.
4. **ComponentesActivity**: Lista componentes programados desde componentes.xml.

### Navegación
- Inicio: LoginActivity
- Login exitoso → MenuActivity
- MenuActivity → DatosPersonalesActivity (al seleccionar "Datos Personales")
- MenuActivity → ComponentesActivity (al seleccionar "Componentes no programados")
- DatosPersonalesActivity → Pantalla de detalle (Datos)
- ComponentesActivity → Pantalla de detalle (Componentes)

### Archivos XML
- **menu.xml**: Define las opciones del menú (e.g., "Datos Personales", "Componentes no programados").
- **datos_personales.xml**: Contiene información personal del usuario (e.g., nombre, edad, etc.).
- **componentes.xml**: Lista de componentes programados con descripciones.

## Instalación y Configuración
1. **Requisitos Previos**:
   - Android Studio instalado.
   - JDK 8 o superior.
   - Dispositivo Android o emulador con API 21+.

2. **Pasos de Instalación**:
   - Clona el repositorio: `git clone <url-del-repo>`
   - Abre el proyecto en Android Studio.
   - Sincroniza Gradle.
   - Ejecuta la app en un emulador o dispositivo conectado.

3. **Configuración**:
   - Asegúrate de que los archivos XML estén en `app/src/main/res/xml/`.
   - Verifica permisos en AndroidManifest.xml (e.g., internet si es necesario).

## Desarrollo y Pruebas
- **Compilación**: Usa `./gradlew build` para compilar.
- **Pruebas Unitarias**: Ejecuta `./gradlew test` para tests en `app/src/test/`.
- **Pruebas Instrumentadas**: Ejecuta `./gradlew connectedAndroidTest` para tests en dispositivo.
- **Depuración**: Usa Logcat en Android Studio para logs.

## Dependencias
- AndroidX Libraries (AppCompat, ConstraintLayout, etc.)
- Ninguna librería externa adicional en este proyecto básico.

## Notas Adicionales
- La app asume que los XML están bien formados; implementa validación si es necesario.
- Para futuras expansiones, considera migrar a Fragments o Jetpack Navigation.
- Fecha de desarrollo: 2025.

## Diagrama de Flujo
```
graph TD
    A[Login] --> B[Menu]
    B --> C[Datos Personales]
    B --> D[Componentes no programados]
    C --> E[Datos]
    D --> F[Componentes]
```
