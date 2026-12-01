# Documentación técnica — MasterMartini

## 1. Descripción
MasterMartini es una aplicación Android desarrollada en Kotlin y Jetpack Compose para explorar recetas, productos y contenido gastronómico. Esta entrega incorpora una pantalla de integraciones para demostrar consumo de una API externa y comunicación con un backend Spring Boot.

## 2. Arquitectura Android
- `data`: modelos de datos y listas demostrativas.
- `screens`: interfaz Compose de cada módulo.
- `repository`: acceso a almacenamiento local y servicios HTTP.
- `validation`: reglas de validación del perfil.
- `viewmodel`: estado y lógica de la pantalla de perfil.
- `ui/theme`: colores, tipografía y tema Material 3.
- `MainActivity`: navegación principal.

## 3. API externa: Open Food Facts
La pantalla **Integraciones** consulta el endpoint público de búsqueda de Open Food Facts:

`https://world.openfoodfacts.org/cgi/search.pl?search_terms={termino}&search_simple=1&action=process&json=1&page_size=5`

Se realiza una solicitud HTTP GET y se leen nombre del alimento, marca, código y valores nutricionales disponibles (energía, grasas y azúcares por 100 g). La búsqueda depende de conexión a Internet y de la disponibilidad del servicio externo. La información pertenece a Open Food Facts, no a Master Martini.

## 4. Backend Spring Boot
El proyecto independiente está en `backend-mastermartini/` y utiliza Java 17, Spring Boot 3.5.7 y Spring Web. Los datos son demostrativos y se mantienen en memoria; no se configuró una base de datos.

| Método | Endpoint | Uso |
|---|---|---|
| GET | `/api/health` | Verificar estado del servicio |
| GET | `/api/productos` | Obtener productos de ejemplo |
| GET | `/api/recetas` | Obtener recetas de ejemplo |

Para ejecutar: `cd backend-mastermartini` y `mvn spring-boot:run`.

La aplicación Android usa `http://10.0.2.2:8080` para acceder al host desde el emulador Android. En un teléfono físico se debe reemplazar esa dirección por la IP local del computador que ejecuta Spring Boot, manteniendo ambos dispositivos en la misma red Wi-Fi. El firewall debe permitir el puerto 8080.

## 5. Pruebas unitarias
Las pruebas locales de Android están en `app/src/test/`. `PerfilValidatorTest` comprueba perfil válido, nombre vacío, nombre corto, correo inválido y campos de selección obligatorios. Para ejecutarlas desde Android Studio: abrir la clase y seleccionar Run, o ejecutar `gradlew test` en la raíz del proyecto.

El backend incluye pruebas de integración de endpoints en `backend-mastermartini/src/test/`. Ejecutar `mvn test` dentro de esa carpeta.

## 6. Generar APK firmado
1. En Android Studio, seleccionar **Build > Generate Signed Bundle / APK**.
2. Elegir **APK** y continuar.
3. Crear un nuevo Key store (guardar el archivo fuera del repositorio y respaldarlo en un lugar seguro).
4. Completar alias y contraseñas; no compartirlas ni subir el keystore a GitHub.
5. Seleccionar variante `release` y finalizar.
6. Localizar el APK en `app/release/` (Android Studio muestra la ruta al terminar).
7. Instalarlo en un dispositivo de prueba y verificar apertura, navegación e integraciones.

La firma debe realizarse en el equipo del desarrollador. No se incluye un keystore ni contraseñas en este repositorio.

## 7. Consideraciones y limitaciones
- El backend usa listas en memoria: los datos se reinician al detener el proceso.
- Open Food Facts es una fuente externa independiente y puede no devolver nutrición para todos los productos.
- El cliente Android apunta por defecto al emulador (`10.0.2.2`). Para dispositivo físico se debe ajustar `backendBaseUrl` en `IntegracionesRepository`.
- `usesCleartextTraffic` está habilitado para permitir HTTP local durante la demostración del backend. Para despliegue público se recomienda HTTPS y deshabilitar tráfico sin cifrar.
- El módulo de integración presenta resultados de la API y del backend en una pantalla de demostración; los catálogos originales de la app permanecen intactos.
