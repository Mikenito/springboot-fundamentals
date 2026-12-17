# Observability Source Layout

<div align="center">

[![Feature](https://img.shields.io/badge/Architecture-Feature%20Oriented-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/)

</div>

## Directory Structure

```ini
observability/
│
├── README.md
├── pom.xml
│
├── docs/
│   ├── 01-observability-fundamentals.md
│   ├── 02-the-three-pillars.md
│   └── 03-observability-architecture.md
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── za/co/consulsion/observability/
    │   │       ├── ObservabilityApplication.java
    │   │       │
    │   │       └── greeting/
    │   │           ├── GreetingController.java
    │   │           ├── GreetingService.java
    │   │           └── GreetingResponse.java
    │   │
    │   └── resources/
    │       └── application.yml
    │
    └── test/
        └── java/
            └── za/co/consulsion/observability/
                └── greeting/
                    ├── GreetingControllerTest.java
                    └── GreetingServiceTest.java
```

### Design Reason
We will go with Feature-oriented structure, where each feature has its own package. This will help us to keep the code organized and maintainable. 
Each feature will have its own controller, service, and response classes. This will also help us to keep the code testable, as we can easily mock the service layer in the controller tests.
```ini
Feature-oriented structure:
greeting/
    GreetingController
    GreetingService
    GreetingResponse

```

We didn't go with the traditional Layered structure, where we have separate packages for controller, service, and repository. 
This will make the code less maintainable as the codebase grows, as we will have to navigate through multiple packages to find the code related to a feature. 
It will also make the code less testable, as we will have to mock the service layer in the controller tests.
```ini
Layered structure:
controller/
service/
repository/
model/
```

Design principles:
- High cohesion: related functionality lives together.
- Separation of concerns: HTTP handling and business logic remain separate.
- Encapsulation: implementation details stay within their feature boundary.
