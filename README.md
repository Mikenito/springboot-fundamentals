# Spring Boot Fundamentals

<div align="center">

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-Wrapper-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://www.docker.com/)
[![Prometheus](https://img.shields.io/badge/Prometheus-Metrics-E6522C?style=for-the-badge&logo=prometheus&logoColor=white)](https://prometheus.io/)
[![Grafana](https://img.shields.io/badge/Grafana-Dashboards-F46800?style=for-the-badge&logo=grafana&logoColor=white)](https://grafana.com/)

<img src="https://skillicons.dev/icons?i=java,spring,maven,docker,postman,prometheus,grafana,idea,linux,kubernetes" alt="Technology icons" />

**A practical workspace for learning Spring Boot, Spring MVC, Security, AOP, Cloud Gateway, Actuator, and observability.**

</div>

## Learning Modules

| Module | Description |
|---|---|
| [`springboot-fundamentals`](.) | Minimal Spring Boot application |
| [`springboot-webmvc`](modules/web/springboot-webmvc) | REST controllers and Spring MVC |
| [`springboot-security`](modules/security/springboot-security) | Spring Security and default security behavior |
| [`demo-aop`](modules/aop/demo-aop) | Aspect-oriented programming with Spring |
| [`springboot-observability`](modules/observability/springboot-observability) | Actuator, health, metrics, and Prometheus |
| [`api-gateway`](modules/cloud/springboot-cloud-gateway/api-gateway) | Spring Cloud Gateway routes |
| [`user-service`](modules/cloud/springboot-cloud-gateway/user-service) | User API, health indicators, and metrics |
| [`customer-service`](modules/cloud/springboot-cloud-gateway/customer-service) | Customer API and Prometheus metrics |
| [`docker`](modules/cloud/springboot-cloud-gateway/docker) | Prometheus and Grafana Compose setup |
| [`postman`](postman) | API collections and local/mock environments |

> [!NOTE]
> Each directory containing a `pom.xml` is an independent Maven project. The root project does not aggregate or build the modules underneath it.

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

## Prerequisites

- JDK 21 or a compatible JDK
- Linux shell
- Maven Wrapper included in each project
- Docker Engine with Docker Compose
- IntelliJ IDEA or another Java IDE
- Postman, optionally for API testing

Set `JAVA_HOME` when Java is not automatically detected:

```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"

java -version
```

Adjust the path to the JDK installed on your Linux distribution.

## Build and Test

Run Maven commands from the project directory you want to build:

```bash
./mvnw test
./mvnw package
```

Example:

```bash
cd modules/web/springboot-webmvc
./mvnw test
```

Use the same commands from the security, AOP, observability, gateway, user, and customer service projects.

## Run an Application

Start an individual application from its project directory:

```bash
./mvnw spring-boot:run
```

For example:

```bash
cd modules/observability/springboot-observability
./mvnw spring-boot:run
```

The observability application is available at:

- `http://localhost:8080`
- `http://localhost:8080/actuator/health`
- `http://localhost:8080/actuator/prometheus`

The root application, MVC application, security application, gateway, and observability application use port `8080` by default. Run applications separately unless you configure different ports.

## Run the Cloud Stack

Start all cloud services:

```bash
docker compose -f modules/cloud/springboot-cloud-gateway/docker-compose.yaml up -d --build
```

Check the running services:

```bash
docker compose -f modules/cloud/springboot-cloud-gateway/docker-compose.yaml ps
```

Available services:

| Service | URL |
|---|---|
| API Gateway | http://localhost:8080 |
| User Service | http://localhost:8081 |
| Customer Service | http://localhost:8082 |

Stop the stack:

```bash
docker compose -f modules/cloud/springboot-cloud-gateway/docker-compose.yaml down
```

## Start Monitoring

Start the monitoring stack:

```bash
docker compose -f modules/cloud/springboot-cloud-gateway/docker/docker-compose-observability.yaml up -d
```

| Tool | URL |
|---|---|
| Prometheus | http://localhost:9090 |
| Grafana | http://localhost:3000 |

Grafana defaults to `admin` / `admin`. Change these credentials before using the stack outside local development.

## Environment Variables

| Variable | Purpose | Default |
|---|---|---|
| `JAVA_HOME` | Java installation used by Maven | Installed JDK path |
| `SERVER_PORT` | Spring Boot server port | Application-specific |
| `USER_SERVICE_URL` | User-service URL used by the gateway | `http://localhost:8081` |
| `CUSTOMER_SERVICE_URL` | Customer-service URL used by the gateway | `http://localhost:8082` |
| `PAYMENT_SERVICE_URL` | Reserved payment-service URL | `http://localhost:8083` |
| `GF_SECURITY_ADMIN_USER` | Grafana admin username | `admin` |
| `GF_SECURITY_ADMIN_PASSWORD` | Grafana admin password | `admin` |

Run the gateway on Linux by setting its dependencies:

```bash
export USER_SERVICE_URL="http://localhost:8081"
export CUSTOMER_SERVICE_URL="http://localhost:8082"

cd modules/cloud/springboot-cloud-gateway/api-gateway
./mvnw spring-boot:run
```

Do not use `localhost` as a dependency URL from inside a container. Containers refer to themselves through `localhost`; use Compose service names such as `user-service` on the Compose network.

Postman collection variables are separate from operating-system environment variables. The supplied local environment uses `webmvc_url`, `gateway_url`, `user_service_url`, and `customer_service_url`; see [`postman/README.md`](postman/README.md).

## Local Development Notes

> [!WARNING]
> These are learning applications. Some Actuator configurations expose potentially sensitive environment and configuration information. Keep services on trusted local networks and do not publish them as-is.
