# MasterMartini 🍰

MasterMartini es una aplicación móvil enfocada en el mundo de la gastronomía, especialmente en áreas como la pastelería, panadería, chocolatería y heladería.

Su objetivo es facilitar el acceso a recetas, información de productos y contenido educativo, ofreciendo una experiencia sencilla para quienes trabajan o tienen interés en el rubro gastronómico.

## ¿Qué puedes hacer en la aplicación?

- **Recetas:** explorar preparaciones, consultar ingredientes, seguir instrucciones y compartir recetas.
- **Productos:** buscar productos y conocer sus características y usos recomendados.
- **Perfil de usuario:** registrar información personal, tipo de negocio e intereses gastronómicos, con validaciones y almacenamiento local.
- **Cámara:** tomar fotografías de preparaciones y visualizarlas en la aplicación.
- **Videos y cursos:** explorar secciones de contenido educativo gastronómico.

La aplicación también cuenta con navegación animada, mensajes interactivos y una interfaz desarrollada para facilitar su uso.

## Tecnologías utilizadas

- Kotlin y Jetpack Compose
- Material Design 3
- ViewModel y DataStore
- Android Studio

## Cómo ejecutar

Clona el repositorio, abre la carpeta del proyecto en Android Studio, sincroniza Gradle y ejecútalo en un emulador o dispositivo Android compatible.

## Desarrollo

**Desarrollador:** Tomás Madrid

**Asignatura:** Desarrollo de Aplicaciones Móviles

*MasterMartini es un prototipo basado en un caso de estudio. Las recetas, productos y contenidos educativos son demostrativos y no representan material oficial de Master Martini.*
## Integraciones y evaluación técnica

- **API externa:** consulta de alimentos y datos nutricionales mediante Open Food Facts desde la pantalla Integraciones.
- **Backend:** proyecto Spring Boot independiente en `backend-mastermartini/`, con endpoints REST para productos, recetas y estado del servicio.
- **Pruebas:** pruebas unitarias de validación de perfil en `app/src/test/` y pruebas de endpoints en el backend.
- **Documentación:** consultar `DOCUMENTACION_TECNICA.md` para arquitectura, endpoints, ejecución, pruebas y generación del APK firmado.
