# Customer Service

<div align="center">

[![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring WebFlux](https://img.shields.io/badge/Spring-WebFlux-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://docs.spring.io/spring-framework/reference/web/webflux.html)
[![Prometheus](https://img.shields.io/badge/Prometheus-Metrics-E6522C?style=for-the-badge&logo=prometheus&logoColor=white)](https://prometheus.io/)

</div>

The customer service is a sample Spring Boot WebFlux application returning in-memory customer data. It listens on port `8082` by default and is reachable through the gateway at `/api/customers/**`.

## Run and test

The Maven project targets Java 17 and also runs on Java 21. From this directory:

```bash
./mvnw spring-boot:run
./mvnw test
```

Set `SERVER_PORT` to override the listening port. No service-specific environment variables are required.

## API and monitoring endpoints

| Method | Path | Purpose |
|---|---|---|
| `GET` | `/api/customers` | Returns the sample customer list |
| `GET` | `/api/customers/{id}` | Returns a sample customer |
| `GET` | `/actuator/health` | Health status |
| `GET` | `/actuator/prometheus` | Prometheus-formatted application metrics |

Actuator web endpoints are configured with `include: "*"`. This is suitable only for local learning because it exposes management endpoints broadly. Do not expose this service publicly without restricting and securing Actuator.

To run the service and gateway together in containers, use the Compose instructions in the [cloud module README](../README.md). The service can also be started locally with Maven while the gateway runs locally; in that case, the gateway destination should be `http://localhost:8082`.
