# MasterMartini Backend

Backend REST independiente desarrollado con Java 17 y Spring Boot 3.5.7. Entrega datos demostrativos de productos y recetas para que la aplicación Android practique comunicación HTTP/JSON.

## Ejecutar

```bash
mvn spring-boot:run
```

El servicio inicia en `http://localhost:8080`.

## Endpoints

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/health` | Estado del servicio |
| GET | `/api/productos` | Listado demostrativo de productos |
| GET | `/api/recetas` | Listado demostrativo de recetas |

Las respuestas de listados contienen `servicio`, `total` y `datos`.

## Pruebas

```bash
mvn test
```

Los datos se mantienen en memoria para esta entrega académica; no se ha configurado una base de datos persistente.
