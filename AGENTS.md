# AGENTS.md — Knit Happens

## Project
Knit Happens is a web app for knitters. Users share their projects with the materials and stores they used, buy and sell patterns (payments are simulated), and find yarn stores. It is desktop-first for now and will become a mobile app later. It is a team project for a university software engineering module.

## Stack (decided — do not suggest alternatives)
- **Backend:** Spring Boot 4.2 (Java 21+, Maven wrapper `./mvnw`) in `backend/`. It owns the Model (JPA entities) and the Controller (Spring MVC REST controllers). No Lombok. DTOs are records, and controllers never return entities.
- **Frontend:** React (Vite, JavaScript only, React Router, plain CSS) in `frontend/`. It is the View only: no business rules, no database access.
- **Database:** PostgreSQL 17, run in Docker (`docker-compose.yml`), the same setup locally and in production
- **Persistence:** Spring Data JPA (Hibernate) with Flyway. Every schema change is a new `backend/src/main/resources/db/migration/V<n>__<name>.sql`. Never edit a migration that has been applied. `spring.jpa.hibernate.ddl-auto=validate`, so Hibernate never changes tables.
- **Auth:** Spring Security with a session cookie, BCrypt password hashing and CSRF protection. Email and password only.
- **Tests:** Cucumber-JVM (feature files in `tests/features/`) with Spring Boot Test, MockMvc and Testcontainers (PostgreSQL)
- **Deployment (next semester):** Docker on a Linux server, with CI/CD in GitHub Actions
- **Plan:** the rebuild plan is `docs/rebuild/REBUILD_PLAN.md`. `docs/rebuild/SETUP_ADJUSTMENTS.md` lists where the setup differs from it, and it wins over the plan.

## Current status
**Read this first, then check `git log` and run `./mvnw verify` before you assume anything is finished.** Update this table in the same PR as the work it describes. Status words: **Done** (merged and tests pass), **Written** (code exists but has not yet been confirmed by a full `./mvnw verify` / browser run), **Not started**.

| Area | Status | Notes |
|---|---|---|
| Project skeleton (Spring Boot, Flyway V1 with 4 tables, health endpoint, Vite React app, `/api` proxy) | Done | Verified in the setup: `./mvnw verify`, `npm run lint`, `npm run build` pass. |
| Cucumber setup (runner, Testcontainers, smoke scenario) | Done | `tests/features/` is on the test classpath. |
| Domain layer: `model/`, `repository/`, `service/Limits`, `exception/` | Done | Entities carry their own rules (`Project.addPhoto`, `Comment` length check). 11 unit tests and 5 database tests pass in `./mvnw verify` (2026-11-30). |
| Auth API: register, login, logout, me; `SecurityConfig` with CSRF for the SPA; `GlobalExceptionHandler` | Done | The app starts and `./mvnw verify` passes. Register, login and logout were tried by hand in the browser against the real backend. Register (including the duplicate-email and weak-password errors) and login (including the wrong-password and empty-field errors) are covered by the UC-01 and UC-02 scenarios. Logout is not yet covered by an automated test. |
| React: `AuthProvider`, `AuthNav`, `FormField`, Register page, Login page | Done | Wired into `main.jsx`, `App.jsx` and `Layout.jsx`. `npm run lint` and `npm run build` pass. Register and login work in the browser against the real backend. |
| Cucumber steps for UC-01 (`World`, `CommonSteps`, `PressSteps`, `CreateAccountSteps`) | Done | The 4 UC-01 scenarios pass in `./mvnw verify` (2026-12-02). |
| Documents: SRS, use case documents, architecture document, class, EER, deployment and sequence diagrams | Done | Rewritten for Spring Boot and React (`docs/architecture/`, `docs/W4_UseCases/`). The class and EER diagrams are drawn by hand: update them with every new entity or migration. |

| Use case | Backend | React page | Cucumber steps | Feature `@wip` removed |
|---|---|---|---|---|
| UC-01 Create account | Done | Done | Done | Yes |
| UC-02 Log in | Done | Done | Done | Yes |
| UC-03 Explore projects | Done | Done | Done | Yes |
| UC-04 Share project | Done | Done | Done | Yes |
| UC-05 Comment on project | Done | Done | Done | Yes |

Midterm priority: UC-01 and UC-04 must have passing Cucumber tests. UC-03 and UC-05 follow. UC-02 is used as a helper for logged-in steps.

**UC-01 to UC-04 are confirmed** (2026-12-02): all their scenarios pass in `./mvnw verify`, and a photo upload worked in the browser against the real backend. **UC-05 backend** (2026-12-02): its 3 scenarios pass in `./mvnw verify`. **UC-05 React** (KH-140, 2026-12-03): the comment list and form on the project page are done. `npm run lint` and `npm run build` pass, the API calls were checked with curl, and the page was checked in the browser. No feature carries `@wip` any more.

The architecture, with diagrams, is described in `docs/architecture/Architecture.md`. Keep it in line with the code.

## Where the MVC parts live
Spring Boot owns the architecture. Put every new class in the package for its role, under `backend/src/main/java/com/knithappens/`:

| MVC role | Location | Contents |
|---|---|---|
| **Model** | `model/` | JPA entities and enums with their own behaviour (e.g. `Project.addPhoto`) |
| **Model** | `repository/` | Spring Data JPA interfaces (data access) |
| **Model** | `service/` | Business rules, validation, transactions, `Limits` |
| **Controller** | `controller/` | `@RestController` classes: receive the request, call a service, return a DTO. No business rules. |
| **View** | `frontend/src/` | React pages and components that render the JSON. No business rules. |
| View boundary | `dto/` | Request and response records: exactly the data the View sends and receives |
| Cross-cutting | `exception/`, `security/`, `storage/` | Domain exceptions and their handler, Spring Security, photo storage (`PhotoStorage` interface, `LocalPhotoStorage`, `ImageType` checks the first bytes of a file) |

The schema itself lives in `backend/src/main/resources/db/migration/`.

## API conventions (already decided)
- **Error format of every endpoint:** `{ "error": "message" }`. Input problems add `"fields": { "email": "message" }`. Use two record types (`ErrorResponse`, `ValidationErrorResponse`) and let `GlobalExceptionHandler` build them.
- **Status codes:** 400 invalid input, 401 not logged in or wrong credentials, 404 not found, 409 conflict (already registered). Nothing else unless discussed.
- **Messages** come from the use case documents and are repeated word for word in the `.feature` files. Do not reword them.
- **Business limits live only in `service/Limits.java`.** They are proposals until the team confirms them: password 8 to 72 characters, username 3 to 30 characters (letters, digits, `.`, `_`, `-`, unique, case-sensitive), email stored lowercase, title 100, description 2000, comment 500, photos 1 to 5 (JPG, PNG, WebP, 5 MB each, checked by their first bytes), feed 50 per page, session 7 days.
- **Login state:** `GET /api/auth/me` returns **200** with `{ "user": null }` for a visitor (not 401), so the browser console stays clean.
- **CSRF:** the backend sets an `XSRF-TOKEN` cookie, and every POST must send it back in the `X-XSRF-TOKEN` header. React and the Cucumber `World` both do this already.

### Endpoints
| Endpoint | Use case | Status |
|---|---|---|
| `POST /api/auth/register` `{ email, username, password }` → 201 `{ message, user }` | UC-01 | Done |
| `POST /api/auth/login` `{ email, password }` → 200 `{ user }` | UC-02 | Done |
| `POST /api/auth/logout` → 204 | UC-02 | Done |
| `GET /api/auth/me` → 200 `{ user }` (`user` is `null` for a visitor) | UC-02 | Done |
| `GET /api/projects?category=&page=` → 200 `{ projects, page, hasNext }`; `GET /api/projects/{id}` → 200 project, or 404 "This project is no longer available." | UC-03 | Done |
| `POST /api/projects` (multipart: title, description, category, photos) → 201 project, 400 with `fields` (form) or `error` (photos), 401 when logged out | UC-04 | Done |
| `GET /api/uploads/{fileName}` → the photo (only generated names; anything else is 404) | UC-03, UC-04 | Done |
| `POST /api/projects/{id}/comments` `{ body }` → 201 comment `{ id, body, createdAt, author }`, 400 with `fields.body` "Write a comment (max. 500 characters).", 404 "This project no longer exists.", 401 when logged out | UC-05 | Done |
| `GET /api/projects/{id}/comments` → 200 list of comments, oldest first; 404 "This project no longer exists." | UC-05 | Done |

## Commands
```bash
cp .env.example .env                      # first run only (the backend reads this file too)
docker compose up -d --wait               # start Postgres, wait until it accepts connections
cd backend && ./mvnw spring-boot:run      # backend at http://localhost:8080 (Flyway runs on start)
cd backend && ./mvnw verify               # build and run all tests, including Cucumber
cd frontend && npm install                # first run only
cd frontend && npm run dev                # frontend at http://localhost:5173 (proxies /api to :8080)
cd frontend && npm run lint
cd frontend && npm run build
```

Cucumber scenarios tagged `@wip` (steps not written yet) or `@needs-empty-db` are skipped by the runner. Remove `@wip` from a feature when its steps are done.

The React pages need the running backend. A mock API for working without it (`frontend/dev-mock/mock-api.mjs`) was written but is **not in the repository**.

## Use cases (current milestone)
| ID    | Use case                    |
|-------|-----------------------------|
| UC-01 | Create an account           |
| UC-02 | Log in                      |
| UC-03 | Explore projects            |
| UC-04 | Share project               |
| UC-05 | Comment on project          |

The use case documents in `docs/W4_UseCases/` are the source of truth for numbering, names and behaviour. If anything else disagrees with them (mockups, this file, the SRS, the rebuild plan), follow the use case document.

Each `.feature` file in `tests/features/` is the executable version of one use case document. It has one scenario per main or alternative flow, and it uses the exact user-facing messages from the spec. The two must never disagree. If they do, fix both in the same PR, and the use case document breaks the tie.

Work on one use case at a time. Don't change code that belongs to another use case.

## How to write a Cucumber test (pattern to follow)
Tests live in `backend/src/test/java/com/knithappens/steps/`. They call the real controllers with MockMvc against a real PostgreSQL (Testcontainers).
- **`World`** is a scenario-scoped bean. It holds what the user "typed" (`form`), the last answer (`status`, `body`) and the cookies. It behaves like a browser: it reads the `XSRF-TOKEN` cookie first and sends it back as the header. Use `world.postJson(...)` and `world.get(...)`.
- **Unique data:** use `world.email(...)` and `world.username(...)`. They add a random ending per scenario, so scenarios never collide and no cleanup is needed.
- **Shared steps** (for example "I am not logged in", "I enter the email ...") go into `CommonSteps`. Steps for one use case go into their own class (for example `CreateAccountSteps`).
- **Buttons:** `PressSteps` has one `switch` on the button name. Add a `case` when you implement a use case. Do not define "I press {string}" a second time.
- **Check the database as well as the answer.** Inject the repository and assert that data was or was not saved ("no new account should be created").
- **Use the exact step text of the `.feature` file.** If a step must change, change the feature and the use case document together.
- Write the failing test first, commit it, then write the code (this is our TDD evidence for the midterm).

## How the frontend is organized
- `src/api/` has the calls to the backend. Calls to the backend go through one helper that sends cookies and the CSRF header. **Known follow-up:** `src/api/authApi.js` has its own small helper next to `client.js`. Merge them into `client.js` after approval (it is shared code).
- `src/auth/`: `AuthProvider` asks `/api/auth/me` once, `useAuth()` gives `{ user, loading, login, logout }`.
- `src/components/`: `Layout`, `AuthNav` (login state in the header), `FormField` (label, input, error).
- `src/api/projectsApi.js`: calls for the project endpoints (feed, one project, share). They use `client.js`, which also handles file uploads (`FormData`).
- `src/styles/projects.css`: styles of the project pages. Uses only `theme.css` variables.
- `src/pages/`: one file per page. Pages show what the server answers (`error`, `fields`). They do not decide what is valid.
- Render user text as normal text. Never use `dangerouslySetInnerHTML`.

## Shared code: ask before changing
The Flyway migrations, `SecurityConfig` and the auth code, the entities in `model/`, `GlobalExceptionHandler`, `frontend/src/api/client.js`, `frontend/src/components/Layout.jsx` and `frontend/src/styles/` are used by every use case. Before changing any of them, explain the change and wait for approval.

## Design
Follow the team mockups. Define the values below as CSS custom properties in `frontend/src/styles/theme.css` instead of hard-coding them. `frontend/src/styles/auth.css` still has temporary `--kh-*` fallback colours. Map them to the theme variables.

- **Colours:**
  - Pink `#EFC3CE`: buttons, highlights, link underlines
  - Peach `#F2CFB6`: warm accents, footers
  - Sage `#C6DBCA`: secondary panels, selected filters
  - Page background `#FCF3F5`; cards and header `#FFFFFF`
  - Text `#3F2C29`, secondary text `#5E4A45`
  - Borders `#EFE2E0`, input borders `#D9C6C3`
  - Errors: `#B42318` on `#FEF3F2`
- **Fonts:** Bricolage Grotesque for headings, DM Sans 16px for body text (loaded with the Google Fonts link in `frontend/index.html`)
- **Layout:** content max-width 1200px, 32px side padding, cards with a 16px radius, fully rounded buttons, spacing scale 4/8/16/24/48
- **States:** every page needs error and logged-out states

## Conventions
- Validate all input on the server, not only in the browser.
- Never log or return password hashes, and never commit `.env` files. Keep `.env.example` up to date.
- No Lombok. DTOs are records. Never return entities from controllers.
- Keep changes small and focused, one task per branch.
- Put the YouTrack ticket ID at the start of commit messages and PR titles.
- Explain the plan before large changes. The team is learning, so prefer clear code over clever code.
- Keep the **Current status** section up to date, and say in the PR what you did not run or verify.

## Scope
Knitting only. No real payments and no content moderation. The store map is a stretch goal, so don't build it unless asked.
