# MINSA-DENGUE · Sala Situacional Diaria (HU001)

Backend de microservicios con Spring Boot 4 + Spring Cloud 2025.1 (Java 21).

| Tipo | Servicio | Puerto | Base de datos |
|---|---|---|---|
| Infraestructura | DemoMSConfig (Config Server) | 8888 | — |
| Infraestructura | DemoMSEureka (Service Discovery) | 8761 | — |
| Infraestructura | DemoMSGateway (API Gateway, CORS, Swagger UI) | **8080** | — |
| Negocio | DemoMSCasos | 8081 | PostgreSQL `dengue_casos` |
| Negocio | DemoMSDemografia | 8082 | MySQL `dengue_demografia` |
| Negocio | DemoMSMatrices (OpenFeign → Casos) | 8083 | MongoDB `dengue_matrices` |

La configuración de cada servicio está en `DemoMSConfig/src/main/resources/configurations/`.
Documentación de la API: [docs/API.md](docs/API.md) · Swagger UI: http://localhost:8080/swagger-ui.html ·
Colección Insomnia: [docs/insomnia-minsa-dengue.json](docs/insomnia-minsa-dengue.json)

## 1. Docker Compose (recomendado)

```bash
mvn -DskipTests package          # empaqueta los 6 jar
docker compose up -d --build     # bases de datos + 6 servicios
docker compose ps                # todos deben quedar "healthy" (~1-2 min)
```

- Gateway http://localhost:8080 · Eureka http://localhost:8761 · Config http://localhost:8888
- Bases desde el host: PostgreSQL `localhost:5433`, MySQL `localhost:3307`, MongoDB `localhost:27018`
  (puertos distintos a los por defecto para no chocar con instalaciones locales).
- Detener: `docker compose down` (añadir `-v` borra también los datos).

## 2. Kubernetes (Docker Desktop)

Requiere *Settings → Kubernetes → Enable Kubernetes* en Docker Desktop y las imágenes construidas
con `docker compose build`. Detenga antes Docker Compose, porque el Gateway también usa el puerto 8080.

```bash
docker compose down
kubectl apply -k k8s/
kubectl -n minsa-dengue get pods -w      # esperar READY 1/1
```

El Gateway queda en http://localhost:8080 (Service `LoadBalancer`). Eliminar: `kubectl delete -k k8s/`.

## 3. Ejecución local sin contenedores

Requiere PostgreSQL, MySQL y MongoDB locales (valores por defecto en los YAML de `DemoMSConfig`).
Arranque en este orden: Config → Eureka → Casos / Demografia / Matrices → Gateway.

```bash
java -jar DemoMSConfig/target/DemoMSConfig-0.0.1-SNAPSHOT.jar
# ...y lo mismo con los demás módulos
```

## Frontend

El portal Angular (`http://localhost:4200`) usa `environment.url = http://localhost:8080`.
El Gateway permite ese origen por CORS (`CORS_ALLOWED_ORIGINS`).
