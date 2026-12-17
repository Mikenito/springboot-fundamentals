# Spring Cloud Gateway Learning Module

<div align="center">

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Cloud](https://img.shields.io/badge/Spring-Cloud%20Gateway-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-cloud-gateway)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://www.docker.com/)

</div>

This module contains three independent Spring Boot applications: an API gateway, a user service, and a customer service. The gateway routes HTTP requests to the services. The services return sample data and expose Actuator/Micrometer metrics for monitoring.

| Module | Description | 
|---|---|
| [`api-gateway`](modules/cloud/springboot-cloud-gateway/api-gateway) | Spring Cloud Gateway routes |
| [`user-service`](modules/cloud/springboot-cloud-gateway/user-service) | User API, health indicators, and metrics |
| [`customer-service`](modules/cloud/springboot-cloud-gateway/customer-service) | Customer API and Prometheus metrics |

## Cloud Architecture

```text
Client
  │
  ▼
API Gateway :8080
  ├── /api/users/**     → User Service :8081
  └── /api/customers/** → Customer Service :8082
                                    │
                                    ▼
                    Actuator Prometheus metrics
                                    │
                                    ▼
                         Prometheus :9090
                                    │
                                    ▼
                           Grafana :3000
```


## Applications and ports

| Application | Default host port | Main endpoints |
|---|---:|---|
| API gateway | `8080` | `/api/users/**`, `/api/customers/**`, `/api/payments/**` |
| User service | `8081` | `/api/users`, `/api/users/{id}`, `/actuator/health`, `/actuator/prometheus` |
| Customer service | `8082` | `/api/customers`, `/api/customers/{id}`, `/actuator/health`, `/actuator/prometheus` |

The payment route is configured in the gateway, but this repository does not currently include a payment-service application or a Compose service for it.

More detail:

- [API gateway](api-gateway/README.md)
- [User service](user-service/README.md)
- [Customer service](customer-service/README.md)
- [Prometheus and Grafana](docker/README.md)

## Tools

- **JDK 21** is suitable for all three applications. The customer service targets Java 17; it can also run on Java 21.
- **Maven Wrapper** builds and runs each service independently.
- **Docker Desktop and Docker Compose** run the services together using the Compose file in this directory.
- **Postman** (optional) can execute the prepared gateway and service requests.
- **Prometheus and Grafana** (optional) collect and display service metrics.
- **IntelliJ IDEA** or another Java IDE (optional).

## Run the services in Docker

From the repository root:

```bash
docker compose -f modules/cloud/springboot-cloud-gateway/docker-compose.yaml up -d --build
docker compose -f modules/cloud/springboot-cloud-gateway/docker-compose.yaml ps
```

Run the gateway on Linux by setting its dependencies:

```bash
export USER_SERVICE_URL="http://localhost:8081"
export CUSTOMER_SERVICE_URL="http://localhost:8082"

cd modules/cloud/springboot-cloud-gateway/api-gateway
./mvnw spring-boot:run
```

The Compose network injects these base URLs into the gateway:

| Variable | Compose value |
|---|---|
| `USER_SERVICE_URL` | `http://user-service:8081` |
| `CUSTOMER_SERVICE_URL` | `http://customer-service:8082` |

These are Docker DNS names and are valid only from containers on the Compose network. Rebuild/recreate the gateway after changing its application configuration:

```bash
docker compose -f modules/cloud/springboot-cloud-gateway/docker-compose.yaml up -d --build --force-recreate api-gateway
```

View logs and stop the app stack:

```bash
docker compose -f modules/cloud/springboot-cloud-gateway/docker-compose.yaml logs -f api-gateway
docker compose -f modules/cloud/springboot-cloud-gateway/docker-compose.yaml down
```

## Run on Linux

Start the user service, customer service, and gateway as separate processes (for example, in separate Linux terminals). Start the services first, then the gateway. From each service's project directory:

```bash
./mvnw spring-boot:run
```

When running the gateway directly on Windows, set the dependency URLs to the host ports in the same terminal before starting it:

```bash
export USER_SERVICE_URL="http://localhost:8081"
export CUSTOMER_SERVICE_URL="http://localhost:8082"
cd modules/cloud/springboot-cloud-gateway/api-gateway
./mvnw spring-boot:run
```

Set `JAVA_HOME` when Java is not detected automatically. Use `SERVER_PORT` to override a service's configured port. `PAYMENT_SERVICE_URL` defaults to `http://localhost:8083`; set it only if a payment service is available.

Do not use `localhost` as the dependency URL from a gateway container: inside a container, localhost refers to that container, not the Windows host or a sibling service.

## Try the APIs

```bash
curl http://localhost:8080/api/users
curl http://localhost:8080/api/customers
curl http://localhost:8081/actuator/prometheus
curl http://localhost:8082/actuator/prometheus
```

The user route currently matches `/api/users/**`, while its `RewritePath` filter is configured for `/public/api/users/...`. Therefore requests using the configured `/api/users/...` path are forwarded unchanged, and the `/public/api/users/...` prefix does not currently match that route. Update the route predicate and filter together if a public-prefix rewrite is intended.

## Environment variables

| Variable | Purpose | Default |
|---|---|---|
| `USER_SERVICE_URL` | User-service base URL used by the gateway | `http://localhost:8081` |
| `CUSTOMER_SERVICE_URL` | Customer-service base URL used by the gateway | `http://localhost:8082` |
| `PAYMENT_SERVICE_URL` | Payment-service base URL used by the gateway | `http://localhost:8083` |
| `SERVER_PORT` | Spring Boot server port override | Port configured in each service |
| `JAVA_HOME` | Local Java installation used by Maven Wrapper | Must point to an installed JDK |

## Monitoring

From the repository root, start the Prometheus/Grafana stack:

```bash
docker compose -f modules/cloud/springboot-cloud-gateway/docker/docker-compose-observability.yaml up -d
```

Prometheus is at `http://localhost:9090`; check **Status → Targets** and verify service targets are **UP**. Grafana is at `http://localhost:3000`; its local Compose defaults are `admin` / `admin`. Configure Grafana's Prometheus data source URL as `http://prometheus:9090`. Change the default Grafana credentials before using it beyond local development.

The user service currently exposes all Actuator HTTP endpoints, including environment/configuration details. Keep these sample applications and monitoring tools on a trusted local network; do not expose them publicly without appropriate security configuration.
