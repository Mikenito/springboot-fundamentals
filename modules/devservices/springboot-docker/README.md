# Spring Boot Docker Compose DevServices

This standalone Spring Boot application demonstrates using **Spring Boot's Docker Compose integration** to start development dependencies and connect the application to them. It defines a PostgreSQL database and Grafana LGTM (Loki, Grafana, Tempo, and Mimir/Prometheus-compatible observability components) in [`compose.yaml`](compose.yaml).

This is a local-development example, not a production Compose deployment. The Compose integration is supplied by the optional runtime dependency `spring-boot-docker-compose`; Docker Compose must be installed and running on the machine that starts the application.

## What this module demonstrates

- Spring Boot 4.2.1 with Java 21, Spring MVC, Spring Data JPA, and Actuator.
- Spring Boot's Docker Compose development-time integration, enabled by the `spring-boot-docker-compose` dependency.
- PostgreSQL as the application's JPA database. The Compose service supplies `mydatabase`, `myuser`, and the sample password `secret`.
- A Grafana LGTM container as an OpenTelemetry backend.
- OTLP metrics and logs configuration, the OpenTelemetry Logback appender, and Actuator endpoint exposure.

There are no domain controllers or entities in this starter example. Its focus is development infrastructure and observability wiring.

## Prerequisites

- JDK 21.
- Docker Engine and Docker Compose v2 (`docker compose version`).
- Permission for Docker to pull `postgres:latest` and `grafana/otel-lgtm:latest`.

The first launch needs network access to the image registries. Container startup and image downloads can make the first launch slower than subsequent launches.

## Run the application

The `spring.docker.compose.file` setting in `src/main/resources/application.yml` is `./compose.yaml`, relative to the module working directory. Run from this module's directory:

```powershell
cd modules\devservices\springboot-docker
.\mvnw.cmd spring-boot:run
```

```bash
cd modules/devservices/springboot-docker
./mvnw spring-boot:run
```

The application starts on port `8080`. Spring Boot detects the configured Compose file and manages its services as part of the application lifecycle. By default, services started by the integration are stopped when the application shuts down. Stop with `Ctrl+C`; inspect the active containers with `docker compose -f modules/devservices/springboot-docker/compose.yaml ps`.

Avoid starting a second Compose instance manually for the same project while the application is managing it.

## How service connections work

The Compose file declares a `postgres` service. Spring Boot recognizes supported service types and uses service-connection details to configure the application, avoiding the need to hard-code the database host and dynamically assigned port. The database is available inside the container as `mydatabase` with the sample username `myuser`.

Compose publishes PostgreSQL's container port using `ports: - '5432'` without choosing a host port. Docker therefore selects an available host port. This is intentional for the PostgreSQL service connection, which can resolve the running container's actual mapped port. Do not assume it is always host port `5432`.

The `grafana-lgtm` service publishes its OTLP HTTP port on host port `4318`, matching the configured logs endpoint `http://localhost:4318/v1/logs`. Its other port-only entries receive automatically assigned host ports. Inspect actual mappings with `docker compose -f compose.yaml ps` before accessing Grafana or another LGTM endpoint from the host.

## Observability configuration

`src/main/resources/application.yml` configures:

- Actuator web endpoints: `health`, `info`, `metrics`, `prometheus`, and `loggers`.
- OTLP metrics export with a one-second step.
- OTLP log export to `http://localhost:4318/v1/logs`.
- An OpenTelemetry resource service instance ID of `springboot-docker`.
- DEBUG logging for Micrometer's OTLP registry.

The application uses `spring-boot-starter-opentelemetry` and the OpenTelemetry Logback appender. `OtelLogConfig` installs the configured OpenTelemetry SDK into the Logback appender. The LGTM container's Grafana UI is normally served on `http://localhost:3000` when that port is mapped to the same host port; with the current port-only mapping, inspect Docker's published port first (`docker compose ... ps`).

Only expose Actuator endpoints and observability ports on trusted networks. The current endpoint set is useful for learning and should be reviewed and restricted before any non-local deployment.

## Build and test

Run from the repository root:

```powershell
.\mvnw.cmd -f modules\devservices\springboot-docker\pom.xml test
.\mvnw.cmd -f modules\devservices\springboot-docker\pom.xml package
```

```bash
./mvnw -f modules/devservices/springboot-docker/pom.xml test
./mvnw -f modules/devservices/springboot-docker/pom.xml package
```

The integration test loads the application context. The Docker Compose dependency is optional and runtime-scoped; tests do not represent a Testcontainers-backed database integration test. For containerized database tests, see [`springboot-testcontainers`](../springboot-testcontainers/README.md).

## Configuration and troubleshooting

- `spring.docker.compose.file`: explicitly identifies the Compose file. Its relative path is resolved from the application's working directory, not from the YAML file's directory.
- Compose lifecycle behavior can be tuned with `spring.docker.compose.lifecycle-management`; Spring Boot also supports disabling Compose integration for a particular run with `spring.docker.compose.enabled=false`.
- If startup reports that Compose cannot be found, verify `docker compose version`, the configured Compose path, and the working directory.
- If PostgreSQL startup or connection fails, inspect `docker compose ... logs postgres`; confirm Docker is healthy and the image is available.
- If OTLP export is unavailable, inspect the LGTM service logs and confirm host port `4318` is available. The other container ports are not necessarily published on the same host port.
- Use a pinned PostgreSQL and LGTM image tag for consistent team/CI behavior. `latest` is convenient for exploration but not reproducible.
- The database credentials in the Compose file are public sample values for local learning only. Do not reuse them for shared environments.

## Key files

| File | Purpose |
|---|---|
| `pom.xml` | Spring Boot starters, Docker Compose integration, PostgreSQL driver, and OpenTelemetry dependencies |
| `compose.yaml` | PostgreSQL and Grafana LGTM development services |
| `src/main/resources/application.yml` | Compose file path, Actuator, and OTLP settings |
| `src/main/java/.../config/OtelLogConfig.java` | Installs the OpenTelemetry Logback appender |

For general background and a comparison with test-scoped containers, see the [DevServices module guide](../README.md).
