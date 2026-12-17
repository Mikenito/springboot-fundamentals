# Spring Boot Observability

<div align="center">

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Actuator](https://img.shields.io/badge/Actuator-Telemetry-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-boot)
[![Prometheus](https://img.shields.io/badge/Prometheus-Metrics-E6522C?style=for-the-badge&logo=prometheus&logoColor=white)](https://prometheus.io/)
[![Grafana](https://img.shields.io/badge/Grafana-Dashboards-F46800?style=for-the-badge&logo=grafana&logoColor=white)](https://grafana.com/)

</div>

A practical learning module covering application observability, monitoring, logging, metrics, distributed tracing, and production operations.

## Repository Structure

```ini
springboot-fundamentals/
│
├── README.md
│
├── modules/
│   │
│   ├── spring-boot-fundamentals/
│   │
│   ├── spring-data-jpa/
│   │
│   └── observability/
│       │
│       ├── README.md
│       ├── pom.xml
│       │
│       ├── docs/
│       │   ├── 01-observability-fundamentals.md
│       │   ├── 02-the-three-pillars.md
│       │   ├── 03-spring-boot-actuator.md
│       │   ├── 04-application-health.md
│       │   ├── 05-logging-fundamentals.md
│       │   ├── 06-structured-logging.md
│       │   ├── 07-metrics-fundamentals.md
│       │   ├── 08-micrometer.md
│       │   ├── 09-custom-metrics.md
│       │   ├── 10-prometheus.md
│       │   ├── 11-grafana.md
│       │   ├── 12-distributed-tracing.md
│       │   ├── 13-opentelemetry.md
│       │   ├── 14-log-correlation.md
│       │   ├── 15-alerting.md
│       │   ├── 16-slos-slas-slis.md
│       │   ├── 17-performance-monitoring.md
│       │   ├── 18-jvm-observability.md
│       │   ├── 19-kubernetes-observability.md
│       │   ├── 20-production-observability.md
│       │   └── 21-observability-testing.md
│       │
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/
│       │   │   └── resources/
│       │   │
│       │   └── test/
│       │       └── java/
│       │
│       ├── infrastructure/
│       │   ├── docker/
│       │   ├── prometheus/
│       │   ├── grafana/
│       │   ├── loki/
│       │   └── tempo/
│       │
│       └── dashboards/
│
└── ...
```

### Directory Structure

The directory structure of the repository is designed to organize the code and documentation related to Spring Boot observability. Here's a breakdown of the key components:

- `README.md`: Overview and documentation for the observability module.
- `pom.xml`: Maven configuration file for managing dependencies and build settings.
- `docs/`: Directory containing detailed documentation on various observability topics.
- `src/`: Main source code directory.
  - `main/`: Main application code.
    - `java/`: Java source files.
    - `resources/`: Resource files.
  - `test/`: Test code.
    - `java/`: Java test files.
- `infrastructure/`: Infrastructure-related configurations and scripts.
  - `docker/`: Docker configurations.
  - `prometheus/`: Prometheus monitoring configurations.
  - `grafana/`: Grafana dashboard configurations.
  - `loki/`: Loki logging configurations.
  - `tempo/`: Tempo distributed tracing configurations.
- `dashboards/`: Pre-built dashboards for visualization.


## Objectives

Understand how to instrument, monitor, troubleshoot, and operate modern Spring Boot applications.

## Technology Stack

- Java 21
- Spring Boot 4
- Spring Boot Actuator
- Micrometer
- Prometheus
- Grafana
- OpenTelemetry
- OpenTelemetry Collector
- Grafana Loki
- Grafana Tempo
- Docker
- Kubernetes

## Learning Phases

| Phase | Description |
|---|---|
| 1 | Observability Fundamentals |
| 2 | Spring Boot Instrumentation |
| 3 | Logging and Metrics |
| 4 | Distributed Tracing |
| 5 | Advanced Observability |
| 6 | Enterprise and Cloud Observability |

## Prerequisites

- Java fundamentals
- Spring Boot fundamentals
- REST API development
- Maven
- Basic Docker knowledge
- Basic understanding of distributed systems

## Running the Application

```bash
./mvnw clean verify
./mvnw spring-boot:run
```

## Application Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/v1/greetings | Example application endpoint |
| GET | /actuator/health | Application health |
| GET | /actuator/info | Application information |
| GET | /actuator/prometheus | Prometheus metrics |
| GET | /actuator/metrics | Exposed metric names |

## Documentation

See the docs directory for the complete learning
material and practical exercises.

## Learning Approach

Each topic includes:

- Theoretical concepts
- Architecture diagrams
- Implementation examples
- Design principles
- Practical exercises
- Testing
