# Spring Boot Security

This standalone Spring Boot application is a starting point for exploring Spring Security. It includes the Security and Spring MVC starters but currently has no custom security configuration or application controllers.

## Requirements and tools

- **JDK 21**
- **Maven Wrapper** (Maven 3.10.0 is downloaded automatically if needed)
- **IntelliJ IDEA** or another Java IDE (optional)

## Run and test

From this directory:

```powershell
.\mvnw.cmd spring-boot:run
.\mvnw.cmd test
```

By default, the application listens on port `8080`. Use `SERVER_PORT` to choose another port if another local app is already using it:

```powershell
$env:SERVER_PORT = "8085"
.\mvnw.cmd spring-boot:run
```

## Default security behavior

Because Spring Security is on the classpath and this project has not defined a `SecurityFilterChain`, Spring Boot applies its default security configuration. Requests are protected by HTTP Basic authentication and a default user is created. The generated password is printed in the application startup log; use username `user` and that generated password when prompted by the browser or client.

There are no project-specific credentials or other application environment variables configured. Do not treat the generated development credentials as production authentication.

See the [workspace README](../../../README.md) for shared setup, module overview, and tool information.
