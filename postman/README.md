# Postman requests

The `collections` directory contains request examples for the Spring MVC and cloud applications. `environments` contains local URL variables and blank environment templates. The repository-level `.postman/resources.yaml` maps the local collections and environment to Postman workspace resources.

## Local environment variables

Select `springboot-fundamentals-local` when exercising services running on the host or exposed through Docker Compose:

| Variable | Default | Used for |
|---|---|---|
| `webmvc_url` | `http://localhost:8080` | Spring MVC module |
| `gateway_url` | `http://localhost:8080` | Cloud API gateway |
| `user_service_url` | `http://localhost:8081` | Direct user-service requests |
| `customer_service_url` | `http://localhost:8082` | Direct customer-service requests |

The MVC app and gateway both use port `8080` by default, so only one can run on that port at a time. Choose the corresponding URL variable for the app currently running. If the gateway runs directly on Windows, its downstream service URLs must also use `localhost` URLs; inside Docker, the gateway instead uses Compose service names.

`springboot-fundamentals-local-1.environment.yaml` and `springboot-fundamentals-local-2.environment.yaml` are blank local templates. `springboot-fundamentals-mock.environment.yaml` is a blank mock environment; populate its base URLs if using it.

## Requests included

- **Web MVC:** `GET /api/v1/hello` and `GET /api/v1/hello?name=World`.
- **API gateway:** requests for users and customers through port `8080`.
- **User service:** list users, retrieve a user, and inspect its Actuator endpoints.
- **Customer service:** list customers, retrieve a customer, and inspect its Actuator endpoints.

Use the direct service variables to bypass the gateway when diagnosing connectivity. If the direct request works but the gateway request fails, check the gateway route and its `USER_SERVICE_URL` / `CUSTOMER_SERVICE_URL` environment.

See the [workspace README](../README.md) for running applications and the [cloud module README](../modules/cloud/springboot-cloud-gateway/README.md) for Docker and gateway configuration.
