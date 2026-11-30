# Software Requirements Specification (SRS)

## Writing conventions (course rules)
1. Items that are not relevant stay in the document and contain the comment: **not applicable (n/a)**.
2. Items not known yet are marked: **to be determined (tbd)**.
3. No empty sections. Every section has content, `n/a` or `tbd`.

## Identification
- Title: Software Requirements Specification
- Project name: Knit Happens
- Date of release: 16/10/2026
- Approved by / signature: KNIT HAPPENS

### Revision notice
The revision notices will be tracked using Git.

## Front matter

- [Writing conventions (course rules)](#writing-conventions-course-rules)
- [Identification](#identification)
  - [Revision notice](#revision-notice)
- [Front matter](#front-matter)
- [1. Introduction](#1-introduction)
  - [1.1 Purpose](#11-purpose)
  - [1.2 Scope](#12-scope)
  - [1.3 Product overview](#13-product-overview)
    - [1.3.1 Product perspective](#131-product-perspective)
    - [1.3.2 Product functions](#132-product-functions)
      - [Overall Use Case Diagram (UCD)](#overall-use-case-diagram-ucd)
    - [1.3.3 User characteristics](#133-user-characteristics)
    - [1.3.4 Limitations](#134-limitations)
  - [1.4 Definitions](#14-definitions)
- [2. References](#2-references)
- [3. Requirements](#3-requirements)
  - [3.1 Functions](#31-functions)
  - [3.2 Performance requirements](#32-performance-requirements)
  - [3.3 Usability requirements](#33-usability-requirements)
  - [3.4 Interface requirements](#34-interface-requirements)
  - [3.5 Logical database requirements](#35-logical-database-requirements)
  - [3.6 Design constraints](#36-design-constraints)
    - [3.6.1 Standards compliance](#361-standards-compliance)
  - [3.7 Software system attributes](#37-software-system-attributes)
    - [3.7.1 Reliability](#371-reliability)
    - [3.7.2 Availability](#372-availability)
    - [3.7.3 Security](#373-security)
    - [3.7.4 Maintainability](#374-maintainability)
    - [3.7.5 Portability](#375-portability)
  - [3.8 Supporting information](#38-supporting-information-9620)
- [4. Verification](#4-verification)
- [5. Appendices](#5-appendices)
  - [5.1 Assumptions and dependencies](#51-assumptions-and-dependencies)
  - [5.2 Acronyms and abbreviations](#52-acronyms-and-abbreviations)

## 1. Introduction

### 1.1 Purpose

This Software Requirement Specification (SRS) describes the requirements for KNIT HAPPENS, a web application for knitting enthusiasts. Knitters currently move between different platforms to find patterns, get inspiration and buy yarn. KNIT HAPPENS brings these into a single place where users can share projects, list and buy patterns, and list the materials and stores used for each project. This document is intended for the project team behind KNIT HAPPENS, the lecturer, and anyone who builds or tests the software.

### 1.2 Scope

- **a)** Software product(s) to be produced: a web application called KNIT HAPPENS \
- **b)** What the product(s) will do: Let users post projects, like and comment on them, in a project feed. Let users list patterns and buyers purchase them. Link the materials and stores used in each project.
- **c)** Benefits, objectives, goals: Give knitters one place for inspiration, patterns and yarn sources. Goal for the December delivery: the ability for users to create an account and login; they should also be able to experiment the social area by exploring it, sharing projects, and commenting on them.
- **d)** Higher-level specifications: n/a (no SyRS exists for this project).

### 1.3 Product overview

#### 1.3.1 Product perspective
KNIT HAPPENS is a new, standalone product. It is not part of a larger system. Users reach it through a web browser. The data is stored on a server. A block diagram: tbd (it will be the MVC high-level diagram of the Architecture document).

- System interfaces: n/a (standalone product)
- User interfaces: a desktop-first web interface built with React, following the team mockups in `docs/mockups/` and the wireframes of each use case. A mobile app is planned later.
- Hardware interfaces: n/a (no special hardware beyond a computer or smartphone with a browser)
- Software interfaces: a PostgreSQL 17 database, used by the backend through Spring Data JPA. Photo files are stored in a folder on the server.
- Communications interfaces: the browser talks to the backend over HTTP (HTTPS in production) with a JSON REST API under `/api` (see 3.4).
- Memory constraints: n/a (no special limits beyond a normal server)
- Operations: the database and, from next semester on, the backend run in Docker. Backups: tbd.
- Site adaptation requirements: n/a
- Interfaces with services: n/a (no external services; payments are only simulated)

#### 1.3.2 Product functions

- Manage a user account.
- Share projects in a feed, with likes and comments.
- Link materials and stores to a project.
- List patterns for sale.
- Buy patterns.
- Find yarn stores on a map (stretch goal).

##### Overall Use Case Diagram (UCD)

![Use Case Diagram](https://raw.githubusercontent.com/hcirne/knit-happens/refs/heads/main/docs/W4_UseCases/diagrams/use-case-diagram.png)

Source: [use-case-diagram.puml](diagrams/use-case-diagram.puml) (PlantUML).

<!-- Embed from a cloud-hosted diagram (see "UCD embedding" below) so edits to the original propagate here automatically. Do NOT paste a static screenshot. -->

Legend:
- Actor: stick figure
- Use case: ellipse
- System boundary: rectangle labelled with the system name
- Association: solid line between actor and use case
- Dependency: dashed arrow with `<<include>>` or `<<extend>>`
- Scope (December delivery): the 5 use cases in scope are filled in color. All others stay uncolored (or grey).

Detailed use cases:
- [UC-01 Create account](UC1_Create_an_account.md) (CRUD: Create)
- [UC-02 Log in](UC2_Log_in.md)
- [UC-03 Explore projects](UC3_Explore_projects.md) (CRUD: Read)
- [UC-04 Share project](UC4_Share_project.md) (CRUD: Create)
- [UC-05 Comment on project](UC5_Comment_on_project.md) (CRUD: Create)

#### 1.3.3 User characteristics

The UCD uses three actors: a **Visitor** (no account or not logged in), a **Registered User** (logged in), and **Platform User**, the general actor that both of them specialise.

- Knitters: browse, post and comment; assumed comfortable with applications and willing to create an account.
- Designers: list and sell their own patterns; may be the same people as knitters.
- Buyers: buy patterns; may be the same people as knitters.

#### 1.3.4 Limitations

- Payment system is out of scope.
- Knitting only.
- Time limit: six months of work spread across two semesters.
- No copyright checks or moderation.
- Required technologies: see 3.6.

### 1.4 Definitions

| Term | Definition |
| --- | --- |
| Knit Happens | The software product specified in this document. |
| User | Any person who uses Knit Happens. |
| Platform User | The general actor in the UCD: any user, with or without an account. |
| Visitor | A Platform User who has no account or is not logged in. |
| Registered User | A Platform User who has an account and is logged in. |
| Knitter | A user who browses, posts and comments on projects. |
| Designer | A user who lists patterns for sale. |
| Buyer	| A user who purchases a pattern. |
| Pattern | A knitting instructions document, listed for sale by a designer.|
| Project | A finished or ongoing knitting work that a user posts, with photos and details. |
| Project feed | The list of projects posted by users, where they can be liked and commented on.|
| Category | The kind of a project: Sweaters, Hats, Socks, Shawls or Blankets. |
| Comment | A short plain-text message that a registered user writes under a project. |
| Material | A yarn or other item that a user links to a project. |
| Store | A shop that sells yarn or materials and can be linked to a project. |
| Marketplace | The part of Knit Happens where patterns are listed and bought.|
| Listing | A pattern offered for sale in the marketplace, with its price.|

## 2. References

| Ref | Title | Number | Date | Publisher | Source |
|-----|-------|--------|------|-----------|--------|
| [1] | Systems and software engineering: Life cycle processes: Requirements engineering | ISO/IEC/IEEE 29148 | 2018-11 | ISO, IEC, IEEE | ISO store, IEEE Xplore |
| [2] | UML Use Case Diagrams (Topic 6, CSE 308 Design Project I) | n/a | n/a (accessed 2026-10-18) | Design Project I Notes | https://ayan-1829.github.io/CSE-308-Design-Project-I/topics/06-uml-use-case-diagrams.html |


## 3. Requirements
Each requirement must: conform to the 29148 5.2 characteristics, be uniquely identifiable, be cross-referenced to related documents, and describe every input (stimulus), every output (response), and all functions performed in response to an input or in support of an output.

Organization of this section: by type of requirement (3.1 to 3.7). Inside each table, requirements are ordered by use case (UC-01 to UC-05).

Apportioning: this version covers the December delivery (UC-01 to UC-05). Requirements for the marketplace, bookmarks, following, materials and stores (the uncoloured and yellow use cases in the UCD) are deferred to later increments and are not listed yet.

Values marked *(proposal)* come from `backend/src/main/java/com/knithappens/service/Limits.java` and stay proposals until the team confirms them.

### 3.1 Functions
Validity checks on inputs, exact sequence of operations, responses to abnormal situations (overflow, communication, hardware faults, error handling and recovery), effect of parameters, relationship of outputs to inputs.

| ID | Requirement | Priority | Source | Verification |
|----|-------------|----------|--------|--------------|
| FR-001 | The system shall create an account when a visitor enters a valid email, username and password. | High | UC-01 | Test |
| FR-002 | The system shall reject an empty or invalid email or username and name the wrong field with its own message. | High | UC-01 A1 | Test |
| FR-003 | The system shall reject a registration whose email (compared in lower case) or username is already used. | High | UC-01 A3 | Test |
| FR-004 | The system shall reject a password with fewer than 8 or more than 72 characters *(proposal)*. | High | UC-01 A2 | Test |
| FR-005 | After registration, the system shall show "Account created successfully." and offer to log in. | Medium | UC-01 | Test |
| FR-006 | The system shall log in a registered user who enters the correct email and password. | High | UC-02 | Test |
| FR-007 | The system shall answer an unknown email and a wrong password with the same message, "Email or password is incorrect." | High | UC-02 A2 | Test |
| FR-008 | The system shall end a session after 7 days without activity *(proposal)*. | Medium | UC-02 | Test |
| FR-009 | The system shall allow sharing projects and commenting only to logged-in users, and shall ask a visitor to log in or create an account. | High | UC-03 A3, UC-04, UC-05 | Test |
| FR-010 | The system shall save a project when a logged-in user enters a title, a description, a category and at least one photo. | High | UC-04 | Test |
| FR-011 | The system shall reject a project without title, description, category or photo, and mark the missing fields. | High | UC-04 A1 | Test |
| FR-012 | The system shall accept only JPG, PNG and WebP photos of at most 5 MB each *(proposal)*, checked by the first bytes of the file. | High | UC-04 A2 | Test |
| FR-013 | The system shall reject a project with more than 5 photos *(proposal)*. | Medium | UC-04 A2 | Test |
| FR-014 | The system shall show a shared project in the feed with its author and date. | High | UC-04 | Test |
| FR-015 | The system shall show the feed to everyone, including visitors, with the newest project first. | High | UC-03 | Test |
| FR-016 | The system shall show each feed item with its first photo, title and creator. | High | UC-03 | Test |
| FR-017 | The system shall show 50 projects per page *(proposal)* and load further pages on request. | Medium | UC-03 | Test |
| FR-018 | The system shall show a project's photos, description, category and comments when it is opened. | High | UC-03 | Test |
| FR-019 | The system shall show "No projects yet. Be the first to share one." when no projects exist. | Medium | UC-03 A1 | Test |
| FR-020 | The system shall save a plain-text comment by a logged-in user on an existing project. | High | UC-05 | Test |
| FR-021 | The system shall reject an empty comment or one longer than 500 characters *(proposal)*. | High | UC-05 A1 | Test |
| FR-022 | The system shall show comments with author and time, oldest first. | Medium | UC-05 | Test |
| FR-023 | The system shall show "This project is no longer available." when a removed project is opened, and "This project no longer exists." when a removed project is commented on. | Medium | UC-03 A2, UC-05 A2 | Test |
| FR-024 | The system shall save nothing when the user cancels sharing a project. | Low | UC-04 A3 | Test |

### 3.2 Performance requirements
Static (capacity: users, terminals, data volume) and dynamic (transactions per time, normal and peak load). Must be measurable.

| ID | Requirement | Priority | Source | Verification |
|----|-------------|----------|--------|--------------|
| PERF-001 | The system shall return one feed page (50 projects) in less than 2 seconds when 1,000 projects are stored *(proposal)*. | Medium | UC-03 (load time) | Test |
| PERF-002 | The system shall accept one upload request of up to 5 photos of 5 MB each (25 MB of photos, 30 MB per request in total). | Medium | UC-04 | Test |
| PERF-003 | The number of concurrent users at peak load: tbd (decided with the deployment next semester). | Low | tbd | tbd |

### 3.3 Usability requirements
Effectiveness, efficiency, satisfaction, avoidance of harm in specific contexts of use.

| ID | Requirement | Priority | Source | Verification |
|----|-------------|----------|--------|--------------|
| US-001 | The system shall show each input error next to the field it belongs to, with a message that says how to fix it. | High | UC-01, UC-02, UC-04 (A1) | Demonstration |
| US-002 | The system shall keep the values a user entered when a form is rejected. | Medium | UC-04 A1 | Demonstration |
| US-003 | The system shall show on every page whether the user is logged in, with links to log in or create an account. | Medium | UC-02, UC-03 A3 | Demonstration |
| US-004 | The system shall be usable in a desktop browser window at least 1280 pixels wide. Phone screens follow with the mobile app. | Medium | UC-03 | Demonstration |
| US-005 | The system shall follow the team mockups (colours, fonts, layout) on every page. | Low | `docs/mockups/` | Inspection |

### 3.4 Interface requirements
All inputs and outputs. Complements 1.3.1, does not repeat it. Per interface: name, purpose, source/destination, valid range/accuracy/tolerance, units, timing, relationships to other I/O, data formats, command formats, data items.

All interfaces are HTTP endpoints of the backend, called by the React frontend. Every error answer has the format `{ "error": "message" }`, and input errors add `"fields": { "<field>": "message" }`. Status codes: 400 invalid input, 401 not logged in or wrong credentials, 404 not found, 409 already registered.

| ID | Name | Purpose | Source / Destination | Range / Units | Timing | Format | Data items |
|----|------|---------|----------------------|---------------|--------|--------|------------|
| IF-001 | `POST /api/auth/register` | Create an account (UC-01) | Browser → backend → `users` table | see FR-002 to FR-004 | on request | JSON | in: email, username, password; out (201): message, user |
| IF-002 | `POST /api/auth/login` | Log in (UC-02) | Browser → backend | n/a | on request | JSON, sets the session cookie | in: email, password; out (200): user |
| IF-003 | `POST /api/auth/logout` | Log out (UC-02) | Browser → backend | n/a | on request | no body (204) | n/a |
| IF-004 | `GET /api/auth/me` | Tell the frontend who is logged in (UC-02) | Backend → browser | n/a | once when the app loads | JSON | out (200): user, or `null` for a visitor |
| IF-005 | `GET /api/projects?category=&page=` | Read the feed (UC-03) | `projects` table → browser | 50 per page, page from 0 | on request | JSON | out: list of id, title, category, creator, photoUrl, createdAt |
| IF-006 | `GET /api/projects/{id}` | Read one project (UC-03) | `projects`, `photos`, `comments` → browser | n/a | on request | JSON | out: id, title, description, category, creator, createdAt, photos, comments |
| IF-007 | `POST /api/projects` | Share a project (UC-04) | Browser → backend → `projects`, `photos`, photo folder | 1 to 5 photos, 5 MB each | on request | multipart/form-data | in: title, description, category, photos; out (201): message, project |
| IF-008 | `GET /api/uploads/{fileName}` | Deliver a photo file (UC-03, UC-04) | Photo folder → browser | n/a | on request | JPG, PNG or WebP | the file |
| IF-009 | `POST /api/projects/{id}/comments` | Comment on a project (UC-05) | Browser → backend → `comments` table | 1 to 500 characters | on request | JSON | in: body; out (201): id, body, author, createdAt |

### 3.5 Logical database requirements
Types of information, frequency of use, access capabilities, data entities and relationships, integrity constraints, security, data retention.

Entities and relationships: a User has many Projects; a Project has 1 to 5 Photos; a Project has many Comments; a User has many Comments. The schema is created by Flyway migrations in `backend/src/main/resources/db/migration/`. Frequency of use: tbd (the feed is read far more often than it is written). Access: visitors read projects and comments; registered users also create projects and comments.

| ID | Requirement | Priority | Source | Verification |
|----|-------------|----------|--------|--------------|
| DR-001 | The system shall store for each user a username, an email address and a password hash. | High | UCD (UC-01) | Inspection |
| DR-002 | The system shall keep each email address (stored in lower case) and each username unique across all accounts. | High | UCD (UC-01) | Test |
| DR-003 | The system shall store for each project a title, a description, a category, 1 to 5 photos in their order, its author and its publication date. | High | UCD (UC-04) | Inspection |
| DR-004 | The system shall store for each comment its text, its author, its time and the project it belongs to. | High | UCD (UC-05) | Inspection |
| DR-005 | The system shall keep data for tbd (retention period). An account that still owns projects or comments cannot be deleted (deleting accounts is not part of this version). Deleting a project deletes its photos and comments. | Low | tbd | Inspection |

### 3.6 Design constraints
Constraints from external standards, regulations, project limitations.

- Technologies: the backend is Spring Boot 4.2 (Java 21) and holds the Model (JPA entities, repositories, services) and the Controller (REST controllers). The frontend is React (Vite, JavaScript, React Router, plain CSS) and is only the View. The database is PostgreSQL 17 in Docker, accessed through Spring Data JPA (Hibernate), with every schema change as a Flyway migration. Login uses Spring Security with a session cookie, BCrypt password hashes and CSRF protection. Tests are Cucumber-JVM scenarios with Spring Boot Test, MockMvc and Testcontainers. Deployment next semester is Docker on a Linux server, with CI/CD in GitHub Actions. `AGENTS.md` keeps the current list.
- Time: the first delivery (December) covers the five use cases marked in the UCD (UC-01 to UC-05).
- Regulations: tbd (e.g. data protection rules for user accounts and photos).

#### 3.6.1 Standards compliance
Report format, data naming, accounting procedures, audit tracing.

- Report format: n/a (the software produces no reports)
- Data naming: tables and columns in `snake_case` and plural table names (for example `users`, `created_at`); Java classes and fields in `CamelCase`.
- Accounting procedures: n/a (no real payments)
- Audit tracing: tbd

### 3.7 Software system attributes
#### 3.7.1 Reliability
- A project and its photos are saved in one transaction. If one step fails, nothing is saved, and photo files already written for that request are deleted.
- Further reliability targets: tbd.
#### 3.7.2 Availability
tbd (decided with the deployment next semester)
#### 3.7.3 Security

| ID | Requirement | Priority | Source | Verification |
|----|-------------|----------|--------|--------------|
| SEC-001 | The system shall store passwords only in hashed form, never as plain text. | High | UCD (UC-01, UC-02) | Inspection |
| SEC-002 | The system shall protect data exchanged between the user's device and the system against reading by third parties, using HTTPS in production (set up with the deployment next semester). | High | UCD | Test |
| SEC-003 | The system shall allow only logged-in users to share projects and comment on projects (see FR-009). | High | UCD (UC-02) | Test |
| SEC-004 | The system shall refuse every changing request (POST) that does not carry the CSRF token of the session. | High | UC-01, UC-02, UC-04, UC-05 | Test |
| SEC-005 | The system shall show user text (titles, descriptions, comments) as plain text, so it cannot inject code. | High | UC-05 | Inspection, Test |
| SEC-006 | The system shall decide a photo's type from its first bytes and give it a new file name, never using the uploaded name. | High | UC-04 | Test |

#### 3.7.4 Maintainability
- The code follows MVC: Model and Controller in the Spring Boot backend, View in the React frontend (see the Architecture document).
- Every use case has a Cucumber feature file whose scenarios run as automated tests.
- Business limits are kept in one place (`Limits.java`), and the schema changes only through Flyway migrations.
#### 3.7.5 Portability
- The current versions of Chrome, Firefox and Safari on desktop. The exact list of supported browsers: tbd.
- The same Docker setup runs locally and on the server. A mobile app is planned later.

### 3.8 Supporting information
Sample I/O formats, cost analyses, user surveys, background information, problems to be solved, packaging instructions.

- About document (project goals and assumptions): background information
- Tech stack document: background information
- Overall Use Case Diagram: PlantUML source in [diagrams/use-case-diagram.puml](diagrams/use-case-diagram.puml)

State explicitly whether this information is part of the requirements: NO. It is background only.

---

## 4. Verification
Parallel to the subsections of Section 3 (3.1 to 3.7). Approaches and methods planned to qualify the software.

| Section | Requirement ID | Method (inspection / analysis / demonstration / test) | Criteria |
|---------|----------------|-------------------------------------------------------|----------|
| 3.1 | FR-001 | Test | A visitor who enters a valid username, email and password gets an account. |
| 3.1 | FR-002 | Test | Empty fields, invalid emails and invalid usernames are rejected, and the wrong field is named. |
| 3.1 | FR-003 | Test | A second registration with the same email or username is rejected with an error message. |
| 3.1 | FR-004 | Test | A password shorter than 8 or longer than 72 characters is rejected. |
| 3.1 | FR-005 | Test | After registration, "Account created successfully." is shown with a link to log in. |
| 3.1 | FR-006 | Test | A registered user with the correct email and password is logged in. |
| 3.1 | FR-007 | Test | An unknown email and a wrong password both give the same single error message. |
| 3.1 | FR-008 | Test | After 7 days of inactivity, the session ends and a login is required. |
| 3.1 | FR-009 | Test | A visitor who tries to share or comment is prompted to log in or create an account. |
| 3.1 | FR-010 | Test | A logged-in user who enters title, description, category and a photo can share a project. |
| 3.1 | FR-011 | Test | A project without title, description, category or photo is rejected, and the missing fields are marked. |
| 3.1 | FR-012 | Test | JPG, PNG and WebP photos up to 5 MB are accepted. Other files are rejected, even when renamed. |
| 3.1 | FR-013 | Test | A project with 6 photos is rejected. |
| 3.1 | FR-014 | Test | A shared project appears in the feed with its author and date. |
| 3.1 | FR-015 | Test | A visitor sees the feed, with the newest project first. |
| 3.1 | FR-016 | Test | Each feed item shows first photo, title and creator. |
| 3.1 | FR-017 | Test | The feed shows 50 projects per page and loads the next page on request. |
| 3.1 | FR-018 | Test | Opening a project shows all photos, the description, the category and the comments. |
| 3.1 | FR-019 | Test | With no projects, the feed shows "No projects yet. Be the first to share one." |
| 3.1 | FR-020 | Test | A logged-in user can add a text comment to a project. |
| 3.1 | FR-021 | Test | An empty comment, or one longer than 500 characters, is rejected. |
| 3.1 | FR-022 | Test | Comments show author and time, oldest first. |
| 3.1 | FR-023 | Test | Opening or commenting on a removed project shows the matching error, and nothing is saved. |
| 3.1 | FR-024 | Test | After Cancel, no project is saved. |
| 3.2 | PERF-001, PERF-002 | Test | A feed page is answered within the limit, and 5 photos of 5 MB are accepted in one request. PERF-003: tbd. |
| 3.3 | US-001 to US-005 | Demonstration, Inspection | A team member walks through each use case in the browser and compares the pages with the mockups. |
| 3.4 | IF-001 to IF-009 | Test | The Cucumber scenarios call each endpoint and check the status code, the JSON fields and the error format. |
| 3.5 | DR-001 to DR-005 | Inspection, Test | The stored data matches each DR row (DR-002: duplicate email is refused). |
| 3.6 | n/a | n/a | Design constraints are checked by review, not tested. |
| 3.7 | SEC-001 to SEC-006 | Inspection, Test | Passwords are not readable in storage, traffic is protected, restricted actions need a login, requests without a CSRF token are refused, user text is not run as code, and renamed non-image files are refused. |

---

## 5. Appendices

### 5.1 Assumptions and dependencies
Factors that affect the requirements. Not design constraints. If they change, the requirements may change.

- Knitters are comfortable using an app and willing to create an account.
- Knitters enjoy showing off finished projects and are willing to upload photos.
- Independent designers want a simple place to sell patterns, and buyers are willing to pay for them (tbd: applies to later releases only, see the UCD scope note).
- Yarn and store data is available from public sources or can be entered by users, and stays reasonably accurate (applies to store features only, not to the December delivery).
- Focusing on knitting only (no crochet, sewing or other crafts) is enough to build something useful in one semester.
- Users upload only their own patterns and photos. Copyright handling and moderation are beyond this project.
- Dependencies: a Linux server with Docker for hosting (next semester); supported browsers: tbd (see 3.7.5).

### 5.2 Acronyms and abbreviations

| Term | Meaning |
|------|---------|
| SRS | Software Requirements Specification |
| UCD | Use Case Diagram |
| UC | Use Case |
| UML | Unified Modeling Language |
| FR | Functional Requirement |
| DR | Database Requirement |
| SEC | Security Requirement |
| PERF | Performance Requirement |
| US | Usability Requirement |
| IF | Interface Requirement |
| API | Application Programming Interface |
| CRUD | Create, Read, Update, Delete |
| CSRF | Cross-Site Request Forgery |
| HTTPS | Hypertext Transfer Protocol Secure |
| JPA | Jakarta Persistence API |
| JSON | JavaScript Object Notation |
| MVC | Model View Controller |
| REST | Representational State Transfer |
| MB | Megabyte |
