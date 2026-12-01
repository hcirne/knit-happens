# Entity-relationship diagram

This diagram shows the PostgreSQL schema created by the Flyway migration
`backend/src/main/resources/db/migration/V1__initial_schema.sql`. It is drawn by hand from that file.
When a new migration changes a table, update this file and `erd.png` in the same pull request.

```mermaid
erDiagram
    users {
        bigint id PK
        varchar username UK "3 to 30 characters"
        varchar email UK "stored in lower case"
        varchar password_hash "BCrypt hash"
        timestamptz created_at
    }
    projects {
        bigint id PK
        varchar title "at most 100"
        varchar description "at most 2000"
        varchar category "SWEATERS, HATS, SOCKS, SHAWLS, BLANKETS"
        timestamptz created_at
        bigint author_id FK
    }
    photos {
        bigint id PK
        varchar file_name "generated name"
        int position "order inside the project"
        bigint project_id FK
    }
    comments {
        bigint id PK
        varchar body "at most 500"
        timestamptz created_at
        bigint project_id FK
        bigint author_id FK
    }
    users ||--o{ projects : "shares (RESTRICT)"
    users ||--o{ comments : "writes (RESTRICT)"
    projects ||--|{ photos : "has 1 to 5 (CASCADE)"
    projects ||--o{ comments : "has (CASCADE)"
```
