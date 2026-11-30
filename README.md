# UC-03 Explore projects and UC-04 Share project

Copy the files into your repo with the same folders (unzip into the repo root and choose "overwrite").

## New files
| File | What it is |
|---|---|
| `backend/.../storage/ImageType.java` | The three allowed formats, found by the first bytes of a file |
| `backend/.../storage/PhotoStorage.java` | Interface: save, delete, load a photo |
| `backend/.../storage/LocalPhotoStorage.java` | Keeps photos in the folder `knit.upload-dir` (random names) |
| `backend/.../service/ProjectService.java` | Feed, details and sharing (all the rules) |
| `backend/.../controller/ProjectController.java` | `GET /api/projects`, `GET /api/projects/{id}`, `POST /api/projects` |
| `backend/.../controller/UploadController.java` | `GET /api/uploads/{fileName}` |
| `backend/.../dto/` | `ProjectCardResponse`, `ProjectDetailResponse`, `FeedResponse`, `PhotoUrls` |
| `backend/src/test/.../storage/ImageTypeTest.java` | 7 unit tests for the format check |
| `backend/src/test/.../steps/LoginSteps.java` | "I am logged in as a registered user" |
| `backend/src/test/.../steps/ShareProjectSteps.java` | Steps of UC-04 |
| `backend/src/test/.../steps/ExploreProjectsSteps.java` | Steps of UC-03 |
| `frontend/src/api/projectsApi.js` | Calls for the project endpoints |
| `frontend/src/pages/ExplorePage.jsx`, `ProjectPage.jsx`, `ShareProjectPage.jsx` | The three pages |
| `frontend/src/components/ProjectCard.jsx`, `avatar.js` | Feed card and avatar helpers |
| `frontend/src/styles/projects.css` | Styles for these pages |

## Changed files (shared code: tell your teammate before merging)
| File | What changed |
|---|---|
| `backend/.../exception/GlobalExceptionHandler.java` | One new handler: a photo bigger than 5 MB gives 400 "Each photo must be 5 MB or smaller." |
| `backend/.../repository/ProjectRepository.java` | `@EntityGraph` loads the author with the feed query, and `countByAuthorId` (used by the tests) |
| `backend/src/test/.../steps/World.java` | Keeps the login session, can send a multipart form, has `photos` and `userId` |
| `backend/src/test/.../steps/PressSteps.java` | New button "Publish" |
| `backend/src/test/.../steps/CucumberSpringConfiguration.java` | Test photos go to `target/test-uploads` |
| `frontend/src/App.jsx` | Routes `/` (feed), `/projects/new`, `/projects/:id`. Same as the one in main plus 3 routes. |
| `docs/features/uc3_explore_projects.feature`, `uc4_share_project.feature` | Your teammate's latest versions (KH-127) with only `@wip` removed. They replace the files in the repo. |
| `AGENTS.md` | Status table, endpoints, folders |

`frontend/src/pages/HomePage.jsx` (the "Backend is running" check) is not used any more. You can delete it.
`SecurityConfig` did not need a change: it already allows `GET /api/projects/**` and `GET /api/uploads/**` for everyone, and `POST /api/projects` needs a login.

## Matches the updated specs (KH-127)
The messages follow the UC3 and UC4 documents exactly: "No projects yet. Be the first to share one.", "This project is no longer available." (the page then returns to the feed), "Photos must be JPG, PNG or WebP and at most 5 MB each.", "Add at least one photo.", "At most 5 photos.", "Log in or create an account to comment." on the project page for visitors.

## Before you start
- Docker must be running. Run everything from the repo root first: `docker compose up -d --wait`
- Both feature files (uc3, uc4) now run in `./mvnw verify`. The scenarios in uc2 and uc5 stay `@wip`.

## What to expect
`cd backend` then `./mvnw verify`:
- 7 new unit tests (`ImageTypeTest`) pass.
- 8 new Cucumber scenarios pass: 4 for UC-03 and 4 for UC-04 (they match the feature files from KH-127).
- `BUILD SUCCESS`.

Then try it by hand (backend with `./mvnw spring-boot:run`, frontend with `npm run dev`):
1. Open http://localhost:5173. With an empty database you see "No projects have been shared yet."
2. Log in, open "Share project", choose a photo, fill title and description, press Publish.
3. The feed shows the card. Click it to see the project page. Photos are saved in `backend/uploads/` (not committed).
4. Try a text file renamed to `.jpg` (you should see "Photos must be JPG, PNG or WebP.") and an empty description.

## Commit order (our TDD evidence)
1. Commit 1 (red): the two feature files without `@wip`, the step classes, `World`, `PressSteps`, `CucumberSpringConfiguration`. `./mvnw verify` fails because the endpoints do not exist yet. Save a screenshot of the red run.
2. Commit 2 (green): everything under `backend/src/main`. `./mvnw verify` passes. Save a screenshot of the green run.
3. Commit 3: the frontend files and the documents.

## What is checked and what is not
- Checked: `npm run lint` and `npm run build` pass. The three pages were tried in a real browser (Chromium) against a stand-in server that behaves like the API described in `AGENTS.md`: 15 checks (feed, filter, project page, gallery, missing project, login needed, missing description, wrong photo, publish, cancel, phone width).
- Checked: the format detection (`ImageType`) was compiled and run on a PNG, a JPG, a WebP, a WAV file, text and empty files.
- **Not run:** all Java code that needs Spring. It was only checked for syntax. If `./mvnw verify` shows errors, send me the first `ERROR` lines.
- **Not run:** the pages against the real backend.
- Places to look first if something fails: multipart handling in `World.postMultipart`, the `@EntityGraph` queries in `ProjectRepository`, the new handler in `GlobalExceptionHandler` (Spring 7 class names), and the file upload limit (`spring.servlet.multipart.max-file-size=5MB` is already in `application.properties`).
