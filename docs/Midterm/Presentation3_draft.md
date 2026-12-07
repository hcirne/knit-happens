# **Knit Happens**

**Connecting knitters, inspiring creativity.**

A community platform for knitting enthusiasts.

Henrique · Mariana · Fabian

[Maybe screenshot of the application]

# **Agenda**

1. Understanding your needs
2. Our development process
3. Software architecture and quality
4. Live demonstration

# **Vision**

Knitters currently use different platforms to discover inspiration, find patterns and source materials.

**We want to bring these activities together.**

- Discover and share knitting projects
- Connect with the knitting community
- Discover patterns and materials

# **Scope & Use Cases**

**First milestone: Establish the social foundation of Knit Happens.**

- Create an account
- Log in
- Explore projects
- Share a project
- Comment on a project

[Overall use case diagram with clearly highlighted semester scope]

# **Software Requirements**

From user needs to concrete, verifiable requirements.

| Functional                   | Non-functional                                  |
| ---------------------------- | ----------------------------------------------- |
| Publish projects with photos | Usability: clear input validation               |
| Explore the project feed     | Security: protected user credentials            |
| Comment on projects          | Maintainability: separation of responsibilities |

[Extract from the SRS showing requirements, priorities and verification methods]

# **Our Development Methodology**

**Structured development with room for change.**

Rational Unified Process (RUP)

- Inception — Understand the vision and scope
- Elaboration — Refine requirements and establish architecture
- Construction — Implement and test functionality
- Transition — Deliver the product to users

[Diagram of RUP phases and iterations]

Iterative development allows us to identify problems early and adapt based on feedback.

# **From Concept to Working Product**

[Project timeline showing the major development stages]

- Vision and requirements
- Use case specifications and wireframes
- Initial prototype
- Architectural revision following feedback
- Implementation and automated testing

**Adapting our approach:** Transition from Next.js to Spring Boot and React to better support object-oriented design and architectural separation.

# **Sprint-Based Project Management**

- Prioritized tasks
- Clear responsibilities
- Incremental implementation
- Regular feedback and adaptation

[Screenshot of the actual YouTrack sprint board]

[Link to YouTrack project]

# **Integrated Development Workflow**

**Traceable development from task to implementation.**

[Workflow diagram: YouTrack → IDE → Git branch and commits → GitHub pull request → Review and merge]

Example: KH-124 — Comment API

- Task with a unique identifier
- Failing Cucumber tests committed first
- Implementation committed afterwards
- Pull request merged

[Screenshots showing the corresponding YouTrack task, IDE integration and GitHub pull request]

# **Our Software Architecture**

**Clear separation of responsibilities through MVC.**

| View             | Controller       | Model             |
| ---------------- | ---------------- | ----------------- |
| React            | Spring MVC       | Java domain model |
| User interaction | REST API         | Business logic    |
| Presentation     | Request handling | Data persistence  |

**Supporting technologies**

- PostgreSQL — relational database
- Spring Data JPA — persistence
- Spring Security — authentication and access control
- Docker — reproducible database environment

[High-level architecture diagram showing the frontend, backend, database and photo storage, with MVC responsibilities highlighted]

# **Object-Oriented Design**

[Class diagram with MVC responsibilities highlighted]

**Key design principles**

- Encapsulation — domain objects protect their own rules
- Abstraction — storage implementation hidden behind an interface
- Separation of concerns — controllers, services and repositories have distinct responsibilities

Example: `PhotoStorage` allows the storage implementation to be replaced without changing the project's business logic.

# **Architecture in Action**

**What happens when a user publishes a project?**

[Sequence diagram for Share Project]

- View collects user input
- Controller handles the request
- Model validates and saves the project
- View displays the result

Business logic remains independent of the user interface.

# **Automated Functional Testing**

**Verify that the software meets user requirements.**

Requirements → Gherkin scenarios → Cucumber → Test results

| Use case       | Example scenarios                                       |
| -------------- | ------------------------------------------------------- |
| Create account | Successful registration, duplicate email, invalid input |
| Share project  | Successful publication, missing fields, invalid photo   |

[Extract from the Share Project Gherkin feature file]

Cucumber tests execute against the backend using a real PostgreSQL test database.

[Screencast of automated test execution and results]

# **Why Knit Happens?**

- **Focused on user needs** — clearly defined vision and scope
- **Adaptable development** — iterative process and feedback
- **Maintainable software** — structured architecture and object-oriented design
- **Verifiable functionality** — automated acceptance tests

# **Live Demonstration**

**From individual creation to community interaction.**

### **Share → Explore → Comment**

- Share a knitting project
- Discover projects in the community
- Interact through comments

[Live application]

[GitHub repository](https://github.com/hcirne/knit-happens?utm_source=chatgpt.com)
