# User Service

<div align="center">

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring-Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Prometheus](https://img.shields.io/badge/Prometheus-Metrics-E6522C?style=for-the-badge&logo=prometheus&logoColor=white)](https://prometheus.io/)

</div>

The user service is a sample Spring Boot MVC application returning in-memory user data. It listens on port `8081` by default and is reachable through the gateway at `/api/users/**`.

## Run and test

This project targets Java 21. From this directory:

```bash
./mvnw spring-boot:run
./mvnw test
```

Set `SERVER_PORT` to override the listening port. No service-specific environment variables are required.

## API and monitoring endpoints

| Method | Path | Purpose |
|---|---|---|
| `GET` | `/api/users` | Returns the sample user list |
| `GET` | `/api/users/{id}` | Returns a sample user |
| `GET` | `/actuator/health` | Health status, including the custom user health indicator |
| `GET` | `/actuator/prometheus` | Prometheus-formatted application metrics |

Requests to the user endpoints update custom Micrometer counter and timer metrics. Call an endpoint a few times, then query `/actuator/prometheus` or Prometheus to see the collected series.

Actuator is configured to expose all web endpoints, including environment/configuration details. This is appropriate only for local learning. Do not expose the service publicly without restricting and securing Actuator.

## Docker monitoring files

The [`docker`](docker/README.md) directory has a separate Compose setup for Prometheus and Grafana plus Windows-host Prometheus configurations. It is an alternative monitoring setup to the cloud module's [`docker`](../docker/README.md) directory; do not start both stacks at once because both use ports `9090` and `3000` and the same container names.

For the complete gateway/service Compose stack and shared service environment variables, see the [cloud module README](../README.md).
