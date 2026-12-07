# Knit Happens

A project-sharing community for knitters.

Fabian · Henrique · Mariana

[Screenshot to capture from the current Explore page with a populated feed. Show the photos, titles and makers on a few project cards. The Explore mockup can stand in if labeled “Design mockup.”]

# One place for a knitting project

Bring inspiration, patterns and yarn sources together around the projects people make.

[Two-panel illustration following a knitter planning a sweater. Today, inspiration comes from a community feed, instructions from a pattern site and yarn from a shop. In the Knit Happens vision, the finished project connects the pattern and yarn used to the conversation with other knitters. Label the second panel “Product vision.”]

# The first delivery gives knitters a place to share

[Landscape adaptation of the overall use case diagram in the SRS. Highlight the five implemented use cases under “First delivery.” Visitors can Create account, registered users can Log in, Share project and Comment on project, and the shared Platform User actor can Explore projects. Keep the link from Comment on project to Explore projects at the project detail page. Group pattern listings, materials and stores, and community extensions in a muted “Future scope” area inside the system boundary.]

# Requirements we can verify

Selected requirements from the Software Requirements Specification (SRS).

| Requirement | What the product must do | Verification method |
| --- | --- | --- |
| Functional · FR-003 | Reject registration if the email address or username is already in use. | Acceptance test |
| Functional · FR-010 | Let signed-in users publish a project with a title, description, category and at least one photo. | Acceptance test |
| Usability · US-001 | Show input errors next to the relevant field and explain how to fix them. | Browser check |
| Security · SEC-001 | Store passwords as hashes. | Code inspection |

# The team behind Knit Happens

[Team photo or portraits to supply. Place the names and roles alongside the corresponding people.]

- **Fabian** · Integration and architecture
- **Henrique** · Systems analysis and architecture
- **Mariana** · Project management and process engineering

# How we work in iterations

The Rational Unified Process (RUP) sets goals for each phase and breaks the work into iterations. Each iteration gives us something to review or test while there’s still time to act on what we learn.

[Four-phase RUP diagram with short iteration blocks within the phases. Label Inception “Agree on the vision and scope,” Elaboration “Refine use cases and test architectural choices,” Construction “Build and verify in increments,” and Transition “Prepare for delivery.” Use Share project to illustrate work across iterations. The wireframe helps refine what users need to submit, and the automated scenarios check the implemented publishing behavior.]

[Rational Unified Process reference](https://www.redbooks.ibm.com/redpapers/pdfs/redp3877.pdf#page=7)

# From scope to a working community

[Milestone timeline grounded in repository artifacts. October shows the first SRS and five use case specifications. November shows the archived Next.js prototype. A small 26 November marker shows the Spring Boot and React foundation merge after architectural feedback. Early December shows the community increment, with comments added and an acceptance test run recorded.]

# How we manage our Scrum sprints

[Actual YouTrack sprint board crop to supply. Show one sprint’s name and dates, a related set of issues and their assignees and states, so the audience can see what the team took on and what was complete. The available YouTrack_Tickets.png supports a fallback labeled “Foundation issues in YouTrack.” Its KH-62 epic shows domain and persistence (KH-112) and build verification (KH-114) as Done, with the fresh-clone check (KH-115) To Do.]

[YouTrack sprint board link to supply and verify for client access]

# From ticket to merged code

[Three connected evidence crops for KH-124 Comment API. Start with the actual YouTrack issue. Show its linked task in the IDE alongside the Git branch `KH-124-uc05-comment-api`. End on GitHub pull request #22. Show the Cucumber steps commit (`e9b7a16`), then the API implementation commit (`ebbb90c`) and the merge. Supply the actual ticket and IDE integration captures. Use the local Git history for the final crop if the pull request is inaccessible.]

[GitHub pull request #22](https://github.com/hcirne/knit-happens/pull/22)

# How Knit Happens uses MVC

[System diagram following the browser’s HTTP requests and API responses. The View is React in the browser. Inside Java Spring Boot, the Controller is Spring MVC and handles requests. Spring Security checks sessions and access at the API boundary. Model services apply rules through domain objects and use Spring Data JPA to persist data. Show PostgreSQL in Docker for users, projects, comments and photo metadata, and local file storage for the images.]

# How the code models a shared project

[Zoom into the MVC diagram with a focused UML class view. In Controller, show `ProjectController` using `ProjectService`. In Model, show the service’s dependencies on `ProjectRepository` and the `PhotoStorage` interface, implemented by `LocalPhotoStorage`. Center the domain relationships on `Project`. A `User` can author many projects and many comments. Each `Comment` and each `Photo` belongs to one project. Mark `Project.addPhoto(fileName)` as the method that enforces the upper photo limit. On the storage interface, show how the service can use a different storage implementation through the same contract.]

# Two requirements written as tests

**UC-01 · Create account · FR-003**

[Readable crop from `uc1_create_account.feature` showing “The email is already used.” Keep the existing-account setup and both outcomes visible. The system returns an error and creates no new account.]

**UC-04 · Share project · FR-010**

[Readable crop from `uc4_share_project.feature` showing “Share a project successfully.” Keep the publish step and both outcomes visible. The system saves the project and “Cozy Winter Scarf” appears in the feed.]

# What the acceptance tests exercise

[Reuse the MVC system diagram. Start at the two Gherkin feature files and show Cucumber running their Java steps through MockMvc at the Spring MVC API. Highlight the Spring Boot application and the real PostgreSQL database started by Testcontainers. Mark checks on API responses and saved records, with a temporary local folder for test photo uploads. Keep the React View visible but faded, outside the test boundary.]

# The acceptance tests in action

[Screencast to capture on the presentation build. Show `./mvnw verify` executing the suite and end on the generated Cucumber report with readable results for Create account and Share project.]

Recorded run · 2 Dec 2026 · Create account 4/4 passed · Share project 4/4 passed

# Live demonstration

[Live application]

[GitHub repository](https://github.com/hcirne/knit-happens)
