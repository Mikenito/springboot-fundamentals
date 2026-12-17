# User-Service Monitoring Stack

<div align="center">

[![Prometheus](https://img.shields.io/badge/Prometheus-9090-E6522C?style=for-the-badge&logo=prometheus&logoColor=white)](http://localhost:9090)
[![Grafana](https://img.shields.io/badge/Grafana-3000-F46800?style=for-the-badge&logo=grafana&logoColor=white)](http://localhost:3000)

</div>

This directory contains an alternative Prometheus and Grafana Docker Compose stack for monitoring the user service running on the Linux host. It is separate from the cloud module's multi-service observability stack.

## Files

| File | Purpose |
|---|---|
| `docker-compose.yaml` | Starts Prometheus on port `9090` and Grafana on port `3000` |
| `prometheus.yml` | Scrapes `host.docker.internal:8081/actuator/prometheus` |
| `winhost-prometheus.yml` | Alternative scrape target for Prometheus running in WSL; replace `<WINHOST_IP>` with the Windows host IP |

The user service must be running on port `8081` with Actuator and Micrometer's Prometheus registry enabled. Check the endpoint directly:

```bash
curl http://localhost:8081/actuator/prometheus
```

## Start and stop

Run these commands from this directory:

```bash
docker compose up -d
docker compose ps
docker compose logs -f prometheus
docker compose down
```

Open Prometheus at `http://localhost:9090`, then check **Status → Targets** for the `spring-boot-fundamentals` target. Try `up` or `{__name__=~".+"}` in the Prometheus query bar.

Open Grafana at `http://localhost:3000` and add a Prometheus data source at `http://prometheus:9090`. Local Compose credentials are `admin` / `admin` (`GF_SECURITY_ADMIN_USER` and `GF_SECURITY_ADMIN_PASSWORD`); change them before using beyond local development.

`host.docker.internal` is for Docker Desktop on Windows. If Prometheus itself runs in WSL, use `winhost-prometheus.yml` and replace `<WINHOST_IP>` with the Windows host IP reachable from WSL. One way to inspect WSL's default gateway is:

```bash
ip route show | grep -i default | awk '{ print $3}'
```

Do not run this stack at the same time as `modules/cloud/springboot-cloud-gateway/docker/docker-compose-observability.yaml`; they use the same ports and container names. For the setup that scrapes both cloud services, see that directory's [README](../../docker/README.md).
