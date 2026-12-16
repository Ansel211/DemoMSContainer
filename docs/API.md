# API · MINSA-DENGUE Sala Situacional Diaria (HU001)

Todas las peticiones pasan por el **API Gateway: `http://localhost:8080`**.

- **Swagger UI (los 3 servicios):** http://localhost:8080/swagger-ui.html (elegir el servicio en el desplegable de arriba a la derecha)
- **OpenAPI JSON:** `/api/casos/v3/api-docs`, `/api/demografia/v3/api-docs`, `/api/matrices/v3/api-docs`
- **Insomnia:** *Import* → [`insomnia-minsa-dengue.json`](insomnia-minsa-dengue.json). Variable `base_url` = `http://localhost:8080`.
  También se puede importar directamente desde la URL de OpenAPI de cada servicio.

## Endpoints

### Casos (`DemoMSCasos`, PostgreSQL)

| Método | Ruta | Descripción | Respuestas |
|---|---|---|---|
| GET | `/api/casos?departamento=` | Lista casos; sin filtro o `NACIONAL` = todos | 200 |
| GET | `/api/casos/resumen?departamento=` | KPIs: casosTotales, confirmados, probables, recuperados, casosGestantes, fallecidos | 200 |
| GET | `/api/casos/{id}` | Un caso | 200, 400, 404 |
| POST | `/api/casos` | Registra un caso | 201, 400 |
| PUT | `/api/casos/{id}` | Reemplaza un caso | 200, 400, 404 |
| DELETE | `/api/casos/{id}` | Elimina un caso | 204, 404 |

Campos: `departamento`*, `anio`* (2000–2100), `semanaEpidemiologica`* (1–53), `confirmados`* ≥0, `probables`* ≥0,
`recuperados` ≥0, `gestantes` ≥0, `fallecidos` ≥0, `fechaCorte` (`yyyy-MM-dd`). *obligatorio

### Demografía (`DemoMSDemografia`, MySQL)

| Método | Ruta | Descripción | Respuestas |
|---|---|---|---|
| GET | `/api/demografia?diris=` | Lista; `diris` filtra por coincidencia parcial | 200 |
| GET | `/api/demografia/{id}` | Un indicador | 200, 400, 404 |
| POST | `/api/demografia` | Registra un indicador | 201, 400 |
| PUT | `/api/demografia/{id}` | Reemplaza un indicador | 200, 400, 404 |
| DELETE | `/api/demografia/{id}` | Elimina un indicador | 204, 404 |

Campos: `dirisGeresaDiresa`*, `cursoVida`* (`NIÑO`, `ADOLESCENTE`, `JOVEN`, `ADULTO`, `ADULTO MAYOR`),
`sexo`* (`M`/`F`), `confirmados`*, `probables`*, `fallecidos`* ≥0, `tasaIncidencia` ≥0 (por 100 000 hab.),
`letalidad` 0–100 (%). `cursoVida` y `sexo` se guardan en mayúsculas.

### Matrices (`DemoMSMatrices`, MongoDB)

| Método | Ruta | Descripción | Respuestas |
|---|---|---|---|
| GET | `/api/matrices?departamento=` | Lista; sin filtro o `NACIONAL` = todas | 200 |
| GET | `/api/matrices/consolidado-casos?departamento=` | Nº de matrices + resumen pedido a DemoMSCasos (OpenFeign + Eureka) | 200, 503 |
| GET | `/api/matrices/{id}` | Una matriz (id = ObjectId) | 200, 404 |
| POST | `/api/matrices` | Registra una matriz | 201, 400 |
| PUT | `/api/matrices/{id}` | Reemplaza una matriz | 200, 400, 404 |
| DELETE | `/api/matrices/{id}` | Elimina una matriz | 204, 404 |

Campos: `departamento`*, `anio`*, `tipo`* (`CONFIRMADOS`, `PROBABLES`, `FALLECIDOS`),
`casosPorSemana`* (claves `SE1`…`SE53`, valores ≥0). **`total` lo calcula el servidor** (se ignora si se envía).

## Formato de error

Todos los errores (microservicios y Gateway) tienen la misma forma; el portal muestra `message`:

```json
{
  "timestamp": "2026-12-16T17:25:38.310Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Datos inválidos: El departamento es obligatorio; ...",
  "path": "/api/casos",
  "errores": { "departamento": "El departamento es obligatorio" }
}
```

| Código | Cuándo |
|---|---|
| 400 | Validación (`errores` por campo), JSON mal formado, id con tipo incorrecto |
| 404 | El recurso no existe, o la ruta no existe |
| 503 | El microservicio aún no está registrado en Eureka o no responde (Gateway), o DemoMSCasos no responde al consolidado |

## Datos de prueba

Al arrancar con la base vacía, cada servicio inserta datos **ficticios** (32 casos, 60 indicadores, 12 matrices).
Desactivar con `APP_SEED_ENABLED=false`.

## CORS

Solo el Gateway responde cabeceras CORS. Orígenes permitidos: `CORS_ALLOWED_ORIGINS`
(por defecto `http://localhost:4200`; varios separados por coma). Los microservicios no deben usar `@CrossOrigin`.
