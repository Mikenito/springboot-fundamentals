# Springboot MVC Fundamentals

### This is a Spring Boot MVC project that demonstrates the fundamentals of building a web application using Spring Boot and Spring MVC.

## Concepts

#### @SpringBootApplication is a convenience annotation that combines @Configuration, @EnableAutoConfiguration, and @ComponentScan. It is used to mark the main class of a Spring Boot application.
* It's a combination of three annotations
1. **@SpringBootConfiguration**: indicates that the class provides Spring Boot application configuration
2. **@EnableAutoConfiguration**: enables Spring Boot's auto-configuration mechanism, which automatically configures the application based on the dependencies present in the classpath
3. **@ComponentScan**: enables component scanning, allowing Spring to discover and register beans in the application context(package hierarchy)

SpringApplication.run() bootstraps the application, creates the Spring application context, performs auto-configuration and starts the embedded web server when using Spring MVC

## Understanding the Spring Ecosystem [The Spring Family](https://www.helloimlixin.com/post/spring-framework-the-big-picture?utm_source=chatgpt.com)
There are three main components in the Spring ecosystem:
1. **Spring Framework**: The core framework that provides features like IOC, Dependency Injection, Aspect-Oriented Programming, and transaction management. It serves as the foundation for building Java applications.
2. **Spring Boot**: A framework that simplifies the development of Spring applications by providing opinionated defaults, auto-configuration, and embedded servers. It allows developers to create standalone, production-ready applications with minimal configuration.
3. **Spring Projects**: A collection of projects built on top of the Spring Framework, each serving a specific purpose. Some popular Spring projects include:
   - **Spring Data**: Provides abstractions and implementations for working with databases and data access technologies.
   - **Spring Security**: Offers authentication, authorization, and security features for applications.
   - **Spring Cloud**: A set of tools and libraries that facilitate the development of distributed systems and microservices. It provides features like service discovery, configuration management, circuit breakers, and messaging.
![img.png](img.png)

## Core Spring Boot Features
There are six features offered by Spring Boot that make it easier to develop Spring applications:
1. **Auto-Configuration**: Spring Boot automatically configures the application based on the dependencies present in the classpath. It eliminates the need for manual configuration and reduces boilerplate code.
    - For example, if you include the Spring Web dependency, Spring Boot will automatically configure:
      - An embedded Tomcat web server 
      - Request mapping infrastructure
      - HTTP message converters
      - DispatcherServlet
2. **Starter Dependencies**: Spring Boot provides a set of starter dependencies that bundle commonly used libraries and configurations. These starters simplify dependency management and allow developers to quickly add functionality to their applications.
   - For example, the `spring-boot-starter-web` starter includes dependencies for building web applications, such as Spring MVC, Jackson for JSON processing, and an embedded Tomcat server.
3. **Embedded Servers**: Spring Boot includes embedded servers (such as Tomcat, Jetty, or Undertow) that allow developers to package their applications as self-contained executable JAR files. This eliminates the need for deploying applications to external servers and simplifies the deployment process.
4. **Externalized Configuration**: Spring Boot allows developers to externalize configuration properties, making it easy to customize application behavior without modifying the code. Configuration can be provided through properties files, YAML files, environment variables, or command-line arguments.
5. **Actuator**: Spring Boot Actuator provides production-ready features for monitoring and managing applications. It exposes endpoints that provide information about the application's health, metrics, environment, and more. Actuator endpoints can be accessed via HTTP or JMX.
6. **Testing Support**: Spring Boot provides testing support with utilities and annotations that simplify writing unit tests and integration tests for Spring applications. It includes features like test slicing, mock environments, and test-specific configurations.

## What happens when a Spring Boot application starts?
When a Spring Boot application starts, several key steps occur to initialize the application context and prepare the application for handling requests. Here's a high-level overview of what happens during the startup process:
1. **Bootstrap**: The application starts by invoking the `main` method of the main class annotated with `@SpringBootApplication`. This triggers the Spring Boot bootstrap process.
2. **SpringApplication Initialization**: The `SpringApplication` class is responsible for initializing the application. It performs tasks such as setting up the application context, loading configuration properties, and preparing the environment.
3. **Auto-Configuration**: Spring Boot's auto-configuration mechanism kicks in. It scans the classpath for dependencies and automatically configures beans and components based on the detected libraries. This eliminates the need for manual configuration and reduces boilerplate code.
4. **Component Scanning**: Spring Boot performs component scanning to discover and register beans in the application context. It scans the package hierarchy of the main class and its sub-packages for classes annotated with `@Component`, `@Service`, `@Repository`, and other stereotype annotations.
5. **Application Context Creation**: Spring Boot creates the application context, which is a container that holds all the beans and manages their lifecycle. The application context is responsible for dependency injection and provides access to the configured beans.
6. **Embedded Server Initialization**: If the application is a web application, Spring Boot initializes the embedded server (such as Tomcat, Jetty, or Undertow) and configures it to handle incoming HTTP requests. The server is started and listens for requests on the specified port.
7. **DispatcherServlet Setup**: Spring Boot sets up the `DispatcherServlet`, which acts as the front controller for handling incoming requests. It receives requests, delegates them to the appropriate controllers, and manages the request-response lifecycle.
8. **Application Ready**: Once the application context is fully initialized, the application is considered ready to handle requests. The embedded server is running, and the application can respond to incoming HTTP requests.

## Run and test

This is a standalone Maven project requiring JDK 21. From this directory, run:

```powershell
.\mvnw.cmd spring-boot:run
.\mvnw.cmd test
```

The application listens on port `8080` by default. Override it with Spring Boot's `SERVER_PORT` environment variable, for example `$env:SERVER_PORT = "8085"` in PowerShell.

## Endpoints

| Method | Path | Purpose |
|---|---|---|
| `GET` | `/api/v1/hello` | Returns a welcome JSON response |
| `GET` | `/api/v1/hello?name=World` | Returns a personalized welcome response |
| `GET` | `/actuator/health` | Health status |
| `GET` | `/actuator/info` | Application information |

Only the health and info Actuator endpoints are exposed over HTTP in this module's configuration. Try the application with:

```powershell
curl.exe http://localhost:8080/api/v1/hello
curl.exe "http://localhost:8080/api/v1/hello?name=World"
```

## Tools and configuration

- **JDK 21** runs and compiles the application.
- **Maven Wrapper** runs the repository-pinned Maven version; a separate Maven install is not required.
- **Postman** is optional; the root `postman` directory contains a request for both hello routes.
- **IntelliJ IDEA** or another Java IDE is optional.

There are no module-specific environment variables other than `SERVER_PORT`. See the [workspace README](../../../README.md) for shared setup and build details.
