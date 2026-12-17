# Prometheus and Grafana for the Cloud Services

<div align="center">

[![Prometheus](https://img.shields.io/badge/Prometheus-9090-E6522C?style=for-the-badge&logo=prometheus&logoColor=white)](http://localhost:9090)
[![Grafana](https://img.shields.io/badge/Grafana-3000-F46800?style=for-the-badge&logo=grafana&logoColor=white)](http://localhost:3000)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://www.docker.com/)

</div>

This directory contains a separate Docker Compose stack for Prometheus and Grafana. Prometheus scrapes the user and customer Actuator endpoints on the Linux host. Start the cloud services first so their host ports are available.

## Files

| File | Purpose |
|---|---|
| `docker-compose-observability.yaml` | Starts Prometheus on port `9090` and Grafana on port `3000` |
| `prometheus.yml` | Scrapes `host.docker.internal:8081` (user service) and `host.docker.internal:8082` (customer service) |
| `winhost-prometheus.yml` | Alternative scrape config for Prometheus running in WSL; replace `<WINHOST_IP>` with the Windows host IP |

The Prometheus configs use the `/actuator/prometheus` path. The services need Actuator and the Prometheus registry dependency. The supplied configs set a one-second scrape interval on the job (overriding the global 15-second interval).

## Start and stop

From this directory:

```bash
docker compose -f docker-compose-observability.yaml up -d
docker compose -f docker-compose-observability.yaml ps
docker compose -f docker-compose-observability.yaml logs -f prometheus
docker compose -f docker-compose-observability.yaml down
```

Open Prometheus at `http://localhost:9090`. On **Status → Targets**, both service targets should be **UP**. Use the query bar to run `up`, a metric such as `jvm_memory_used_bytes`, or `{__name__=~".+"}` to find series by any metric name.

Open Grafana at `http://localhost:3000`. Add a Prometheus data source with URL `http://prometheus:9090` (the Compose service name, from within the Compose network). The Compose file sets `GF_SECURITY_ADMIN_USER=admin` and `GF_SECURITY_ADMIN_PASSWORD=admin`; use only for local learning and change before any broader use.

## Linux Host Networking

For Docker Desktop on Windows, `host.docker.internal` resolves to the Windows host. Confirm the application endpoints are available before checking Prometheus:

```bash
curl http://localhost:8081/actuator/prometheus
curl http://localhost:8082/actuator/prometheus
```

If Prometheus runs in WSL rather than Docker, use `winhost-prometheus.yml` with the Prometheus `--config.file` option. Replace `<WINHOST_IP>` with the host address reachable from WSL. In WSL, the default gateway can often be found with:

```bash
ip route show | grep -i default | awk '{ print $3}'
```

This Compose stack has no dependency on the application Compose stack and can be run separately. Avoid starting it together with `user-service/docker/docker-compose.yaml`: both stacks claim host ports `9090` and `3000` and container names `prometheus` and `grafana`.

See the [cloud module README](../README.md) for running the services and the [user-service monitoring README](../user-service/docker/README.md) for the alternative single-service setup.
