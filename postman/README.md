# Postman Collections

<div align="center">

[![Postman](https://img.shields.io/badge/Postman-API%20Collections-FF6C37?style=for-the-badge&logo=postman&logoColor=white)](https://www.postman.com/)
[![Native Git](https://img.shields.io/badge/Format-Native%20Git-F05032?style=for-the-badge&logo=git&logoColor=white)](https://learning.postman.com/docs/use/native-git/sync/)

</div>

The `collections` directory contains requests for the Spring MVC and cloud applications. `environments` contains local URL variables and blank environment templates.

> [!IMPORTANT]
> These files use Postman's Native Git resource format. Use Postman's local-folder/Git integration rather than importing individual YAML files as Collection JSON.

## Open and use the collections in Postman

Use the Postman desktop app with Native Git support:

1. Open a workspace in Postman, then choose **Local Files** → **Open Folder** and select this repository's root directory (the directory containing `postman` and `.postman`).
2. In Local mode, open a collection from the Collections sidebar. The repository has `springboot-fundamentals` and `springboot-fundamentals-api`.
3. Select the `springboot-fundamentals-local` environment from the environment selector in the top-right of the workbench.
4. Start the relevant Spring Boot app(s), open a request, and select **Send**.

### Local variables

| Variable | Default | Used for |
|---|---|---|
| `webmvc_url` | `http://localhost:8080` | Spring MVC module |
| `gateway_url` | `http://localhost:8080` | Cloud API gateway |
| `user_service_url` | `http://localhost:8081` | Direct user-service requests |
| `customer_service_url` | `http://localhost:8082` | Direct customer-service requests |

The MVC app and gateway both use port `8080`, so run only one on that port at a time. Direct service URLs work when services run locally or when Docker Compose publishes their ports.

The other environment files are templates: `springboot-fundamentals-local-1.environment.yaml` and `springboot-fundamentals-local-2.environment.yaml` are blank local environments, and `springboot-fundamentals-mock.environment.yaml` is a blank mock environment. Set their base URL values before using requests that reference them.

### Connect to a Postman Cloud workspace

The root `.postman/resources.yaml` maps local collection and environment paths to Postman Cloud resource IDs. To sync with that workspace, sign in with an account that has access, open the repository folder in Postman, and connect the folder to the matching workspace when prompted. Use **Local** mode to edit the repository files; use the workspace's sync controls to pull cloud changes or push local resources. Native Git also uses the Git repository/branch, so commit and push changes through your normal Git workflow.

The resource IDs are workspace-specific. Don't replace them with a personal workspace mapping in a shared change. If you don't have access to the mapped workspace, you can still work with the collection files locally; connect them to a workspace you control only if you intend to change the mapping.

For current UI and Native Git instructions, see [Import data into Postman](https://learning.postman.com/docs/getting-started/importing-and-exporting/importing-data/) and [Sync local and cloud elements with Native Git](https://learning.postman.com/docs/use/native-git/sync/).

## Add or update requests

Treat the files under `postman/` as source-controlled API artifacts:

1. Add a request under the appropriate collection and service folder. Follow neighboring `*.request.yaml` files: include `$kind: http-request`, a descriptive `name`, `url`, HTTP `method`, and `order`; add headers, query parameters, body, or scripts only when needed.
2. Use environment variables for host-specific base URLs, for example `{{user_service_url}}/api/users`. Avoid hard-coding `localhost` into every request. If adding a new base URL, add the same variable to the environment(s) that should support that request and document its default above.
3. Keep requests grouped by API/service. When adding a new collection or collection folder, follow the existing layout and add the corresponding `.resources/definition.yaml` marker; use the existing collection as a template.
4. If useful, add a saved response example alongside the request under `.resources/<request-name>.resources/examples/`, following the existing `*.example.yaml` format.
5. In Postman Local mode, verify the request appears in the intended collection, select the appropriate environment, and send it against a running service. Check the URL, method, and expected response.
6. Review the changed request, example, and environment files in Git. Commit them with the application/API change so the collection stays in step with the code.

For a new API route, update both the application and its request definition. If the route is accessed through the gateway, verify the gateway request as well as (when useful) a direct service request.

## Collections included

- **Web MVC:** `GET /api/v1/hello` and `GET /api/v1/hello?name=World`.
- **API gateway:** requests for users and customers through port `8080`.
- **User service:** list users, retrieve a user, and inspect its Actuator endpoints.
- **Customer service:** list customers, retrieve a customer, and inspect its Actuator endpoints.

See the [workspace README](../README.md) for running applications and the [cloud module README](../modules/cloud/springboot-cloud-gateway/README.md) for Docker and gateway configuration.
