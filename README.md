# Spring Boot Learning Assignments

**Author:** Rishika Dhanuka  
**Training:** BridgeLabz Spring Boot Live Class  
**Tech stack:** Java 17, Spring Boot 3.5.7, Maven, Spring Web, SLF4J, JUnit 5, MockMvc

Two learning problems in a single, beginner-friendly project:

1. **Dependency Injection Demo** - Spring Beans, IoC, component scanning and 3 injection styles.
2. **Hello Messaging App** - Five REST endpoints demonstrated with `curl`.

## Requirements

- Java JDK **17 or later**
- Maven 3.6.3+ (or Maven support within IntelliJ IDEA)
- IntelliJ IDEA or VS Code with Java/Spring extensions
- Internet access for first-time Maven dependency downloads

## Project structure

```text
SpringBoot-Learning-Assignments/
├── pom.xml
├── README.md
├── GITHUB_PUSH_GUIDE.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/com/bridgelabz/springassignments/
    │   │   ├── SpringAssignmentsApplication.java
    │   │   ├── di/
    │   │   │   ├── DepartmentBean.java
    │   │   │   ├── EmployeeBean.java
    │   │   │   ├── FieldInjectionDemo.java
    │   │   │   └── SetterInjectionDemo.java
    │   │   └── hello/
    │   │       ├── HelloController.java
    │   │       └── UserDTO.java
    │   └── resources/application.properties
    └── test/java/com/bridgelabz/springassignments/
        ├── di/DependencyInjectionTest.java
        └── hello/HelloControllerTest.java
```

## Run in IntelliJ

1. Extract the ZIP, then **File > Open** and choose the folder containing `pom.xml`.
2. Wait for IntelliJ to import Maven dependencies; set the Project SDK to Java 17+.
3. Run `SpringAssignmentsApplication.java` (green Run icon) or in Terminal:

```bash
mvn clean test
mvn spring-boot:run
```

4. Start a **second terminal** for the curl commands below. Server: `http://localhost:8080`.

## Assignment 1 - Dependency Injection Demo

Spring's IoC container creates `@Component` beans and supplies dependent objects.

- `DepartmentBean` is a Spring-managed component with a department name.
- `EmployeeBean` takes `DepartmentBean` in its **constructor** (recommended style).
- `FieldInjectionDemo` shows `@Autowired` on a field (learning only).
- `SetterInjectionDemo` shows `@Autowired` on a setter.
- `SpringAssignmentsApplication` obtains `EmployeeBean` through a Spring-managed `CommandLineRunner` and logs details with SLF4J.

Expected startup log contains:

```text
Dependency Injection Demo: Employee ID: 101, Name: Rishika Dhanuka, Department: Information Technology
```

**Concepts:** `@SpringBootApplication` scans the application's package and its subpackages; `@Component` registers beans; constructor/field/setter injection supplies dependencies; `ApplicationContext` manages beans. Tests explicitly retrieve `DepartmentBean` using `ApplicationContext.getBean(...)`.

## Assignment 2 - Hello Messaging App

The five REST API cases follow `spring2.pdf`. Run the application, then run:

### UC1 - GET greeting

```bash
curl -s http://localhost:8080/hello -w '\n'
```

Expected: `Hello from BridgeLabz`

### UC2 - GET query parameter

```bash
curl -s 'http://localhost:8080/hello/query?name=Mark' -w '\n'
```

Expected: `Hello Mark from BridgeLabz`

### UC3 - GET path variable

```bash
curl -s http://localhost:8080/hello/param/Mark -w '\n'
```

Expected: `Hello Mark from BridgeLabz`

### UC4 - POST JSON request body

```bash
curl -s -X POST 'http://localhost:8080/hello/post' \
  -H 'Content-Type: application/json' \
  -d '{"firstName":"Mark","lastName":"Taylor"}' -w '\n'
```

Expected: `Hello Mark Taylor from BridgeLabz`

### UC5 - PUT path variable + query parameter

```bash
curl -s -X PUT 'http://localhost:8080/hello/put/Mark/?lastName=Taylor' -w '\n'
```

Expected: `Hello Mark Taylor from BridgeLabz`

## Automated tests

```bash
mvn test
```

Tests cover all five REST endpoints and three Spring DI styles. No database required.

## Key annotations

| Annotation | Purpose |
| --- | --- |
| `@SpringBootApplication` | Enables Spring Boot setup and component scanning |
| `@Component` | Lets Spring create and manage a Java object (bean) |
| `@Autowired` | Requests dependency injection (optional for single constructor) |
| `@RestController` | Exposes methods as REST endpoints |
| `@GetMapping` / `@PostMapping` / `@PutMapping` | Maps HTTP requests to methods |
| `@RequestParam` | Reads a URL query parameter |
| `@PathVariable` | Reads part of the URL path |
| `@RequestBody` | Converts JSON request body to a Java object |

## GitHub instructions

See **[GITHUB_PUSH_GUIDE.md](GITHUB_PUSH_GUIDE.md)** for repo creation, branching, exact commit messages, pushing, and merging.

## Source alignment

- `spring1.pdf`, pages 21-33: Spring concepts, IoC, logger and `EmployeeBean`/`DepartmentBean` DI demonstration. Implemented with separate small classes and constructor, field and setter injection.
- `spring2.pdf`, pages 2-6: Hello REST UC1-UC5 using `curl`.

> Note: The slides also cover other optional topics (Thymeleaf, JPA/H2, further Spring app setup). Those are outside the two requested learning problems. This repo focuses on **DI Demo** and **Hello Messaging App**.
