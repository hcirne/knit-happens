# Sequence diagram: UC4 Share project

How a request travels through the layers when a logged-in user presses "Publish". Drawn by hand from the code.
Update it in the same pull request if the flow changes.

```mermaid
sequenceDiagram
    actor User
    participant Page as ShareProjectPage (View)
    participant Client as client.js (View)
    participant Sec as Spring Security
    participant Ctrl as ProjectController (Controller)
    participant Svc as ProjectService (Model)
    participant Proj as Project (Model)
    participant Store as PhotoStorage (Model)
    participant Repo as ProjectRepository (Model)
    participant DB as PostgreSQL

    User->>Page: fills the form, presses Publish
    Page->>Client: apiSend(POST, /api/projects, FormData)
    Client->>Sec: multipart request + session cookie + X-XSRF-TOKEN
    Sec->>Sec: logged in? CSRF token valid?
    Sec->>Ctrl: create(user, title, description, category, photos)
    Ctrl->>Svc: create(authorId, ...)
    Svc->>Proj: new Project(author, title, description, category)
    Proj-->>Svc: throws ValidationException if a field is wrong
    Svc->>Svc: check every photo (count, size, ImageType.detect)
    Svc->>Store: save(bytes, type) for each photo
    Svc->>Proj: addPhoto(fileName) (at most 5)
    Svc->>Repo: saveAndFlush(project)
    Repo->>DB: INSERT projects, photos
    Svc-->>Ctrl: ProjectDetailResponse
    Ctrl-->>Client: 201 Created + JSON
    Client-->>Page: project data
    Page-->>User: feed with "Your project was published."
    Note over Svc,Store: If saving fails, the stored photo files are deleted again.
    Note over Ctrl,Client: A ValidationException or InvalidPhotoException becomes 400 JSON through GlobalExceptionHandler.
```
