#import "../layouts/metropolis.typ": title-slide
#import "../layouts/visuals.typ": *
#import "diagrams.typ": delivery-scope, system-map, domain-map, storage-map

#let repo = "https://github.com/hcirne/knit-happens"
#let source(url, body) = small(link(url, underline(body)))
#let flow(..steps) = grid(
  columns: (1fr, 26pt, 1fr, 26pt, 1fr, 26pt, 1fr),
  align: horizon,
  ..steps.pos().intersperse(align(center, text(fill: teal)[→])),
)

// Read the selected Gherkin lines directly from the repository's feature files.
#let scenario-excerpt(path, name, include-setup: false) = {
  let scenario = read(path).split("Scenario: " + name).at(1)
    .split("Scenario: ").first().trim().split("\n").map(line => line.trim())
  let setup = if include-setup { (scenario.first(),) } else { () }
  raw((setup + ("…",) + scenario.slice(-3)).join("\n"))
}

#title-slide()

== A knitting project spans several platforms

#lead[Say you want to knit your first cable scarf.]

#v(23pt)
#flow(
  panel([DISCOVER], [Inspiration], [See what others made.], height: 124pt),
  panel([PLAN], [Pattern], [Find instructions that fit.], height: 124pt, fill: pale),
  panel([SOURCE], [Yarn], [Find the right material and shop.], height: 124pt, fill: warm),
  panel([SHARE], [Finished piece], [Post a photo and swap tips.], height: 124pt),
)
#v(21pt)
#takeaway[When these steps happen on different sites, it is easy to lose track of which pattern and yarn inspired a project.]

== One place for the whole knitting project

#v(8pt)
#align(center, block(width: 350pt, fill: ink, radius: 5pt, inset: 14pt,
  text(fill: white, size: 26pt, weight: "bold")[The knitting project],
))
#align(center, canvas(54pt, {
  wire(380pt, 0pt, 380pt, 54pt)
  wire(122pt, 54pt, 122pt, 28pt)
  wire(122pt, 28pt, 638pt, 28pt)
  wire(638pt, 28pt, 638pt, 54pt)
}))
#grid(columns: (1fr, 1fr, 1fr), gutter: 15pt,
  panel([DECEMBER DELIVERY], [Community], [Explore, share and discuss projects.], height: 126pt),
  panel([LATER SCOPE], [Patterns], [Browse listings and publish patterns.], fill: pale, height: 126pt),
  panel([LATER VISION], [Materials], [Record the yarn and where to find it.], fill: warm, height: 126pt),
)
#v(8pt)
#small[Pattern listings are planned. Payment processing is outside the agreed scope.]

== The first delivery gives knitters a community

#delivery-scope()
#v(9pt)
#takeaway[Anyone can browse. An account lets a knitter share a project and join the discussion.]
#source(repo + "/blob/main/docs/W4_UseCases/diagrams/use-case-diagram.puml")[Scope and access adapted from the project use case diagram]

== What we specified for the first delivery

#small[Selected requirements from the Software Requirements Specification (SRS)]
#v(9pt)
#grid(columns: (1.35fr, 1fr), gutter: 24pt, align: top,
  [
    #eyebrow[FUNCTIONAL]
    #linebreak()
    #detail[*FR-015* Browse the newest projects as a visitor.]
    #linebreak()
    #detail[*FR-010/011* Publish with a title, description, category and photo. Flag missing fields.]
    #v(10pt)
    #eyebrow[NON-FUNCTIONAL]
    #linebreak()
    #detail[*US-001* Place errors next to the relevant field.]
    #linebreak()
    #detail[*SEC-001* Store passwords as BCrypt hashes.]
  ],
  [
    #image("../resources/register-validation.png", width: 100%,
      alt: "The running application flags the empty email field with the message Enter a valid email.")
    #small[Running application · Create account]
  ],
)
#v(9pt)
#source(repo + "/blob/main/docs/W4_UseCases/SoftwareRequirementsSpecification.md")[Software Requirements Specification]

== RUP gives each phase an objective

#detail[Rational Unified Process (RUP) is a framework for developing software in iterations.]
#v(11pt)
#let phase(name, goal) = block(width: 100%, height: 64pt, fill: ink, radius: 3pt, inset: 8pt, [
  #text(size: 16pt, fill: white, weight: "bold", name)
  #linebreak()
  #text(size: 13pt, fill: white, goal)
])
#let phase-columns = (120pt, 1fr, 1fr, 1fr, 1fr)
#grid(columns: phase-columns, gutter: 6pt, align: horizon,
  eyebrow[PHASES →],
  phase([Inception], [Agree on scope]),
  phase([Elaboration], [Reduce architecture risk]),
  phase([Construction], [Build and verify features]),
  phase([Transition], [Prepare delivery]),
)
#v(6pt)
#let discipline(name, levels) = grid(
  columns: phase-columns,
  gutter: 6pt, align: horizon,
  small(name),
  ..levels.map(level => rect(width: 100%, height: 12pt, stroke: none, fill: (pale, mint, rgb("#8ebdb2"), teal).at(level))),
)
#discipline([Requirements], (3, 3, 2, 1))
#v(4pt, weak: true)
#discipline([Design], (1, 3, 2, 1))
#v(4pt, weak: true)
#discipline([Build and test], (1, 2, 3, 2))
#v(5pt, weak: true)
#small[Selected disciplines · darker bands show typical emphasis]
#v(9pt)
#takeaway[Within a phase, we can review an increment, learn from feedback and adjust what we build next.]
#source("https://www.redbooks.ibm.com/redpapers/pdfs/redp3877.pdf#page=7")[Process model adapted from IBM Rational]

== From a prototype to the community increment

#v(4pt)
#grid(columns: (1fr, 1fr, 1fr), gutter: 16pt,
  panel([OCTOBER], [Define scope], [Documented the use cases and wrote early Gherkin scenarios.], height: 122pt),
  panel([NOVEMBER], [Rebuild backend], [Moved to Spring Boot after prototype feedback. Kept the React view.], height: 122pt, fill: warm),
  panel([DECEMBER], [Build and verify], [Added Explore, Share and Comment. Recorded a Cucumber run.], height: 122pt, fill: pale),
)
#v(9pt)
#grid(columns: (1.3fr, 1fr), gutter: 20pt, align: horizon,
  image("../resources/explore-mockup.png", width: 100%,
    alt: "The November feed mockup with category filters and the first row of project cards."),
  [
    #eyebrow[NOVEMBER DESIGN ARTIFACT]
    #v(5pt)
    #text(size: 21pt, weight: "bold")[Explore projects mockup]
    #v(4pt)
    #detail[The feed design gives knitters photos and categories to browse.]
  ],
)

== YouTrack makes the work visible

#detail[Scrum sprints give us a short planning horizon. In YouTrack, epics group related issues and show their owners and states.]
#v(11pt)
#image("../resources/youtrack-foundation.png", width: 100%,
  alt: "YouTrack Foundation epic and three selected issues with assignee and status columns.")
#v(10pt)
#takeaway[The domain model was marked Done. The fresh-clone check was still To Do.]
#small[Selected rows from the Foundation epic · Sprint board link and access to confirm]

== From comment ticket to merged code

#detail[One ticket ID follows the change from task to branch, commits and pull request.]
#v(17pt)
#grid(columns: (1fr, 29pt, 1.38fr, 29pt, 1fr), align: horizon,
  panel([YOUTRACK], [KH-124], [Comment API], height: 132pt),
  align(center, text(fill: teal)[→]),
  panel([IDE & GIT], [Branch & commits], [
    #text(size: 12.5pt, raw("KH-124-uc05-comment-api"))
    #linebreak()
    `e9b7a16` Failing scenarios
    #linebreak()
    `ebbb90c` API implementation
  ], height: 132pt, fill: pale),
  align(center, text(fill: teal)[→]),
  panel([GITHUB], [PR \#22], [Merged into `main` on 3 December.], height: 132pt),
)
#v(14pt)
#missing[IDE task-integration capture to add here.]
#source(repo + "/pull/22")[GitHub · KH-124 Comment API]
#h(12pt)
#small[Team workflow calls for peer review before merging.]

== How the browser, API and data fit together

#detail[Model–View–Controller gives each part of the application a distinct responsibility.]
#system-map()
#takeaway[React displays the feed and forms. The Spring backend applies the rules and decides what gets saved.]

== The domain behind a shared project

#domain-map()
#takeaway[The `Project` entity enforces the five-photo limit. A project can have comments from multiple knitters.]
#source(repo + "/blob/main/docs/architecture/class-diagram.md")[Selected classes and associations adapted from the project class diagram]

== The storage decision sits behind an interface

#storage-map()
#takeaway[`ProjectService` uses the same storage contract if we later switch where the photo bytes are kept.]

== Functional tests exercise the backend and database

#detail[Cucumber turns each Gherkin scenario into requests that MockMvc sends to Spring MVC.]
#system-map(testing: true)
#takeaway[Testcontainers starts real PostgreSQL. The scenarios check API responses and saved data.]

== Two requirements become executable scenarios

#let example(label, name, excerpt) = block(
  width: 100%, fill: pale, inset: (x: 15pt, y: 9pt), radius: 4pt,
  [
    #eyebrow(label) #h(9pt) #text(size: 17pt, weight: "bold", name)
    #v(6pt)
    #text(size: 16pt, excerpt)
  ],
)
#example(
  [UC 01 · CREATE ACCOUNT · FR-003], [The email is already used],
  scenario-excerpt("../../../features/uc1_create_account.feature", "The email is already used", include-setup: true),
)
#v(8pt)
#example(
  [UC 04 · SHARE PROJECT · FR-010/014], [Share a project successfully],
  scenario-excerpt("../../../features/uc4_share_project.feature", "Share a project successfully"),
)
#v(5pt)
#small[Excerpts from the project's `docs/features/` files]

== The 2 December test run

#grid(columns: (1.15fr, 1fr), gutter: 22pt, align: horizon,
  block(width: 100%, fill: ink, radius: 5pt, inset: 20pt, [
    #text(size: 52pt, weight: "bold", fill: white)[13 passed]
    #linebreak()
    #text(size: 18pt, fill: white)[Cucumber scenarios in the recorded run]
  ]),
  [
    #text(size: 21pt, weight: "bold")[4 Create account scenarios]
    #v(7pt)
    #text(size: 21pt, weight: "bold")[4 Share project scenarios]
    #v(9pt)
    #detail[The remaining five cover Explore projects and the health endpoint.]
  ],
)
#v(16pt)
#detail[The test runner separately reported six skipped Cucumber cases. The figures come from the saved run.]
#v(11pt)
#missing[Cucumber execution screencast to add here.]
#source(repo + "/blob/33bf6f6931c4ee391a2a788beac5b52b691d1b9d/backend/verify.log")[Recorded Maven verification · 2 December 2026]

== Live demonstration

#v(70pt)
#align(center, [
  #text(size: 45pt, weight: "bold")[Knit Happens]
  #v(14pt)
  #text(size: 20pt, fill: muted)[Community web application]
  #v(23pt)
  #link(repo, underline[GitHub repository])
])
