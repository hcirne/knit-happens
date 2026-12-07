# Title
## KNIT HAPPENS

KNIT HAPPENS

The community platform for knitting enthusiasts.

Henrique · Mariana · Fabian


# Agenda
## Agenda
// Fill the agenda


# Business need / Problem and vision
## Client vision
Knitters currently use different platforms and miss interconnection.

KNIT HAPPENS brings these fragemented activities together in a single platform to create a wholesome knitting experience.

- A digital platform for knitting enthusiasts
- Discover inspiration and other knitting projects
- Share creations and exchange feedback
- Find patterns and materials in one place

[Nice knitting picture]


# Business need / Use cases (5) and scope
## Focused foundation: the scope of use cases

[Use case diagram]


# Business need / SRS: functional requirements, non-functional requirements
## Requirements

**Functional**
- Visitors can explore projects without an account.
- Publishing requires a title, description, category and photo.
- Only authenticated users can share and comment.

**Non-Functional**
| Aspect          | Example                                    |
| --------------- | ------------------------------------------ |
| Usability       | Clear, field-specific input error messages |
| Security        | Passwords stored in hashed form            |
| Maintainability | Separation of responsibilities through MVC |


# Project management / RUP and iterative development: explain what and why, without assuming client knowledge
## Structured development with room for change

**Rational Unified Process (RUP)**

An iterative software development framework that organizes development into phases with clearly defined objectives.

- Inception — Understand the vision and scope
- Elaboration — Refine requirements and establish architecture
- Construction — Implement and test functionality
- Transition — Deliver the product to users

[Diagram of RUP phases and iterations]

Iterative development allows us to identify problems early and adapt based on feedback.


# Project management / Scrum sprints, (link to YouTrack)
## Sprint-based project management

- Prioritized tasks
- Clear responsibilities
- Incremental implementation
- Regular feedback and adaptation

[Scrum picture like Common Playground p. 7]
[YouTrack logo]


# Project management / GitHub and YouTrack–Git–IDE integration
## Our development workflow

[Workflow diagram: YouTrack → IDE → Git branch and commits → GitHub pull request → Review and merge]

Example: KH-124 — Comment API

- Task with a unique identifier
- Failing Cucumber tests committed first
- Implementation committed afterwards
- Pull request merged

[Screenshots showing the corresponding YouTrack task, IDE integration and GitHub pull request]

# project evolution
## Tracking cumulative effort

[YouTrack cumulative effort chart, showing the different RUP disciplines over the semester]


# Technical ability and quality / Software architecture and MVC
## Tech stack
| Technology         | Purpose                                       |
| ------------------ | --------------------------------------------- |
| React              | Interactive user interface                    |
| Java / Spring Boot | Object-oriented backend and application logic |
| Spring Data JPA    | Object-relational persistence                 |
| PostgreSQL         | Relational data storage                       |
| Spring Security    | Authentication and access control             |
| Docker             | Reproducible database environment             |

[Technology logos grouped according to their position in the system architecture]

## MVC
- View: React application in the browser
- Controller: Spring MVC REST controllers
- Model: Java services, domain entities, repositories and storage
- Communication: HTTP / REST API
- Persistence: PostgreSQL and photo storage
- Spring Boot boundary encompassing Model and Controller]

| View           | Controller       | Model                   |
| -------------- | ---------------- | ----------------------- |
| User interface | Request handling | Business logic and data |


# Technical ability and quality / Class diagram / visual representation of code
## Architecture
[big class diagram]

## Why choose us?

- Deep domain expertise. We understand knitting and have tight bounds to the community.
- State of the art project management tooling and techniques.
- Sound architecture with a modern tech stack. Ensuring future maintainability.
- Extensive Documentation in GitHub and weekly development blog posts.
- Automated functional testing. (next)
- A working prototype. (last)


# Technical ability and quality / Automated functional testing: two use cases, Cucumber, feature files, screencast
## Automated functional testing

[Feature file screenshot]

// Switch to screencast here.


# Live demonstration
## Live demo

[Application screenshot]

// Share → Explore → Comment
// Live, 2–3 use cases (no login, CRUD counts as one)


# Thanks and Links
## Thank you
// Link to GitHub
// Link to YouTrack
// Link to blog.

