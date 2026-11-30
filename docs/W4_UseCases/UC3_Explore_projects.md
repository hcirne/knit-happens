# UC3: Explore projects

**Type:** CRUD – Read (reads shared projects)
**Primary actor:** Platform User (User or Registered User)
**Related use cases:** UC4 (creates the projects shown in the feed), UC5 (`<<extend>>`s this use case at the extension point "Project details shown")

## 1. Use-Case Name
Explore projects

### 1.1 Brief Description
A user browses the feed of shared knitting projects to find inspiration and opens a project to see its details. No login is required.

Behavior as executable scenarios: [UC3 feature file](../features/uc3_explore_projects.feature)

## 2. Flow of Events

### 2.1 Wireframe
![UC3 wireframe – explore projects](wireframes/uc3-explore-project.png)

### 2.2 Activity Diagram
![UC3 activity diagram](diagrams/uc3-explore-projects.png)

### 2.3 Basic Flow
1. The user opens the project feed.
2. The system checks whether shared projects exist.
3. The system shows the projects as cards with photo, title and creator, newest first.
4. The user scrolls and selects a project.
5. The system shows the project details.
6. The use case ends.

### 2.4 Alternative Flows

**A1: No projects exist** (at step 2)
1. The system shows the empty-state message "No projects yet. Be the first to share one."
2. The use case ends.

**A2: Project no longer exists** (at step 5)
1. The system shows the error "This project is no longer available."
2. The system refreshes the feed.
3. The flow continues at step 3.

**A3: User wants to interact** (after step 5)
1. A Visitor wants to use a function that needs an account, such as commenting.
2. The system shows "Log in or create an account to comment." with links to UC2 and UC1.
3. The use case ends. UC2 or UC1 can be started.

A Registered User can instead comment directly on the project details page. That is UC5, which extends this use case at the extension point "Project details shown".

## 3. Special Requirements
- The feed must load quickly and work on phone screens. Maximum load time: *tbd*.
- Sorting of the feed: newest first.
- Number of projects loaded at once (paging): 50 per page (*proposal until the team confirms it*).

## 4. Preconditions
None. A login is not required.

## 5. Postconditions
- The user has viewed projects. No data is changed.

## 6. Extension Points
- **Project details shown** (after step 5): UC5 Comment on project extends this use case here. A Registered User can write a comment on the project that is shown.


