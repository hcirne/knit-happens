# Knit Happens: Software Architecture Document

## 1. Introduction

This document describes the software architecture of Knit Happens, a web app where knitters share projects, trade patterns and find yarn stores. It explains how the code is organised (MVC), which technologies we use, how object-oriented design is applied, and how the system is tested and deployed.

**Scope:** the current milestone, use cases UC-01 to UC-05 (create an account, log in, explore projects, share project, comment on project).

| Use case | Backend | React page | Automated test (Cucumber) |
|---|---|---|---|
| UC-01 Create account | implemented | implemented | `uc1_create_account.feature` |
| UC-02 Log in | implemented | implemented | planned (used as a helper step in other features) |
| UC-03 Explore projects | implemented | implemented | `uc3_explore_projects.feature` |
| UC-04 Share project | implemented | implemented | `uc4_share_project.feature` |
| UC-05 Comment on project | planned | planned | `uc5_comment_on_project.feature` (not active yet) |

The current status of each part is also kept up to date in [AGENTS.md](../../AGENTS.md).

**History:** the first version of the prototype used Next.js, Prisma and Tailwind. After feedback that one framework must cover the whole MVC architecture and that the project must show object-oriented design, we rebuilt it on Spring Boot and React. The old prototype is not part of this milestone.

Related documents:

- [Software Requirements Specification](../W4_UseCases/SoftwareRequirementsSpecification.md)
- [README](../../README.md) (setup and local demo)
- [Rebuild plan](../rebuild/REBUILD_PLAN.md) and [setup adjustments](../rebuild/SETUP_ADJUSTMENTS.md)

## 2. MVC type

Knit Happens uses **server-side MVC with Spring Boot as the framework**, and a React single-page app as the View. Spring Boot (Spring MVC) is the one framework that covers the Model and the Controller. React is a view library. It only draws the screen from the JSON that the backend returns. It contains no business rules and no database access.

| MVC layer | Where it lives in the code |
|---|---|
| **Model** | `backend/src/main/java/com/knithappens/`: `model/` (JPA entities with their own rules: `User`, `Project`, `Photo`, `Comment`, `Category`), `repository/` (Spring Data interfaces), `service/` (business rules, transactions, `Limits`), `storage/` (photo storage) |
| **Controller** | `controller/` (`AuthController`, `ProjectController`, `UploadController`). They receive the request, call a service and return a DTO. They contain no business rules. |
| **View** | `frontend/src/`: `pages/` (one file per page), `components/`, `auth/`, `api/` (the calls to the backend), `styles/` |
| View boundary | `dto/`: Java records with exactly the data the View sends and receives. Controllers never return entities. |
| Cross-cutting | `security/` (Spring Security), `exception/` (domain exceptions and `GlobalExceptionHandler`) |

**Request flow:** browser → React page (View) → `fetch` to `/api/...` (the Vite dev server forwards it to the backend) → Spring Security → controller (Controller) → service and entities (Model) → repository → PostgreSQL → DTO as JSON → the page updates. A full example for UC-04 is in section 5.3.

## 3. MVC tool / technology description

| Technology | Version | Role | MVC layer |
|---|---|---|---|
| Spring Boot (Spring MVC) | 4.2.0 | The one framework: routing, REST controllers, dependency injection, configuration | Model and Controller |
| Java | 21 | Language of the backend | Model and Controller |
| Spring Data JPA (Hibernate) | managed by Spring Boot | Maps entities to tables, repositories | Model |
| Flyway | managed by Spring Boot | Database migrations (`db/migration/V<n>__*.sql`). Hibernate only validates (`ddl-auto=validate`). | Model |
| PostgreSQL | 17 (Docker image `postgres:17-alpine`) | Relational database | Model |
| Spring Security | managed by Spring Boot | Login with a session cookie, BCrypt password hashing, CSRF protection | Controller (cross-cutting) |
| React | ^19.3 | View library: draws the pages from JSON | View |
| React Router | ^8.5 | Page routes in the browser | View |
| Vite | ^8.4 | Dev server and build tool for the frontend, forwards `/api` to the backend | View (tooling) |
| Plain CSS (`theme.css`, `projects.css`, `auth.css`) | n/a | Styling with the team colours as CSS variables | View |
| Cucumber-JVM | managed by `cucumber-bom` | Automated acceptance tests written from the `.feature` files | Tests |
| JUnit 5, Spring Boot Test, MockMvc | managed by Spring Boot | Unit, database and API tests | Tests |
| Testcontainers (PostgreSQL) | managed by Spring Boot | Starts a real PostgreSQL for the tests | Tests |
| Docker Compose | n/a | Runs PostgreSQL the same way on every machine | Infrastructure |
| ESLint | ^10 | Code style checks for the frontend (`npm run lint`) | Tooling |

**Why this framework:** Spring Boot covers the whole server side in one framework: the Controller (Spring MVC), the Model (Spring Data JPA, validation, transactions) and security. It is built around classes, interfaces and dependency injection, which fits the object-oriented focus of the course. React keeps the View separate and simple, and it was already approved in our first plan.

## 4. Use case diagram

![Use case diagram](../W4_UseCases/diagrams/use-case-diagram.png)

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

In the generic diagram the user sends input to the controller, the controller updates the model, and the view shows the model to the user. In Knit Happens the "user input" is an HTTP request sent by a React page, the **controller** is a Spring `@RestController`, the **model** is the services, entities and repositories with PostgreSQL, and the **view** is the React page that renders the JSON answer.

### 5.2 Class diagram with MVC regions

![Class diagram with Model, View and Controller regions](class-diagram.png)

The `View`, `Controller` and `Model` namespaces in the diagram are the MVC regions. The Mermaid source is in [class-diagram.md](class-diagram.md). It is drawn by hand from the code, so it must be updated when classes change.

#### Generated from the code

IntelliJ IDEA Ultimate generated this UML class diagram from `backend/src/main/java` (*Diagrams → Show Diagram → Java Classes*, exported as PlantUML). It shows every backend class with its fields and methods, and every link IntelliJ found in the code. The export is kept unchanged in [class-diagram-generated.puml](class-diagram-generated.puml).

![UML class diagram generated by IntelliJ from the Java code](class-diagram-generated.png)

#### Architecture drawn over the generated diagram

The same generated diagram, unchanged, with our architecture drawn on top. Every class has a frame in the colour of its MVC layer: **C** Controller (pink), **M** Model (peach), **X** cross-cutting (green). The View (React) is added at the top, because it is not Java and so is not in the generated diagram.

![MVC layers drawn over the generated class diagram](class-diagram-overlay.png)

The frames show that the layers are not neat areas in the generated diagram. IntelliJ places classes by their links, so the records of the Controller layer sit next to the Model classes that use them, and the cross-cutting classes (security and errors) are spread across the whole diagram. In the code the layers are clear, because each one is its own package (section 2).

The overlay is made by [class-diagram-overlay.py](class-diagram-overlay.py). It reads where PlantUML placed each class and draws the frames, so it can be made again whenever the code changes. After a new IntelliJ export, run `python3 docs/architecture/class-diagram-overlay.py` (needs `plantuml` and `rsvg-convert`). The script stops and names any class that has no layer yet.

### 5.3 Sequence diagram: sharing a project (UC4)

![Sequence diagram of UC4 Share project](sequence-share-project.png)

The source is in [sequence-share-project.md](sequence-share-project.md). It shows that the page only sends the form, Spring Security checks the login and the CSRF token, the controller only forwards, and all rules (field checks, photo checks, saving) are in the Model.

## 6. Object-oriented design

Object-oriented design is a grading criterion, so this section names the concepts and shows where they are used.

| Concept | How we use it | Where |
|---|---|---|
| **Encapsulation** | Entities keep their fields private and protect their own rules. A project cannot get a sixth photo, and a comment cannot be empty or longer than 500 characters, because the entity itself refuses. | `Project.addPhoto`, the constructors of `Project` and `Comment` |
| **Abstraction** | The rest of the app talks to the interface `PhotoStorage` (save, delete, load). It does not know that the photos are files in a folder. | `storage/PhotoStorage` |
| **Polymorphism** | `LocalPhotoStorage` implements `PhotoStorage`. Cloud storage can be added later as another implementation without changing `ProjectService`. `ImageType` is an enum that carries its own extension and content type. | `storage/` |
| **Dependency injection** | Spring creates the objects and passes them in through the constructor. Controllers get services, services get repositories and storage. This also makes classes easy to test. | all `@Service`, `@RestController` and `@Component` classes |
| **Single responsibility** | Controllers translate HTTP, services decide, entities protect their own data, repositories only read and write, DTO records only carry data. | package structure in section 2 |
| **Domain exceptions** | Rule violations are exceptions (`ValidationException`, `InvalidPhotoException`, `ProjectNotFoundException`, `EmailAlreadyUsedException`). One `GlobalExceptionHandler` turns them into the same JSON error format. | `exception/` |
| **Immutable data carriers** | DTOs are Java records. They cannot be changed after creation. | `dto/` |
| **One place for limits** | All limits (password length, 5 photos, 5 MB, 500 characters, 50 per page) live in one class. | `service/Limits` |

## 7. Security design

- **Passwords** are stored only as BCrypt hashes. A hash is never returned in a response.
- **Login** uses a server session in an httpOnly cookie (valid 7 days). The login state is read with `GET /api/auth/me`, which answers 200 with `user: null` for a visitor.
- **CSRF protection:** the backend sets an `XSRF-TOKEN` cookie, and every changing request (POST) must send it back in the `X-XSRF-TOKEN` header. The React client and the test client both do this.
- **Access rules:** `GET /api/projects/**` and `GET /api/uploads/**` are open to everyone. Sharing a project needs a login (401 otherwise).
- **Photos:** the file type is decided by the first bytes of the file, not by its name. Each file gets a new random name. Only such generated names are served again, so a name like `../secret` cannot reach other files.
- **User text** (titles, descriptions) is shown by React as plain text. We never use `dangerouslySetInnerHTML`.
- **One origin in development:** the browser only talks to the Vite server on port 5173, which forwards `/api` to the backend. That is why cookies work without CORS settings.

## 8. Testing and TDD

- **Acceptance tests:** each use case document has a `.feature` file in `tests/features/` with one scenario per main or alternative flow. Cucumber runs them against the real controllers (MockMvc) and a real PostgreSQL (Testcontainers). The tests check the answer and the database.
- **Unit and database tests:** JUnit tests for the entities (`ProjectTest`, `CommentTest`, `UserTest`), the photo format check (`ImageTypeTest`) and the schema rules (`DomainPersistenceTest`).
- **TDD:** for each use case the failing test is written and committed first (red), and then the code that makes it pass (green). The commit history and the saved test runs are our evidence.
- **Run all tests:** `cd backend && ./mvnw verify` (Docker must be running).
- **Scenarios with steps still missing** carry the tag `@wip` and are skipped. The tag is removed when the steps exist.

## 9. Version control and workflow

- Git with GitHub. Every task has a YouTrack ticket, and the ticket ID is at the start of the branch name, the commit messages and the pull request title.
- One task per branch. Another team member reviews every pull request before it is merged into `main`.
- Shared code (migrations, security, entities, `GlobalExceptionHandler`, `client.js`, `Layout.jsx`, the styles) is only changed after the team has agreed.
- The sprint board in YouTrack shows the epics per use case and the tasks with their states.

## 10. Automated deployment

**Status: planned for semester 2. It does not exist yet.** The demo currently runs locally, as described in the [README](../../README.md).

The plan is:

- a Dockerfile for the Spring Boot app and a build of the React app
- GitHub Actions CI (`./mvnw verify`, `npm run lint`, `npm run build`) and CD to a Linux server running Docker
- the same `postgres:17-alpine` image as local development

## 11. Deployment diagram (UML)

![UML deployment diagram of the local demo](deployment.png)

The diagram shows the **local demo setup**. The browser reaches the React app (Vite dev server) on port 5173. It forwards `/api` requests to the Spring Boot app on port 8080. The Spring Boot app reaches PostgreSQL in a Docker container on `127.0.0.1:5432` and keeps the photo files in the folder `backend/uploads`. The database data lives in the Docker volume `db-data`. The production deployment diagram will be added in semester 2.

Source: [deployment.puml](deployment.puml). Render it locally (nothing is sent to a public server) from the repository root:

```bash
docker run --rm -v "$PWD/docs/architecture:/data" plantuml/plantuml -tpng /data/deployment.puml
```

## 12. EER model

![Entity-relationship diagram](erd.png)

The Mermaid source is in [erd.md](erd.md). The diagram is drawn from the migration `backend/src/main/resources/db/migration/V1__initial_schema.sql`.

- **users** has many projects and many comments. `username` and `email` are unique, the email is stored in lower case, and the password is stored only as `password_hash`.
- **projects** belongs to one user (author) and has a category (`SWEATERS`, `HATS`, `SOCKS`, `SHAWLS`, `BLANKETS`). It has 1 to 5 photos and many comments. The feed uses the index on `created_at`.
- **photos** belongs to one project and stores only a generated file name and a display `position`. The file itself is in the upload folder.
- **comments** belongs to one project and one user (author).
- Deleting a user who still has projects or comments is blocked (`ON DELETE RESTRICT` on both author columns).
- Deleting a project also deletes its photos and comments (`ON DELETE CASCADE`).
- The schema is only changed by new Flyway migrations. A migration that has been applied is never edited.
