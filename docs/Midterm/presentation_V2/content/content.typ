#import "../layouts/slides.typ": cover, slide, columns, figure, placeholder, data-table, workflow

#let youtrack-report = "https://knithappens.youtrack.cloud/reports/"

#cover[KNIT HAPPENS][
  KNIT HAPPENS

  The community platform for knitting enthusiasts.

  Henrique · Mariana · Fabian
]

#slide[Agenda][
  #v(26pt)
  #set text(size: 27pt)
  #set list(spacing: 0.65em)
  - Business need
  - Project management
  - Project evolution
  - Technical ability and quality
  - Live demonstration
  - Thanks and links
]

#slide[Client vision][
  #columns(widths: (1.12fr, 1fr), alignment: horizon, [
    #set text(size: 21pt)
    Knitters currently use different platforms and miss interconnection.

    KNIT HAPPENS brings these fragemented activities together in a single platform to create a wholesome knitting experience.

    - A digital platform for knitting enthusiasts
    - Discover inspiration and other knitting projects
    - Share creations and exchange feedback
    - Find patterns and materials in one place
  ], grid(
    columns: (1fr, 1fr),
    column-gutter: 10pt,
    image("../resources/Knitting1.png", width: 100%, height: 254pt, fit: "cover"),
    image("../resources/Knitting2.png", width: 100%, height: 254pt, fit: "cover"),
  ))
]

#slide(side-title: true, margin: (x: 44pt, y: 20pt))[Focused foundation: the scope of use cases][
  #figure("../resources/UseCaseDiagram.png", 494pt)
]

#slide[Requirements][
  *Functional*

  - Visitors can explore projects without an account.
  - Publishing requires a title, description, category and photo.
  - Only authenticated users can share and comment.

  #v(12pt)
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
  #columns(widths: (1fr, 1fr), alignment: horizon, [
    #set text(size: 19pt)
    *Rational Unified Process (RUP)*

    An iterative software development framework that organizes development into phases with clearly defined objectives.

    - Inception — Understand the vision and scope
    - Elaboration — Refine requirements and establish architecture
    - Construction — Implement and test functionality
    - Transition — Deliver the product to users
  ], figure("../resources/rup_diagram.jpg", 255pt))

  #v(10pt)
  Iterative development allows us to identify problems early and adapt based on feedback.
]

#slide[Sprint-based project management][
  #v(30pt)
  #columns(widths: (1fr, 1.5fr), alignment: horizon, [
    - Prioritized tasks
    - Clear responsibilities
    - Incremental implementation
    - Regular feedback and adaptation

    #v(15pt)
    #link(youtrack-report)[
      #image("../resources/YouTrack_Icon.svg", height: 36pt, alt: "YouTrack")
    ]
  ], figure("../resources/scrum_illustration.png", 250pt))
]

#slide[Our development workflow][
  #workflow((
    ([YouTrack], "../resources/YouTrack_Icon.svg"),
    ([IDE], none),
    ([Git branch and commits], "../resources/Git-logo.svg"),
    ([GitHub pull request], "../resources/GitHub_icon.svg"),
    ([Review and merge], none),
  ))
  #v(24pt)
  #columns(widths: (1fr, 1fr), alignment: horizon, [
    Example: KH-124 — Comment API

    - Task with a unique identifier
    - Failing Cucumber tests committed first
    - Implementation committed afterwards
    - Pull request merged
  ], placeholder(185pt)[Screenshots showing the corresponding YouTrack task, IDE integration and GitHub pull request])
]

#slide(margin: (x: 24pt, y: 18pt))[Tracking cumulative effort][
  #figure("../resources/YouTrack_Cumulative_Effort.png", 430pt)
]

#slide[Tech stack][
  #data-table(
    (1fr, 1.6fr),
    ([Technology], [Purpose]),
    [React], [Interactive user interface],
    [Java / Spring Boot], [Object-oriented backend and application logic],
    [Spring Data JPA], [Object-relational persistence],
    [PostgreSQL], [Relational data storage],
    [Spring Security], [Authentication and access control],
    [Docker], [Reproducible database environment],
  )
]

#slide[MVC][
  - View: React application in the browser
  - Controller: Spring MVC REST controllers
  - Model: Java services, domain entities, repositories and storage
  - Communication: HTTP / REST API
  - Persistence: PostgreSQL and photo storage
  - Spring Boot boundary encompassing Model and Controller\]

  #v(14pt)
  #data-table(
    (1fr, 1fr, 1.25fr),
    ([View], [Controller], [Model]),
    [User interface], [Request handling], [Business logic and data],
  )
]

#slide(margin: (x: 24pt, y: 18pt))[Architecture][
  #figure("../resources/class-diagram.png", 430pt)
]

#slide[Why choose us?][
  #set list(spacing: 0.65em)
  - Deep domain expertise. We understand knitting and have tight bounds to the community.
  - State of the art project management tooling and techniques.
  - Sound architecture with a modern tech stack. Ensuring future maintainability.
  - Extensive Documentation in GitHub and weekly development blog posts.
  - Automated functional testing. (next)
  - A working prototype. (last)
]

#slide[Automated functional testing][
  #placeholder(370pt)[Cucumber screencast]
]

#slide[Live demo][
  #block(width: 100%, height: 370pt, align(center + horizon, text(size: 54pt, weight: "bold")[DEMO]))
]

#slide[Thank you][
  #v(46pt)
  #set list(spacing: 0.85em)
  - Blog: #link("https://knithappenscom.wordpress.com/")
  - GitHub: #link("https://github.com/hcirne/knit-happens")
  - YouTrack: #link(youtrack-report)
]
