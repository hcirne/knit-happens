# KNIT HAPPENS – Test Document (RUP Test Discipline)

Team KNIT HAPPENS: Mariana Naumenko, Henrique Cirne, Fabian · Phase: Construction · Version 1.0 · 9 December 2026

## 1. Purpose and scope

This document describes how we verify that KNIT HAPPENS fulfils its requirements. It follows the RUP Test discipline: test plan, test cases, test environment and test results, with traceability to the use cases in the Software Requirements Specification (`docs/use_cases/`).

In scope: the five use cases UC1 Create account, UC2 Log in, UC3 Explore projects, UC4 Share project, UC5 Comment on project, and the domain model with its database. Not in scope for this milestone: performance tests, load tests and the automated pipeline (planned for next semester).

## 2. Test strategy

We test on three levels, from the client's point of view down to the database.

| Level | Tool | What it checks | Count |
|---|---|---|---|
| 1. Acceptance tests (feature files) | Cucumber + Gherkin, Spring, MockMvc | Each use case end to end, in the client's language. Written before the code (TDD). | 19 scenarios, 129 steps |
| 2. Unit tests | JUnit | Rules inside the domain classes: User, Project, Comment, image type validation | 18 tests |
| 3. Integration tests | JUnit + Testcontainers + PostgreSQL 17 | The domain model against a real database: constraints, ON DELETE RESTRICT / CASCADE, ordering of photos, unique email | 5 tests (plus 1 application start-up test) |

All levels run with one command: `./mvnw verify`. The latest run (9 Dec 2026) finished with **43 tests, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS**.

## 3. Test environment

- Java 21, Spring Boot 4, Maven wrapper (`./mvnw`)
- PostgreSQL 17, started automatically for the tests in a Docker container by Testcontainers, so the tests use a real database and not a replacement
- Database schema created by Flyway migrations, the same ones the application uses
- Docker must be running on the machine that executes the tests

## 4. Test cases and traceability

Each scenario is in `tests/features/`. Every use case has one main-flow scenario and the alternative flows from the use case specification.

| Use case | Feature file | Scenarios (main flow first) |
|---|---|---|
| UC1 Create account | `tests/features/uc1_create_account.feature` | Create an account successfully · The email is already used · The entered data is invalid · The password is too weak |
| UC2 Log in | `tests/features/uc2_log_in.feature` | Log in successfully · The credentials are wrong · A field is left empty |
| UC3 Explore projects | `tests/features/uc3_explore_projects.feature` | Browse the feed and open a project · The feed is empty · The selected project no longer exists · A visitor can browse without logging in |
| UC4 Share project | `tests/features/uc4_share_project.feature` | Share a project successfully · Required fields are missing · Photo upload is invalid · The user cancels |
| UC5 Comment on project | `tests/features/uc5_comment_on_project.feature` | Post a comment successfully · The comment is empty · The project was removed in the meantime |
| Smoke test (no use case) | `backend/src/test/resources/features/smoke/health.feature` | The application starts and answers a health request |

Total: 18 use case scenarios + 1 smoke scenario = 19.

**Example test case (UC5, alternative flow):**

- Precondition: a registered user is logged in and is viewing a project.
- Action: the creator removes the project; the user writes "Love the colors!" and presses Post.
- Expected result: the user sees an error that the project no longer exists, and no comment is saved.
- Status: passed.

**Unit tests (level 2):** `UserTest` (2), `ProjectTest` (5), `CommentTest` (4), `ImageTypeTest` (7).

**Integration tests (level 3), `DomainPersistenceTest`:**

| Test | Expected result |
|---|---|
| Saves and loads a user with a lower-case email | Email is stored in lower case |
| Saves a project with photos in order and a comment | Photo order is kept, comment is linked |
| Refuses two users with the same email | Database rejects the second user |
| Refuses to delete a user who still has projects | ON DELETE RESTRICT protects the data |
| Deleting a project deletes its photos and comments | ON DELETE CASCADE removes the dependent rows |

## 5. Entry and exit criteria

- Entry: the use case specification and its feature file exist and are reviewed; the code compiles.
- Exit (for a use case to count as done): all scenarios of its feature file pass, with no `@wip` tag; unit and integration tests pass; `./mvnw verify` ends with BUILD SUCCESS.

Status at this milestone: all five use cases meet the exit criteria.

## 6. Results and findings

| Date | Command | Result |
|---|---|---|
| 9 Dec 2026 | `./mvnw verify` | 19 scenarios (19 passed), 129 steps (129 passed); 43 tests, 0 failures; BUILD SUCCESS |

Findings and lessons:

1. **A test that passed for the wrong reason.** AI-generated test code used a Cucumber scope (`@ScenarioScope`) that hid empty fields behind a proxy, so some steps did not check what they claimed. We replaced it with the `cucumber-glue` scope, and since then every generated test is read and understood by a team member before it is merged.
2. **Cucumber warning about the `features` resource selector.** The build prints a non-critical discovery warning (use the package selector instead of the classpath selector). It does not affect the results and is on the list for cleanup.

## 7. Next steps

Add scenarios for edge cases found during manual testing, run the tests in an automated pipeline, and add performance and security tests in the next semester.
