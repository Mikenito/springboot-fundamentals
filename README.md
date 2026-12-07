# Spring Boot Fundamentals

A learning workspace with independent Spring Boot applications demonstrating core Spring Boot, Spring MVC, Spring Security, Spring Cloud Gateway, Actuator, and Prometheus/Grafana monitoring.

## Project layout

| Directory | Application / purpose |
|---|---|
| `.` | Minimal Spring Boot application (`springboot-fundamentals`) |
| `modules/web/springboot-webmvc` | REST endpoint and Spring MVC fundamentals |
| `modules/security/springboot-security` | Spring Security starter and default security behavior |
| `modules/cloud/springboot-cloud-gateway/api-gateway` | Spring Cloud Gateway MVC routes |
| `modules/cloud/springboot-cloud-gateway/user-service` | User API, Actuator, custom health indicator, and Prometheus metrics |
| `modules/cloud/springboot-cloud-gateway/customer-service` | Customer API, Actuator, and Prometheus metrics |
| `modules/cloud/springboot-cloud-gateway/docker` | Prometheus and Grafana Compose setup |
| `postman` | API request collections and local/mock environments |

Each directory containing a `pom.xml` is a standalone Maven project. The root project does not aggregate or build the modules underneath it. See each module's README for its endpoints and run instructions.

## Tools

| Tool | Purpose |
|---|---|
| JDK 21 | Compile and run the projects; the customer service targets Java 17 and also runs on Java 21 |
| Maven Wrapper | Runs the Maven version declared by the repository without requiring a global Maven installation |
| Docker Desktop with Docker Compose | Builds and runs the cloud services and the optional monitoring stack |
| Postman (optional) | Imports the API collections to exercise endpoints using the supplied environments |
| Prometheus and Grafana (optional) | Prometheus scrapes Actuator metrics; Grafana queries Prometheus and visualizes them |
| IntelliJ IDEA or another Java IDE (optional) | Project editing, running, and debugging |

On Windows, set `JAVA_HOME` to a JDK installation and ensure `%JAVA_HOME%\bin` is on `PATH`. For example, in the current PowerShell session:

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
java -version
```

Adjust the path to the JDK installed on your machine. Maven Wrapper downloads Maven 3.10.0 when needed.

## Build and test

Run Maven commands from the project directory you want to build:

```powershell
.\mvnw.cmd test
.\mvnw.cmd package
```

For example, to test the MVC module:

```powershell
Set-Location modules\web\springboot-webmvc
.\mvnw.cmd test
```

Use the same commands from `modules\security\springboot-security`, `modules\cloud\springboot-cloud-gateway\api-gateway`, `...\customer-service`, or `...\user-service` to test those individual projects.

## Run applications

Start an individual app from its project directory:

```powershell
.\mvnw.cmd spring-boot:run
```

The root application, MVC app, and security app use port `8080` by default, so run them separately unless you configure different ports. In the cloud module, the gateway listens on `8080`, the user service on `8081`, and the customer service on `8082`.

To run the cloud services together in Docker, from this repository root:

```powershell
docker compose -f modules\cloud\springboot-cloud-gateway\docker-compose.yaml up -d --build
docker compose -f modules\cloud\springboot-cloud-gateway\docker-compose.yaml ps
```

Stop them with:

```powershell
docker compose -f modules\cloud\springboot-cloud-gateway\docker-compose.yaml down
```

The gateway API is available at `http://localhost:8080`; direct service URLs are `http://localhost:8081` and `http://localhost:8082`. The cloud module README explains how to select service URLs when running the gateway on the host instead of in Docker.

## Environment variables

| Variable | Used by | Default / example | Purpose |
|---|---|---|---|
| `JAVA_HOME` | Local Java and Maven commands | Path to installed JDK 21 | Selects the Java installation |
| `SERVER_PORT` | Any Spring Boot app | Port configured by that app | Overrides the application's listening port |
| `USER_SERVICE_URL` | API gateway | `http://localhost:8081` outside Docker; `http://user-service:8081` in Compose | User-service base URL |
| `CUSTOMER_SERVICE_URL` | API gateway | `http://localhost:8082` outside Docker; `http://customer-service:8082` in Compose | Customer-service base URL |
| `PAYMENT_SERVICE_URL` | API gateway | `http://localhost:8083` | Payment route base URL; no payment service is included in the current Compose stack |
| `GF_SECURITY_ADMIN_USER` | Grafana Compose service | `admin` | Grafana initial admin username |
| `GF_SECURITY_ADMIN_PASSWORD` | Grafana Compose service | `admin` | Grafana initial admin password; replace for any non-local use |

The Compose file supplies the Docker service-name values for the gateway. When launching the gateway directly on Windows, set its dependencies to host URLs in the same terminal before starting it:

```powershell
$env:USER_SERVICE_URL = "http://localhost:8081"
$env:CUSTOMER_SERVICE_URL = "http://localhost:8082"
Set-Location modules\cloud\springboot-cloud-gateway\api-gateway
.\mvnw.cmd spring-boot:run
```

Do not use `localhost` for a dependency from inside a container: it refers to that container itself. Compose service names such as `user-service` resolve within the Compose network.

Postman collection variables are separate from operating-system environment variables. The supplied local environment uses `webmvc_url`, `gateway_url`, `user_service_url`, and `customer_service_url`; see [`postman/README.md`](postman/README.md).

## Security and local-development notes

These are learning applications. Some Actuator configurations expose all web endpoints, including sensitive environment/configuration information. Keep these services on trusted local networks and do not publish them as-is. The sample Grafana credentials are for local use only.
