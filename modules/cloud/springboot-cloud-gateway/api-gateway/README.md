# API Gateway

<div align="center">

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Cloud](https://img.shields.io/badge/Spring-Cloud%20Gateway-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-cloud-gateway)

</div>

Spring Cloud Gateway MVC routes requests to the user and customer services. It is an independent Spring Boot application and listens on port `8080` by default.

## Run and test

This project targets Java 21. From this directory:

```bash
./mvnw spring-boot:run
./mvnw test
```

For host execution, start the target services on ports `8081` and `8082` first. The gateway defaults to `localhost` URLs for host-based development. When using Docker Compose, the Compose service definition overrides the URLs with Docker network names.

## Routes

| Method | Gateway path | Destination |
|---|---|---|
| `GET` | `/api/users/**` | User service, default `http://localhost:8081` |
| Any | `/api/customers/**` | Customer service, default `http://localhost:8082` |
| Any | `/api/payments/**` | Payment service, default `http://localhost:8083` |

`USER_SERVICE_URL`, `CUSTOMER_SERVICE_URL`, and `PAYMENT_SERVICE_URL` override the corresponding destination URLs. Example for the Windows host:

```bash
export USER_SERVICE_URL="http://localhost:8081"
export CUSTOMER_SERVICE_URL="http://localhost:8082"
./mvnw spring-boot:run
```

Inside Docker, use the Compose service names, for example `http://user-service:8081`; do not use `localhost` for a sibling container. The root cloud module's Compose file supplies the user and customer URLs.

The user route currently matches `/api/users/**`, while the rewrite filter matches `/public/api/users/...`. The rewrite therefore does not apply to the currently matched `/api/users/...` requests, and `/public/api/users/...` does not match the route. Adjust the predicate and rewrite filter together if that prefix translation is intended.

There is no payment service in the current project/Compose setup. Requests to `/api/payments/**` will fail until a reachable service is provided and `PAYMENT_SERVICE_URL` is set appropriately.

See the [cloud module README](../README.md) for Docker setup, integration examples, and shared tools.
