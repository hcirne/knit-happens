# **Knit Happens**

A community platform for knitting enthusiasts.

[Project logo alongside a collection of knitting projects]

Fabian · Henrique · Mariana

# **Everything starts with an idea**

[Illustration of a knitter switching between different platforms for three activities]

- Finding inspiration and connecting with other knitters
- Discovering knitting patterns
- Finding suitable yarn and materials

**Three interconnected activities — a fragmented digital experience.**

# **One platform for knitters**

[Conceptual illustration of three interconnected product areas, with Knit Happens at the center]

| Community            | Patterns               | Materials          |
| -------------------- | ---------------------- | ------------------ |
| Discover inspiration | Discover patterns      | Find suitable yarn |
| Share creations      | Publish patterns       | Document materials |
| Exchange feedback    | Connect with designers | Discover stores    |

From discovering an idea to sharing the finished creation.

# **From vision to first milestone**

[Overall use case diagram with highlighted semester scope]

**Semester 1 — Community foundation**

- Create account
- Log in
- Explore projects
- Share project
- Comment on project

**Further development:** Extend community functionality, pattern marketplace and material information.

# **What our application must deliver**

### **Functional requirements**

- Everyone can explore shared projects.
- Registered users can publish projects and interact with others.

### **Non-functional requirements**

| Aspect          | Example                                    |
| --------------- | ------------------------------------------ |
| Usability       | Clear, field-specific input error messages |
| Security        | Passwords stored in hashed form            |
| Maintainability | Separation of responsibilities through MVC |

[Application screenshot showing a concrete example of input validation]

# **The team behind Knit Happens**

[Team photos alongside names and responsibilities]

| Fabian       | Henrique         | Mariana             |
| ------------ | ---------------- | ------------------- |
| Integration  | Systems analysis | Project management  |
| Architecture | Architecture     | Process engineering |

# **How we work**

**Rational Unified Process (RUP)**

A structured, iterative software development process.

[Visualization of the four RUP phases and development disciplines across multiple iterations, adapted to illustrate our project activities]

- Establish the vision and scope.
- Refine requirements and architecture.
- Develop and verify functionality incrementally.

Each iteration allows us to incorporate feedback and reduce uncertainty before proceeding.

# **From concept to implementation**

[Horizontal project timeline with representative artifacts from the actual development stages]

| Milestone                | Result                                      |
| ------------------------ | ------------------------------------------- |
| Project conception       | Vision and product scope                    |
| Requirements engineering | Use cases and SRS                           |
| Interaction design       | Wireframes and mockups                      |
| Initial implementation   | Working prototype                           |
| Architectural revision   | Transition to Spring Boot and React         |
| Current increment        | Community functionality and automated tests |

[Small visual comparison between the initial wireframe and current application]

# **Organizing our work**

[Actual YouTrack sprint board]

- Development organized into sprints.
- Epics structure larger areas of work.
- Tasks connect activities, responsibilities and progress.

[Link to YouTrack]

# **Tracking our progress**

[YouTrack cumulative effort chart, showing the different RUP disciplines over the semester]

[Potential additional chart showing sprint progress or effort distribution, depending on available meaningful data]

# **From task to implementation**

[Visual workflow connecting YouTrack, IDE and GitHub]

**Example: KH-124 — Comment API**

| YouTrack     | IDE                        | GitHub                   |
| ------------ | -------------------------- | ------------------------ |
| Defined task | Implementation and testing | Commits and pull request |

[Actual ticket, corresponding IDE integration and associated GitHub pull request, with the shared issue identifier highlighted]

# **Our system architecture**

[Large architecture diagram integrating technologies and MVC responsibilities:

- View: React application in the browser
- Controller: Spring MVC REST controllers
- Model: Java services, domain entities, repositories and storage
- Communication: HTTP / REST API
- Persistence: PostgreSQL and photo storage
- Spring Boot boundary encompassing Model and Controller]

| View           | Controller       | Model                   |
| -------------- | ---------------- | ----------------------- |
| User interface | Request handling | Business logic and data |

# **Technologies and responsibilities**

| Technology         | Purpose                                       |
| ------------------ | --------------------------------------------- |
| React              | Interactive user interface                    |
| Java / Spring Boot | Object-oriented backend and application logic |
| Spring Data JPA    | Object-relational persistence                 |
| PostgreSQL         | Relational data storage                       |
| Spring Security    | Authentication and access control             |
| Docker             | Reproducible database environment             |

[Technology logos grouped according to their position in the system architecture]

# **Inside our application**

[Class diagram showing representative frontend and backend structures, with MVC regions and relationships highlighted]

**Separation of responsibilities**

- Controllers handle requests and responses.
- Services coordinate application operations.
- Domain objects encapsulate data and rules.
- Repositories handle persistence.

# **Designed for change**

**Example: Project photo storage**

[Small class diagram showing ProjectService depending on the PhotoStorage interface, implemented by LocalPhotoStorage. A possible future CloudPhotoStorage implementation is shown with a dashed outline.]

| Today              | Possible future extension |
| ------------------ | ------------------------- |
| Local file storage | Cloud-based photo storage |

The storage implementation can change without changing the project's business logic.

# **How we verify functionality**

[Reuse of the system architecture diagram, highlighting the automated functional testing boundary around the Spring Boot backend and PostgreSQL test database]

| Technology     | Responsibility                          |
| -------------- | --------------------------------------- |
| Gherkin        | Describe expected behavior              |
| Cucumber       | Execute scenarios                       |
| MockMvc        | Exercise backend interfaces             |
| Testcontainers | Provide a real PostgreSQL test database |

From specified user behavior to automated verification.

# **Testing our use cases**

### **Create account**

- Successful registration
- Duplicate email address
- Invalid input

### **Share project**

- Successful publication
- Missing required fields
- Invalid photo upload

[Selected extracts from the two actual Gherkin feature files]

# **Automated tests in action**

[Screencast of Cucumber test execution]

[Actual test results, highlighting the executed use cases and successful scenarios]

# **Live demonstration**

[Application screenshot]

[GitHub repository](https://github.com/hcirne/knit-happens?utm_source=chatgpt.com)

*Draft note: YouTrack evidence, IDE integration screenshots and current test execution results still need to be supplied or verified. The live demonstration is intentionally left undeveloped.*
