# Knit Happens

Knit Happens is a web app for knitters. Users share their projects with photos, explore what others have made and (soon) comment on them. It is a team project (team KNIT HAPPENS) for a university software engineering course.

**Stack:** Spring Boot 4.2 (Java 21) for the Model and the Controller, React (Vite) for the View, PostgreSQL 17 in Docker, Cucumber for acceptance tests.

## What works

| Use case | Status |
|---|---|
| UC-01 Create account | implemented |
| UC-02 Log in | implemented |
| UC-03 Explore projects | implemented |
| UC-04 Share project | implemented |
| UC-05 Comment on project | implemented |

The detailed status is in [AGENTS.md](AGENTS.md).

## What you need

- Java 21 (the Maven wrapper `./mvnw` is in the repo, you do not install Maven)
- Node.js 22 or newer
- Docker Desktop, running

## Run it locally

From the repository root:

```bash
cp .env.example .env                    # first time only
docker compose up -d --wait             # starts PostgreSQL

cd backend
./mvnw spring-boot:run                  # backend on http://localhost:8080 (Flyway creates the tables)
```

In a second terminal:

```bash
cd frontend
npm install                             # first time only
npm run dev                             # open http://localhost:5173
```

On Windows PowerShell use `.\mvnw` instead of `./mvnw`. Uploaded photos are saved in `backend/uploads/` (not committed).

## Demo flow

1. Open http://localhost:5173. With an empty database the feed says "No projects yet. Be the first to share one."
2. Choose **Create account** and register. Then log in.
3. Open **Share project**, add a photo, fill title and description, choose a category and press **Publish**.
4. The project appears in the feed. Open it to see the details and photos.
5. Try a text file renamed to `.jpg` to see the upload error.

To start again with an empty database: `docker compose down -v`, then `docker compose up -d --wait`.

## Run the tests

Docker must be running.

```bash
cd backend
./mvnw verify          # unit tests, database tests and the Cucumber scenarios
cd ../frontend
npm run lint
npm run build
```

The Cucumber scenarios are the `.feature` files in `tests/features/`, one per use case. Scenarios tagged `@wip` are skipped until their steps are written.

## Where things are

| Path | What it is |
|---|---|
| `backend/src/main/java/com/knithappens/` | Model, Controller, security (see the architecture document) |
| `backend/src/main/resources/db/migration/` | Flyway migrations (never edit an applied one) |
| `backend/src/test/` | Unit, database and Cucumber step classes |
| `frontend/src/` | React pages, components and styles (the View) |
| `tests/features/` | Cucumber feature files, one per use case |
| `docs/testing/TestDocument.md` | RUP test document: strategy, test cases, traceability, results |
| `docs/W4_UseCases/` | SRS and use case documents with diagrams and wireframes |
| `docs/architecture/` | Architecture document, class diagram, EER diagram, deployment diagram |
| `docs/mockups/` | Team mockups |

## Team workflow

- Every task has a YouTrack ticket. Put its ID at the start of the branch name, commit messages and pull request title.
- One task per branch, reviewed by another team member before it is merged.
- Write the failing test first, commit it, then write the code (TDD).
