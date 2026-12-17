
# 02 - The Three Pillars of Observability

<div align="center">

[![Metrics](https://img.shields.io/badge/Pillar-Metrics-E6522C?style=for-the-badge)](.)
[![Logs](https://img.shields.io/badge/Pillar-Logs-2496ED?style=for-the-badge)](.)
[![Traces](https://img.shields.io/badge/Pillar-Traces-7B61FF?style=for-the-badge)](.)

</div>

## 1. Observability vs Monitoring

Monitoring tracks predefined metrics and conditions
to identify known problems.

Observability helps engineers understand internal
system behaviour through telemetry.

Monitoring identifies symptoms.
Observability helps investigate causes.

## 2. The Three Pillars

### 2.1 Metrics

Numerical measurements describing system behaviour
over time.

Examples:
- HTTP request count
- Error rate
- Request duration
- JVM memory usage
- Active database connections

Metric types:

| Type | Description | Example |
|---|---|---|
| Counter | Cumulative increasing value | Total requests |
| Gauge | Value that increases or decreases | Active connections |
| Histogram | Distribution of measurements | Request latency |
| Summary | Application-calculated quantiles | Response duration |

### 2.2 Logs

Timestamped records describing application events.

Common logging levels:

- TRACE
- DEBUG
- INFO
- WARN
- ERROR

Modern applications should favour structured
logging and consistent event conventions.

Avoid logging sensitive information.

### 2.3 Traces

A trace represents the journey of an operation
through one or more application components.

A trace consists of spans.

Important concepts:

- Trace ID
- Span ID
- Parent span
- Child span
- Context propagation
- Sampling

## 3. Golden Signals

The four Golden Signals are:

1. Latency
2. Traffic
3. Errors
4. Saturation

They provide a useful starting point for
monitoring user-facing services.

## 4. RED Method

RED is useful for monitoring services.

- Rate: Requests per second.
- Errors: Failed requests.
- Duration: Time taken to process requests.

## 5. USE Method

USE is useful for monitoring resources.

- Utilization
- Saturation
- Errors

## 6. Telemetry Architecture

Application
|
v
Instrumentation
|
v
Collection
|
v
Storage
|
v
Visualization and Alerting

## 7. Micrometer Observation

Micrometer Observation provides an abstraction
for collecting metrics and traces.

Example:

```java
Observation.createNotStarted(
    "greeting.service",
    observationRegistry
)
.lowCardinalityKeyValue(
    "operation",
    "get_greeting"
)
.observe(() -> executeOperation());
```

Low-cardinality attributes can be used in metrics
and traces.

High-cardinality attributes are restricted to
traces.

## 8. Design Principles

| Principle | Purpose |
|---|---|
| Separation of concerns | Separate telemetry responsibilities |
| Feedback loops | Measure and continuously improve |
| Instrumentation abstraction | Avoid backend-specific coupling |
| Bounded cardinality | Control metric growth |
| Least privilege | Protect management endpoints |
| Measure what matters | Focus on useful signals |

## 9. Practical Implementation

Custom observation:

- Name: greeting.service
- Attribute: operation=get_greeting
- API: ObservationRegistry
- Metrics inspection: /actuator/metrics

Standard HTTP metrics:

- http.server.requests

## 10. Knowledge Check

1. Explain monitoring vs observability.
2. What are the three pillars?
3. What is a counter?
4. What is a gauge?
5. Why are histograms useful?
6. What is a trace?
7. What is a span?
8. Explain the four Golden Signals.
9. What is the RED methodology?
10. What is the USE methodology?
11. What is metric cardinality?
12. What is Micrometer Observation?
13. Why is context propagation important?
14. Why should we avoid high-cardinality metric labels?
