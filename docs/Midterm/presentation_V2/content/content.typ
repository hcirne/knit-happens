#import "../layouts/slides.typ": accent, agenda, columns, display, figure, grouped-rows, highlights, panel-card, photo-slide, photo-spread, slide, transition, workflow

#let youtrack-report = "https://knithappens.youtrack.cloud/reports/"

#photo-spread("../resources/Knitting1.png")[
  #set par(leading: 0.22em)
  #display([Knit], size: 69pt) \
  #display([Happens], size: 69pt, fill: accent)

  #v(16pt)
  #text(size: 18pt)[The community platform for knitting enthusiasts.]

  #v(75pt)
  #display([Midterm presentation], size: 13pt) \
  #text(size: 16pt)[Henrique · Mariana · Fabian]
]

#slide(gap: 34pt)[Agenda][
  #agenda((
    [Business need],
    [Project management],
    [Project evolution],
    [Technical ability and quality],
    [Live demonstration],
    [Thanks and links],
  ))
]

#photo-slide([Client \ vision], "../resources/Knitting2.png")[
  #block(below: 15pt, display(size: 21pt, fill: accent)[
    One platform. \
    One wholesome knitting experience.
  ])

  Knitters use different platforms for activities that belong together. Knit Happens brings them into a single community platform.

  - Discover and share knitting projects
  - Exchange inspiration and feedback
  - Find patterns and materials
]

#slide(title-size: 30pt, gap: 8pt, bottom: 10pt)[Focused foundation: the scope of use cases][
  #figure("../resources/UseCaseDiagram.png", 429pt, alt: "Knit Happens use case diagram")
]

#slide(gap: 38pt)[Requirements][
  #columns(
    panel-card([Functional], height: 310pt, outline: rgb("#8e8175"))[
      - Visitors can explore projects without an account.
      - Publishing requires a title, description, category and photo.
      - Only authenticated users can share and comment.
    ],
    panel-card([Non-functional], height: 310pt)[
      - *Usability* — Clear, field-specific input error messages
      - *Security* — Passwords stored in hashed form
      - *Maintainability* — Separation of responsibilities through MVC
    ],
  )
]

#slide(title-size: 32pt, gap: 22pt)[Structured development with room for change][
  *Rational Unified Process (RUP)* organizes iterative development into four phases.

  #v(12pt)
  #columns(widths: (1fr, 1.34fr), alignment: horizon, [
    #set text(size: 17pt)
    - *Inception* — Define vision and scope
    - *Elaboration* — Refine requirements and establish architecture
    - *Construction* — Implement and test functionality
    - *Transition* — Deliver the product to users
  ], figure("../resources/rup_diagram.jpg", 245pt, alt: "RUP phases, disciplines and iterations"))

  #v(19pt)
  #display([Identify problems early and adapt based on feedback.], size: 19pt, fill: accent)
]

#slide(gap: 34pt)[Sprint-based project management][
  #columns(widths: (1fr, 1.35fr), alignment: horizon, [
    #set list(spacing: 1em)
    - Prioritized tasks
    - Clear responsibilities
    - Incremental implementation
    - Regular feedback and adaptation

    #v(23pt)
    #link(youtrack-report)[
      #image("../resources/YouTrack_Icon.svg", height: 36pt, alt: "YouTrack")
    ]
  ], figure("../resources/scrum_illustration.png", 280pt, alt: "Scrum sprint cycle"))
]

#slide(gap: 68pt)[Our development workflow][
  #workflow((
    ("YouTrack", "../resources/YouTrack_Icon.svg", [KH-124 — Comment API], [Task definition]),
    ("IDE & Git", "../resources/Git-logo.svg", [Branch and commits], [Test-first implementation]),
    ("GitHub", "../resources/GitHub_icon.svg", [Pull request \#22], [Merge]),
  ))
]

#slide(title-size: 32pt, gap: 9pt, x: 24pt, bottom: 10pt)[Tracking cumulative effort][
  #figure("../resources/YouTrack_Cumulative_Effort.png", 428pt, alt: "YouTrack cumulative effort chart")
]

#slide(gap: 33pt)[Tech stack][
  #grouped-rows((
    ([Frontend], [React, Vite]),
    ([Backend], [Java, Spring Boot, Spring Security]),
    ([Persistence], [Spring Data JPA, PostgreSQL]),
    ([Infrastructure], [Docker]),
    ([Testing], [JUnit, Cucumber, MockMvc, Testcontainers]),
  ))
]

#slide(gap: 48pt)[MVC][
  #grid(
    columns: (1fr, 1fr, 1.15fr),
    column-gutter: 23pt,
    panel-card([View], height: 200pt)[
      User interface

      React application in the browser
    ],
    panel-card([Controller], height: 200pt, featured: true)[
      Request handling

      Spring MVC REST controllers
    ],
    panel-card([Model], height: 200pt)[
      Business logic and data

      Java services, domain entities, repositories and storage
    ],
  )

  #v(20pt)
  #set text(size: 17pt)
  #align(center)[
    *Communication* · HTTP / REST API #h(17pt)
    *Persistence* · PostgreSQL and photo storage

    Spring Boot encompasses the Model and Controller.
  ]
]

#slide(title-size: 32pt, gap: 9pt, x: 24pt, bottom: 10pt)[Architecture][
  #figure("../resources/class-diagram.png", 428pt, alt: "Knit Happens class diagram")
]

#slide(gap: 50pt)[Why choose us?][
  #highlights((
    ([Domain expertise], [We understand knitting and have close ties to the community.]),
    ([Project management], [Modern project management tools and techniques.]),
    ([Sound architecture], [A modern tech stack supports future maintainability.]),
    ([Documentation], [Extensive GitHub documentation and weekly development blog posts.]),
    ([Automated functional testing], none),
    ([Working prototype], none),
  ))
]

#transition([Automated functional testing], [Cucumber screencast])

#transition([Live demo], [Demo])

#photo-spread("../resources/Knitting3.png", photo-left: true)[
  #set par(leading: 0.22em)
  #display([Thank], size: 68pt) \
  #display([you], size: 68pt)

  #v(23pt)
  #display([Questions?], size: 23pt, fill: accent)

  #v(12pt)
  #set text(size: 16pt)
  #set par(leading: 0.67em)
  #show link: underline
  *Blog* #h(8pt) #link("https://knithappenscom.wordpress.com/")[knithappenscom.wordpress.com] \
  *GitHub* #h(8pt) #link("https://github.com/hcirne/knit-happens")[github.com/hcirne/knit-happens] \
  *YouTrack* #h(8pt) #link(youtrack-report)[knithappens.youtrack.cloud/reports]
]
