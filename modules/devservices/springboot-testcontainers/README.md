# Spring Boot Testcontainers

This standalone Spring Boot project demonstrates using **Testcontainers** to start a real PostgreSQL database for integration tests. The database runs in a Docker container, and Spring Boot's Testcontainers integration can derive JDBC connection details from the container using `@ServiceConnection`.

Unlike the sibling Docker Compose module, this setup is intended for automated tests. It does not configure a database for an ordinary application launch.

## What this module demonstrates

- Java 21, Spring Boot 4.2.1, and Spring Data JPA.
- PostgreSQL as a disposable test dependency.
- Testcontainers' PostgreSQL module and JUnit Jupiter integration.
- Spring Boot's `spring-boot-testcontainers` support and `@ServiceConnection`.
- A JDBC integration test that creates and queries a table in the running container.

The application has no production database URL in `application.yaml`; the datasource is supplied by test configuration. The main application should not be expected to start successfully outside tests unless you configure an external datasource separately.

## Prerequisites

- JDK 21.
- Docker Engine running and accessible to the Maven test process.
- Network access to pull `postgres:latest` the first time (unless the image is already cached).

Docker must remain available while the tests run. This module does not require the Spring Boot Docker Compose dependency or a `compose.yaml` file.

## Run the tests

From this module directory:

```powershell
.\mvnw.cmd test
```

```bash
./mvnw test
```

The `establishConnectionTest` runs `select 1`. The fixture setup in `populateMockDataIntoTable` verifies the PostgreSQL container is running, creates a `users` table, and inserts a sample row; `queryUserDatabaseRecord` reads and verifies that row. Tests use the database container rather than an in-memory substitute.

`contextLoads` is currently annotated with `@Disabled`, so it is intentionally skipped. The other test methods are the active examples.

## How the container is connected

The project includes the test-scoped dependencies `spring-boot-testcontainers`, `testcontainers-junit-jupiter`, and `testcontainers-postgresql`. Test-scoped dependencies keep container tooling out of the normal runtime artifact.

There are two demonstrated configuration styles:

1. `TestcontainersConfiguration` defines a PostgreSQL container as a Spring `@Bean`, annotated with `@ServiceConnection`. Spring Boot manages it with the test application context and provides the matching connection details.
2. `CustomTestcontainerConfig` declares a static container field annotated with Testcontainers' `@Container` and Spring Boot's `@ServiceConnection`. `@ImportTestcontainers` imports this container declaration into the test.

The test class currently imports **both** styles. In a real test suite, normally choose one lifecycle/configuration style per database to avoid starting redundant PostgreSQL containers and to keep ownership clear. The bean style is useful when the container should follow the Spring context lifecycle; the `@Container` style is familiar when using the JUnit Jupiter Testcontainers extension. Spring Boot's `@ServiceConnection` lets supported service types provide connection details without manually copying a random mapped port into `spring.datasource.*`.

The `TestSpringbootTestcontainersApplication` launcher shows another option: `SpringApplication.from(...).with(TestcontainersConfiguration.class)` can start the app with its container configuration for development or manual inspection. This is separate from the test lifecycle; use a running Docker daemon and stop that process cleanly when done.

## Container lifetime and repeatability

Testcontainers starts containers on demand and cleans them up when the owning test/context lifecycle ends. Test execution can be slower on first run while Docker downloads the image. Containers and data are not intended to persist between independent test runs; seed the data each test run or test fixture rather than relying on prior local state.

The sample uses `postgres:latest`. Pin an explicit PostgreSQL version for more repeatable local and CI results, especially when database behavior matters to assertions. Avoid fixed host-port mappings for parallel tests; Testcontainers selects available ports and service connections resolve the actual mapping.

## Troubleshooting

- **Could not find a valid Docker environment:** Start Docker, run `docker info`, and verify the Maven process uses a Docker context or socket it can access.
- **Image pull or registry timeout:** Check registry access and credentials, or pull the configured image before running tests.
- **Datasource connection failure:** Verify the test imports a container configuration and that its container is annotated with `@ServiceConnection`. Check that the selected Testcontainers module matches the database driver and container type.
- **Tests interfere with each other:** Avoid sharing mutable database state. Prefer isolated schemas/containers or explicit setup and cleanup, and do not import two container declarations for the same dependency unless that is deliberate.
- **CI fails although local tests pass:** Confirm the runner offers a compatible Docker daemon to the test process. Containerized runners may need Docker socket access or a supported remote daemon configuration.
- **Unexpected image behavior:** Replace `latest` with a known version and use that same version locally and in CI.

## Key files

| File | Purpose |
|---|---|
| `pom.xml` | JPA runtime dependencies and test-scoped Spring Boot/Testcontainers dependencies |
| `src/test/java/.../TestcontainersConfiguration.java` | Spring-managed PostgreSQL container bean and service connection |
| `src/test/java/.../config/CustomTestcontainerConfig.java` | JUnit-managed container declaration example |
| `src/test/java/.../SpringbootTestcontainersApplicationTests.java` | Integration tests and sample database setup |
| `src/test/java/.../TestSpringbootTestcontainersApplication.java` | Optional application launcher with container configuration |
| `src/main/resources/application.yaml` | Application name; no standalone datasource configuration |

For the local-running alternative, see [`springboot-docker`](../springboot-docker/README.md). For an overview of both approaches, see the [DevServices module guide](../README.md).
