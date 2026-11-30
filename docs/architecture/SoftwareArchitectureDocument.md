# Knit Happens — Software Architecture Document

## 1. Introduction

This document describes the software architecture of Knit Happens, a web app where knitters share projects, trade patterns and find yarn stores. It explains how the code is organised (MVC), which technologies we use and how the system is deployed.

**Scope:** the current milestone, use cases UC-01 to UC-05 (create an account, log in, explore projects, share project, comment on project). So far the database schema, the domain model and the backend and pages for creating an account and logging in (UC-01, UC-02) are implemented. The other use cases are planned. The diagrams show only what already exists in the code or the schema.

Related documents:

- [Software Requirements Specification](../W4_UseCases/SoftwareRequirementsSpecification.md)
- [README](../../README.md) (setup and local demo)

## 2. MVC type

Knit Happens uses **client-server MVC**. The backend is a Spring Boot application that owns the **Model** and the **Controller**. The frontend is a React single-page app that is only the **View**. They talk to each other through a JSON REST API over HTTP (`/api/...`).

| MVC layer | Where it lives in the code |
|---|---|
| **View** | The React app in `frontend/src/`: one file per page in `pages/` (for example `RegisterPage.jsx`, `LoginPage.jsx`), shared components in `components/`, and the calls to the backend in `api/`. It only shows what the server answers and holds no business rules. |
| **Controller** | `@RestController` classes in `backend/src/main/java/com/knithappens/controller/` (for example `AuthController`). They receive the request, call a service and return a DTO from `dto/`. Entities are never returned. |
| **Model** | `service/` (business rules and validation, with all limits in `Limits`), `repository/` (Spring Data JPA interfaces) and `model/` (JPA entities that check their own rules), backed by PostgreSQL. |

**Request flow** (example: create an account): the user fills in the form on `RegisterPage` (View) → `POST /api/auth/register` with JSON → `AuthController` (Controller) → `UserService` checks the rules and hashes the password (Model) → `UserRepository` saves the `User` in PostgreSQL → `AuthController` returns `201` with a `RegisterResponse` → the page shows the result. When a rule is broken, `GlobalExceptionHandler` returns `{ "error": "..." }` with the right status code, plus `"fields"` for input errors, and the page shows these messages.

## 3. MVC tool / technology description

| Technology | Version | Role | MVC layer |
|---|---|---|---|
| Java | 21 | Language of the backend | Model and Controller |
| Spring Boot | 4.2.0 | Backend framework: configuration, embedded web server, dependency injection | Model and Controller |
| Spring Web MVC | managed by Spring Boot | `@RestController` classes and JSON (de)serialisation | Controller |
| Spring Data JPA (Hibernate) | managed by Spring Boot | Object-relational mapping and repositories | Model |
| Bean Validation | managed by Spring Boot | Checks request records (`@NotBlank`, `@Size`, ...) | Controller |
| Spring Security | managed by Spring Boot | Login with a session cookie (valid 7 days), BCrypt password hashing, CSRF protection | Cross-cutting |
| Flyway | managed by Spring Boot | Versioned database migrations (`db/migration/V<n>__<name>.sql`) | Model |
| PostgreSQL | 17 (Docker image `postgres:17-alpine`) | Relational database | Model |
| React | 19.3 | UI components | View |
| React Router | 8.5 | Navigation between pages | View |
| Vite | 8.4 | Development server (proxies `/api` to the backend) and production build | View |
| Plain CSS | n/a | Styling, with the design values as CSS custom properties in `styles/theme.css` | View |
| Cucumber-JVM, MockMvc, Testcontainers | Cucumber 8.1 | Acceptance tests: the `.feature` files run against the real controllers and a real PostgreSQL | Tests |
| Maven (wrapper `./mvnw`), npm | n/a | Build tools | Tooling |
| Docker Compose | n/a | Runs PostgreSQL the same way on every machine | Infrastructure |

**Why this framework:** Spring Boot with React was the stack in our first approved plan. Spring Web MVC is built around the MVC pattern: controllers, a model of Java objects and a separate view, which here is React. Java lets us use object-oriented design directly (encapsulated entities with their own rules, interfaces for repositories, records for DTOs). Spring Security and Spring Data JPA cover login and database access with well-documented standard components, so we write less security and SQL code ourselves. React keeps the View in a separate app that will later become the mobile app.

## 4. Use case diagram

![Overall use case diagram of Knit Happens](../W4_UseCases/diagrams/use-case-diagram.png)

Green use cases are delivered in Semester 1 (December), yellow ones in Semester 2. Source: [use-case-diagram.puml](../W4_UseCases/diagrams/use-case-diagram.puml).

| ID | Use case | Document |
|---|---|---|
| UC1 | Create account | [UC1_Create_an_account.md](../W4_UseCases/UC1_Create_an_account.md) |
| UC2 | Log in | [UC2_Log_in.md](../W4_UseCases/UC2_Log_in.md) |
| UC3 | Explore projects | [UC3_Explore_projects.md](../W4_UseCases/UC3_Explore_projects.md) |
| UC4 | Share project | [UC4_Share_project.md](../W4_UseCases/UC4_Share_project.md) |
| UC5 | Comment on project | [UC5_Comment_on_project.md](../W4_UseCases/UC5_Comment_on_project.md) |

All requirements are in the [SRS](../W4_UseCases/SoftwareRequirementsSpecification.md).

## 5. Architecture diagrams

### 5.1 MVC diagram for the framework (from the web)

![Generic MVC process diagram](https://upload.wikimedia.org/wikipedia/commons/a/a0/MVC-Process.svg)

Source: Wikimedia Commons, "MVC-Process.svg" by RegisFrey, public domain ([file page](https://commons.wikimedia.org/wiki/File:MVC-Process.svg)).

In the generic diagram the user sends input to the controller, the controller updates the model, and the view shows the model to the user. In Knit Happens the **user** works in the browser, and the **view** is the React page. The "user input" is an HTTP request with JSON that the page sends to a Spring **controller** (`@RestController`). The controller calls the **model** (services, repositories and entities, stored in PostgreSQL) and sends the result back as JSON, which the React page shows.

### 5.2 Class diagram with MVC regions

#### Generated from the code

IntelliJ IDEA Ultimate generated this UML class diagram from `backend/src/main/java` (*Diagrams → Show Diagram*, exported as PlantUML). It shows every class and every link IntelliJ found in the code. The export is kept unchanged in [class-diagram-generated.puml](class-diagram-generated.puml).

![UML class diagram generated by IntelliJ from the Java code](class-diagram-generated.png)

#### Architecture drawn over the generated diagram

The same generated diagram, unchanged, with our architecture drawn on top. Every class has a frame in the colour of its MVC layer: **C** Controller (pink), **M** Model (peach), **X** cross-cutting (green). The View (React) is added at the top, because it is not Java and so is not in the generated diagram.

![MVC layers drawn over the generated class diagram](class-diagram-overlay.png)

The frames show that the layers are not neat areas in the generated diagram. IntelliJ places classes by their links, so the records of the Controller layer sit next to the Model classes that use them, and the cross-cutting classes (security and errors) are spread across the whole diagram. The layers are clear in the code, because each one is its own package, and in the diagram by layer below.

The overlay is made by [class-diagram-overlay.py](class-diagram-overlay.py). It reads where PlantUML placed each class and draws the frames, so it can be made again whenever the code changes: `python3 docs/architecture/class-diagram-overlay.py` (needs `plantuml` and `rsvg-convert`).

#### By layer, with the MVC sections marked

The same backend, grouped by package and layer. Each colour is one MVC layer:

![Class diagram by layer with the MVC sections marked](class-diagram-layers.png)

- **View (V)**, white: the React app in `frontend/src`. It talks to the backend only through HTTP and JSON.
- **Controller (C)**, pink: `controller/` receives the request and calls a service. `dto/` holds the Java records that define exactly which JSON goes in and out, so entities are never returned.
- **Model (M)**, peach: `service/` holds the business rules and `Limits`, `repository/` the data access (Spring Data JPA) and `model/` the JPA entities.
- **Cross-cutting**, green: `security/` (Spring Security with BCrypt, a session cookie and CSRF) and `exception/` (`GlobalExceptionHandler` turns the domain exceptions into JSON errors with the right status code).

Compared with the generated diagram, only the main classes are shown and the entities appear as names only. They are shown in detail in section 5.3. The diagram was written by hand from the code: [class-diagram-layers.puml](class-diagram-layers.puml).

### 5.3 Domain model

Package `com.knithappens.model`. Entities keep their own rules (for example `Project.addPhoto` allows at most 5 photos). They are not plain data holders with getters and setters: each entity checks its data when it is created, so the services and controllers cannot create an invalid object by mistake.

![Class diagram of the domain model](class-diagram-domain.png)

| Entity | Rule it checks itself | When the rule is broken |
|---|---|---|
| `Project` | Title 1 to 100 characters, description 1 to 2000, category and author required | `ValidationException` naming every wrong field |
| `Project.addPhoto` | At most 5 photos | `InvalidPhotoException` |
| `Photo` | Its constructor is package-private, so only `Project.addPhoto` can create a photo and the limit cannot be bypassed | n/a |
| `Comment` | Body 1 to 500 characters after trimming | `ValidationException` |
| `User` | Username, email and password hash required. The email is stored in lowercase. A `User` only ever receives an already hashed password | `ValidationException` |

The numbers come from `service/Limits.java`, the only place where business limits are defined. The diagram was written by hand from the code: [class-diagram-domain.puml](class-diagram-domain.puml). Getters are left out.

To render all diagrams of this document again, run from the repository root:

```bash
plantuml -tpng docs/architecture/*.puml
```

## 6. Automated deployment

**Status: planned for semester 2. It does not exist yet.** The demo currently runs locally, as described in the [README](../../README.md).

The plan is:

- a Dockerfile that builds the Spring Boot backend into one runnable JAR. The React app is built with `npm run build` and served as static files.
- GitHub Actions CI on every pull request: `./mvnw verify` (unit tests and the Cucumber tests against PostgreSQL in Testcontainers), `npm run lint` and `npm run build`
- CD to a Linux server running Docker
- the same `postgres:17-alpine` image as in local development. Flyway applies the database migrations when the backend starts, so no separate migration step is needed.

## 7. Deployment diagram (UML)

![UML deployment diagram of the local demo](deployment.png)

The diagram shows the **local demo setup**, where everything runs on one computer:

- The browser loads the React app from the **Vite** development server on port 5173.
- Vite forwards every `/api` request to the **Spring Boot** backend on port 8080, so the browser only talks to one address and the session cookie works.
- The backend connects to **PostgreSQL** with JDBC. PostgreSQL runs in a Docker container that is only reachable from this computer (`127.0.0.1:5432`). The data lives in the Docker volume `db-data`.
- Uploaded photos are saved in the `uploads/` folder. The database stores only their file names.

The production deployment diagram will be added in semester 2 (section 6). Source: [deployment.puml](deployment.puml).

## 8. Database model (EER)

![EER diagram of the PostgreSQL schema](eer-diagram.png)

The diagram shows the PostgreSQL schema created by the Flyway migration `backend/src/main/resources/db/migration/V1__initial_schema.sql`. It was written by hand from that file: [eer-diagram.puml](eer-diagram.puml).

- **users** share many **projects** and write many **comments**. `username` and `email` are unique, and the password is stored only as a BCrypt hash.
- **projects** have one `category`, which a CHECK constraint limits to SWEATERS, HATS, SOCKS, SHAWLS and BLANKETS.
- **photos** store only the generated file name and the display `position`. The file itself lives in the upload folder.
- A user who still has projects or comments cannot be deleted (`ON DELETE RESTRICT`).
- Deleting a project also deletes its photos and comments (`ON DELETE CASCADE`).
- Hibernate never changes the tables (`ddl-auto=validate`). Every schema change is a new Flyway file.
