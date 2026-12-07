# **Knit Happens**

**Connecting knitters, inspiring creativity.**

A community platform for knitting enthusiasts.

Henrique · Mariana · Fabian

# **The knitting experience today**

- Discovering inspiration
- Finding the right pattern
- Finding suitable yarn and materials
- Sharing the finished creation

These activities naturally belong together — but are spread across different platforms.

# **Our vision: One platform for knitters**

[Three interconnected product areas centered around knitting projects]

| Community            | Patterns               | Materials          |
| -------------------- | ---------------------- | ------------------ |
| Discover inspiration | Discover patterns      | Find suitable yarn |
| Share creations      | Publish patterns       | Document materials |
| Exchange feedback    | Connect with designers | Discover stores    |

From the first idea to the finished creation.

# **From vision to first delivery**

**Establishing the social foundation of Knit Happens.**

[Overall use case diagram, distinguishing current and future semester scope]

Our first delivery enables knitters to discover, share and discuss projects.

The pattern marketplace and material-related functionality follow in later increments.

# **What we expect from our application**

### **Functional requirements**

- Visitors can explore the community without creating an account.
- Registered users can publish projects with descriptions and photos.
- Invalid or incomplete submissions are rejected.

### **Non-functional requirements**

- **Usability:** Clear, field-specific error messages.
- **Security:** Passwords are stored in hashed form.
- **Maintainability:** Clear separation of responsibilities.

[Small screenshot demonstrating input validation in the application]

# **Our development methodology**

**Rational Unified Process (RUP)**

A structured, iterative approach to software development.

[Traditional RUP diagram showing phases, iterations and overlapping development disciplines]

| Phase        | Main objective                       |
| ------------ | ------------------------------------ |
| Inception    | Establish vision and scope           |
| Elaboration  | Refine requirements and architecture |
| Construction | Develop and verify functionality     |
| Transition   | Prepare for delivery                 |

Iterative development allows us to evaluate intermediate results, incorporate feedback and adapt before completing the entire system.

# **How our project evolved**

[Horizontal timeline with dates and small representations of actual project artifacts]

**October**

- Vision and requirements
- Use case specifications
- Wireframes

**November**

- Initial prototype
- Architectural revision following feedback

**December**

- Community functionality
- Automated functional tests

[Small comparison of an early wireframe and the current application]

# **How we organize our work**

[Actual YouTrack sprint board showing sprint information, assigned tasks and their states]

- Sprint planning and incremental delivery
- Work organized into epics and tasks
- Visible responsibilities and task progress

[Link to YouTrack]

# **Our development effort**

[YouTrack cumulative effort chart, differentiated by RUP discipline]

[Legend showing the corresponding disciplines]

Recorded development effort throughout the semester.

# **From task to implementation**

[Connected screenshots of YouTrack, IDE and GitHub]

**Example: KH-124 — Comment API**

| YouTrack        | IDE & Git          | GitHub               |
| --------------- | ------------------ | -------------------- |
| Define the task | Implement and test | Review and integrate |

- Define expected behavior through Cucumber scenarios.
- Implement the functionality.
- Integrate the tested implementation through a pull request.

[GitHub pull request #22](https://github.com/hcirne/knit-happens/pull/22?utm_source=chatgpt.com)

# **Our software architecture**

**Model–View–Controller (MVC)**

[System architecture diagram showing the following components and their relationships:

- View: React application in the browser
- REST API connecting frontend and backend
- Spring Boot containing Model and Controller
- Spring Security at the API boundary
- Spring Data JPA connecting the Model to PostgreSQL
- Local photo storage

Technology logos and MVC regions integrated directly into the diagram.]

The frontend handles user interaction, while the backend owns the business rules and data access.

# **Inside our application**

[Readable class diagram showing the architectural regions, representative classes and domain relationships]

### **Our core domain**

- Users share projects.
- Projects contain photos.
- Users interact with projects through comments.

[Highlight User, Project, Photo and Comment within the class diagram]

# **Designing for maintainability**

**Example: Photo storage**

[Focused UML class diagram showing ProjectService depending on the PhotoStorage interface, with LocalPhotoStorage as its current implementation and a possible future CloudPhotoStorage implementation]

| Current implementation | Possible future extension |
| ---------------------- | ------------------------- |
| Local file storage     | Cloud storage             |

The storage mechanism can be replaced without changing the project's business logic.

# **Our testing architecture**

[Reuse of the system architecture diagram, highlighting the automated testing boundary around the backend and database. React remains visible outside this boundary.]

**Gherkin & Cucumber**

Describe expected application behavior and execute it as automated scenarios.

**MockMvc & Testcontainers**

Exercise the backend interfaces against a real PostgreSQL test database.

Verify both application responses and persisted data.

# **From requirements to automated tests**

### **Create account**

[Readable extract of the Gherkin scenario for registration with an already registered email address]

The application must reject the registration without creating another account.

### **Share project**

[Readable extract of the Gherkin scenario for successfully publishing a knitting project]

The application must save the project and make it discoverable in the feed.

# **Automated functional tests**

[Screencast of Cucumber test execution]

[Test report showing executed scenarios and results for Create Account and Share Project]

# **Live demonstration**

[Application screenshot]

[GitHub repository](https://github.com/hcirne/knit-happens)

