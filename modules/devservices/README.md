# Spring Boot Development-Time Services

This learning area demonstrates two ways to provide external services during development and testing without requiring a manually maintained local database installation:

1. **Spring Boot Docker Compose** starts services described in a Compose file when you run the application and can derive supported connection details from those services.
2. **Testcontainers** starts disposable containerized dependencies for automated tests, so integration tests can exercise a real service in an isolated environment.

These approaches share Docker as a runtime but solve different problems. Docker Compose DevServices is for running an application locally; Testcontainers is for repeatable test setup. Neither is a production deployment strategy.

## Modules

| Module | What you will learn | Main entry point |
|---|---|---|
| [`springboot-docker`](springboot-docker/README.md) | Spring Boot's Docker Compose integration, service connections, PostgreSQL, and a Grafana LGTM OpenTelemetry backend | `springboot-docker` application |
| [`springboot-testcontainers`](springboot-testcontainers/README.md) | PostgreSQL integration tests using Spring Boot Testcontainers support and `@ServiceConnection` | `SpringbootTestcontainersApplicationTests` |

## Which approach should I use?

| Need | Use |
|---|---|
| Start dependencies while running the app on your workstation | Docker Compose integration |
| Give each test run a fresh, isolated database | Testcontainers |
| Run a dependency without Docker | A separately managed service and explicit connection settings |
| Deploy the application | A deployment platform/orchestrator and externally managed services |

The Compose integration can reuse a developer-managed Compose stack instead of managing its lifecycle, but then the application and that stack must agree on connection details. Testcontainers generally owns the test container lifecycle and is intended to keep tests self-contained.

## Prerequisites

- JDK 21 (the projects use Java 21 and Spring Boot 4.2.1).
- Docker Engine with a working Docker Compose plugin (`docker compose version`).
- Network access to pull the PostgreSQL and Grafana LGTM images the first time.
- Maven Wrapper is included in each module; a separate Maven installation is not required.

Docker must be running and reachable by the current user. On Windows, Docker Desktop with Linux container support is commonly used. On Linux, ensure the Docker daemon is running and the user has permission to access it.

## Run and test

Run commands in the module you want to use. For the Docker Compose module, see its README for a repository-root invocation: its current Compose file setting is relative to the repository root.

```powershell
cd modules\devservices\springboot-testcontainers
.\mvnw.cmd test
```

```bash
cd modules/devservices/springboot-testcontainers
./mvnw test
```

Use the corresponding module's wrapper to run its application or tests. The wrapper downloads the Maven version declared by that module's wrapper properties as needed.

## Useful concepts

- **Compose file discovery and lifecycle:** Spring Boot's `spring-boot-docker-compose` integration detects a Compose file and can start/stop its services as part of application lifecycle. Lifecycle behavior and file selection are configurable; see the Docker module guide.
- **Service connections:** For supported services, Spring Boot can create connection details from the running container rather than requiring a manually supplied host and port. A service connection is not the same thing as automatic application discovery of arbitrary services.
- **Test lifecycle:** Testcontainers manages containers for tests and can make their connection details available to Spring. Container startup requires Docker even if the application itself runs directly on the host.
- **Reproducibility:** Prefer explicit image versions for team and CI environments. The sample Compose and Testcontainers configurations use `postgres:latest` (and the Compose file uses `grafana/otel-lgtm:latest`), which can change between runs.
- **Local-only credentials:** Sample database credentials are deliberately simple and must not be reused for shared or production environments.

## Troubleshooting

- **Docker connection errors:** Check that Docker is running, the CLI can run `docker info`, and the configured Docker context is available to the process running Maven.
- **Image pull failures:** Confirm registry connectivity, then try pulling the image named in the module's Compose file or test configuration.
- **Unexpected ports:** Compose entries that publish a container port without specifying a host port receive an automatically assigned host port. Use Spring Boot service connections where supported; for manually configured endpoints, explicitly publish the intended host port and ensure it is not already occupied.
- **Compose file not found:** The Compose module explicitly configures a **`repository-root-relative`** path. Run it from the repository root as documented in that module, or change the property to a path appropriate to your working directory.
- **Tests pass locally but not in CI:** Ensure the CI runner has a supported Docker daemon and that the test process can reach it. Some hosted/containerized CI environments require additional Docker-in-Docker or socket configuration.
- **Containers remain after an interrupted run:** Inspect the containers with `docker ps` and stop only the specific containers or Compose project you started. Normal Spring Boot and Testcontainers shutdown should clean up managed resources.

## Further reading

- [Spring Boot Docker Compose support](https://docs.spring.io/spring-boot/reference/features/dev-services.html#features.dev-services.docker-compose)
- [Spring Boot Testcontainers support](https://docs.spring.io/spring-boot/reference/testing/testcontainers.html)
- [Testcontainers for Java](https://java.testcontainers.org/)
- [Docker Compose documentation](https://docs.docker.com/compose/)
