# Manual de Usuario - Quiz 3

## Desarrollador
Joan Sebastian Mejia Moreno

## Introducción
La aplicación Quiz 3 es una app móvil para Android que permite a los usuarios iniciar sesión y acceder a datos personales y componentes programados almacenados en archivos XML. La app incluye navegación entre diferentes pantallas.

## Requisitos del Sistema
- Dispositivo Android con versión 5.0 (API 21) o superior.
- Espacio de almacenamiento suficiente para la instalación.

## Instalación
1. Descarga el archivo APK de la aplicación.
2. Transfiere el APK a tu dispositivo Android.
3. Abre el administrador de archivos y selecciona el APK para instalarlo.
4. Si es necesario, permite la instalación de aplicaciones de fuentes desconocidas en la configuración de seguridad de tu dispositivo.
5. Sigue las instrucciones en pantalla para completar la instalación.

## Cómo Usar la Aplicación
1. **Inicio de Sesión**:
   - Abre la aplicación.
   - En la pantalla de login, ingresa las credenciales de prueba:
     - Usuario: admin
     - Contraseña: 1234
   - Presiona el botón "Iniciar Sesión".
   - Si las credenciales son correctas, accederás al menú principal. De lo contrario, aparecerá un mensaje de error.

2. **Menú Principal**:
   - Desde el menú, puedes seleccionar:
     - **Datos Personales**: Navega a la pantalla que muestra tus datos personales.
     - **Componentes no programados**: Navega a la pantalla que lista los componentes programados.

3. **Pantalla de Datos Personales**:
   - Muestra la siguiente información:
     - Nombre: Joan Sebastian Mejia Moreno
     - Edad: 19
     - Email: jmejia27@udi.edu.co
     - Teléfono: 3027493706

4. **Pantalla de Componentes**:
   - Lista los componentes programados con sus descripciones.
   - Puedes seleccionar un componente para ver más detalles.

5. **Navegación**:
   - Usa los botones o gestos de retroceso para navegar entre pantallas.
   - La app permite regresar al menú desde cualquier pantalla.

## Diagrama de Navegación
```
graph TD
    A[Login] --> B[Menú]
    B --> C[Datos Personales]
    B --> D[Componentes no programados]
    C --> E[Datos]
    D --> F[Componentes]
```

## Solución de Problemas
- **No puedo iniciar sesión**: Verifica que estés usando las credenciales correctas (usuario: admin, contraseña: 1234).
- **La app se cierra inesperadamente**: Asegúrate de que tu dispositivo tenga suficiente memoria y batería.
- **Datos no se muestran**: Verifica que los archivos XML estén presentes y bien formados.

## Contacto
Para soporte o preguntas, contacta al desarrollador:
- Nombre: Joan Sebastian Mejia Moreno
- Email: jmejia27@udi.edu.co
- Teléfono: 3027493706

## Notas
- Esta aplicación es para fines educativos y de demostración.
- No almacena datos reales del usuario; toda la información es estática.</content>
<parameter name="filePath">c:\Users\joan-\OneDrive\Documentos\Proyectos\QUIZ_MOVILES_3\manuales\manual_usuario.md
