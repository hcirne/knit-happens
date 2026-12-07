#import "../layouts/slides.typ": cover, slide, columns, placeholder, data-table

#cover[KNIT HAPPENS][
  KNIT HAPPENS

  The community platform for knitting enthusiasts.

  Henrique · Mariana · Fabian
]

#slide[Agenda][]

#slide[Client vision][
  #columns(widths: (1.35fr, 1fr), [
    Knitters currently use different platforms and miss interconnection.

    KNIT HAPPENS brings these fragemented activities together in a single platform to create a wholesome knitting experience.

    - A digital platform for knitting enthusiasts
    - Discover inspiration and other knitting projects
    - Share creations and exchange feedback
    - Find patterns and materials in one place
  ], placeholder(330pt)[Nice knitting picture])
]

#slide[Focused foundation: the scope of use cases][
  #placeholder(390pt)[Use case diagram]
]

#slide[Requirements][
  *Functional*

  - Visitors can explore projects without an account.
  - Publishing requires a title, description, category and photo.
  - Only authenticated users can share and comment.

  *Non-Functional*

  #data-table(
    (1fr, 2.5fr),
    ([Aspect], [Example]),
    [Usability], [Clear, field-specific input error messages],
    [Security], [Passwords stored in hashed form],
    [Maintainability], [Separation of responsibilities through MVC],
  )
]

#slide[Structured development with room for change][
  #columns(widths: (1.65fr, 1fr), [
    *Rational Unified Process (RUP)*

    An iterative software development framework that organizes development into phases with clearly defined objectives.

    - Inception — Understand the vision and scope
    - Elaboration — Refine requirements and establish architecture
    - Construction — Implement and test functionality
    - Transition — Deliver the product to users
  ], placeholder(280pt)[Diagram of RUP phases and iterations])

  Iterative development allows us to identify problems early and adapt based on feedback.
]

#slide[Sprint-based project management][
  #columns(widths: (1fr, 1.65fr), [
    - Prioritized tasks
    - Clear responsibilities
    - Incremental implementation
    - Regular feedback and adaptation
  ], [
    #placeholder(278pt)[Scrum picture like Common Playground p. 7]
    #v(16pt)
    #block(width: 165pt, placeholder(70pt)[YouTrack logo])
  ])
]

#slide[Our development workflow][
  #placeholder(105pt)[Workflow diagram: YouTrack → IDE → Git branch and commits → GitHub pull request → Review and merge]
  #v(16pt)
  #columns(widths: (1fr, 1.35fr), [
    Example: KH-124 — Comment API

    - Task with a unique identifier
    - Failing Cucumber tests committed first
    - Implementation committed afterwards
    - Pull request merged
  ], placeholder(255pt)[Screenshots showing the corresponding YouTrack task, IDE integration and GitHub pull request])
]

#slide[Tracking cumulative effort][
  #placeholder(390pt)[YouTrack cumulative effort chart, showing the different RUP disciplines over the semester]
]

#slide[Tech stack][
  #columns(widths: (1.8fr, 1fr), data-table(
    (1fr, 1.6fr),
    ([Technology], [Purpose]),
    [React], [Interactive user interface],
    [Java / Spring Boot], [Object-oriented backend and application logic],
    [Spring Data JPA], [Object-relational persistence],
    [PostgreSQL], [Relational data storage],
    [Spring Security], [Authentication and access control],
    [Docker], [Reproducible database environment],
  ), placeholder(355pt)[Technology logos grouped according to their position in the system architecture])
]

#slide[MVC][
  - View: React application in the browser
  - Controller: Spring MVC REST controllers
  - Model: Java services, domain entities, repositories and storage
  - Communication: HTTP / REST API
  - Persistence: PostgreSQL and photo storage
  - Spring Boot boundary encompassing Model and Controller\]

  #data-table(
    (1fr, 1fr, 1.25fr),
    ([View], [Controller], [Model]),
    [User interface], [Request handling], [Business logic and data],
  )
]

#slide[Architecture][
  #placeholder(390pt)[big class diagram]
]

#slide[Why choose us?][
  - Deep domain expertise. We understand knitting and have tight bounds to the community.
  - State of the art project management tooling and techniques.
  - Sound architecture with a modern tech stack. Ensuring future maintainability.
  - Extensive Documentation in GitHub and weekly development blog posts.
  - Automated functional testing. (next)
  - A working prototype. (last)
]

#slide[Automated functional testing][
  #placeholder(390pt)[Feature file screenshot]
]

#slide[Live demo][
  #placeholder(390pt)[Application screenshot]
]

#slide[Thank you][]
