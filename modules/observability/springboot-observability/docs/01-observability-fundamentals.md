
# 01 - Observability Fundamentals

<div align="center">

[![Observability](https://img.shields.io/badge/Topic-Observability-4C7BF4?style=for-the-badge)](.)
[![Level](https://img.shields.io/badge/Level-Fundamentals-6DB33F?style=for-the-badge)](.)

</div>

## 1. Introduction

Observability is the ability to understand the internal
state and behaviour of a system by examining the data
it produces externally.

It helps engineers understand:

- What is happening inside an application?
- Why is an application behaving unexpectedly?
- Where is a performance bottleneck?
- Which component is failing?
- How does a request move across services?

## 2. Observability vs Monitoring

Monitoring involves tracking predefined metrics,
events and conditions to identify known problems.

Observability goes further by helping engineers
investigate unexpected behaviour and understand
the internal state of a system.

### Monitoring example

An alert indicates that API response time has
exceeded 2 seconds.

### Observability example

An engineer investigates the slow API and discovers:

- The API calls another service.
- The downstream service is slow.
- A database query is consuming most of the time.
- The query is missing an appropriate index.

Monitoring helps identify the symptom.

Observability helps investigate the cause.

## 3. The Three Pillars

### Metrics

Numerical measurements describing application
behaviour over time.

Examples:

- HTTP request count.
- Request duration.
- Error rate.
- CPU utilization.
- JVM memory consumption.

### Logs

Timestamped records describing application events.

Examples:

- Application started.
- Payment processed.
- Database connection failed.
- Authentication rejected.

### Traces

Records showing the journey of an individual
request across application components.

Examples:

- API Gateway received request.
- Order Service processed request.
- Payment Service authorized payment.
- Database persisted the order.

## 4. Instrumentation

Instrumentation is the process of adding mechanisms
that capture useful telemetry from an application.

Instrumentation can be:

- Automatic.
- Library-based.
- Manual.

Examples include:

- Spring Boot Actuator.
- Micrometer.
- OpenTelemetry.
- Structured application logging.

## 5. Observability Architecture

A typical observability architecture consists of:

1. Applications generating telemetry.
2. Instrumentation collecting telemetry.
3. Collectors processing and transporting telemetry.
4. Backends storing telemetry.
5. Visualization and alerting platforms.

## 6. Design Principles

| Principle | Application |
|---|---|
| Separation of concerns | Separate application code from monitoring infrastructure |
| SRP | Separate HTTP handling from business logic |
| Dependency Injection | Inject services/dependencies instead of manually constructing them |
| Least privilege | Expose only necessary management endpoints |
| YAGNI | Introduce infrastructure when it becomes necessary |

## 7. Practical Implementation

Application endpoint:

GET /api/v1/greetings

Health endpoint:

GET /actuator/health

Information endpoint:

GET /actuator/info
