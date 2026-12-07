#import "../layouts/visuals.typ": *

// Scope projection of docs/W4_UseCases/diagrams/use-case-diagram.puml.
#let delivery-scope() = {
  let use-case(id, name) = block(
    width: 100%, fill: white, stroke: 1pt + border, radius: 5pt,
    inset: (x: 10pt, y: 7pt),
    [#eyebrow(id) #h(3pt) #text(size: 16pt, weight: "medium", name)],
  )
  block(width: 100%, fill: mint, radius: 5pt, inset: 14pt, [
    #eyebrow[KNIT HAPPENS · DECEMBER DELIVERY]
    #v(13pt)
    #grid(columns: (1fr, 1fr, 1fr), gutter: 15pt, align: top,
      [
        #text(size: 18pt, weight: "bold")[Account access]
        #v(5pt)
        #use-case([UC 01], [Create account])
        #v(5pt)
        #use-case([UC 02], [Log in])
      ],
      [
        #text(size: 18pt, weight: "bold")[Open to everyone]
        #v(5pt)
        #use-case([UC 03], [Explore projects])
      ],
      [
        #text(size: 18pt, weight: "bold")[Signed-in knitters]
        #v(5pt)
        #use-case([UC 04], [Share project])
        #v(5pt)
        #use-case([UC 05], [Comment on project])
      ],
    )
  ])
}

// Common architecture for the system and functional-test slides.
#let system-map(testing: false) = canvas(if testing { 230pt } else { 216pt }, {
  let y = if testing { 71pt } else { 53pt }
  let backend-fill = if testing { mint } else { pale }
  if testing {
    frame(199pt, 34pt, 560pt, 186pt, fill: mint, stroke: 1.5pt + teal, [])
    at(213pt, 198pt, eyebrow[FUNCTIONAL TEST BOUNDARY])
    at(1pt, 0pt, eyebrow[Cucumber scenarios → MockMvc requests])
  }
  frame(213pt, y - 17pt, 367pt, 133pt, fill: backend-fill, [])
  at(359pt, y - 11pt, eyebrow[SPRING BOOT])
  frame(0pt, y + 22pt, 120pt, 80pt, fill: if testing { pale } else { mint }, [
    #eyebrow[VIEW]
    #linebreak()
    #node-title[React]
    #linebreak()
    #small[Browser]
  ])
  frame(228pt, y + 22pt, 137pt, 80pt, [
    #eyebrow[CONTROLLER]
    #linebreak()
    #node-title[Spring MVC]
    #linebreak()
    #small[HTTP endpoints]
  ])
  frame(403pt, y + 22pt, 163pt, 80pt, [
    #eyebrow[MODEL]
    #linebreak()
    #node-title[Domain logic]
    #linebreak()
    #small[Services · entities · JPA]
  ])
  frame(626pt, y - 13pt, 124pt, 57pt, [
    #node-title[PostgreSQL]
    #linebreak()
    #small[Relational data]
  ])
  frame(626pt, y + 64pt, 124pt, 57pt, [
    #node-title[Local files]
    #linebreak()
    #small[Photo bytes]
  ])

  if testing {
    wire(286pt, 18pt, 286pt, y + 13pt, stroke: 1.6pt + teal)
    at(281pt, y + 13pt, polygon((0pt, 0pt), (10pt, 0pt), (5pt, 9pt), fill: teal))
  }
  arrow(120pt, y + 61pt, 228pt, dashed: testing)
  if testing {
    at(126pt, y + 37pt, small[Browser path])
  } else {
    at(138pt, y + 37pt, small[REST API])
    at(127pt, y + 69pt, small[Spring Security])
  }
  arrow(365pt, y + 61pt, 403pt)
  wire(566pt, y + 47pt, 594pt, y + 47pt)
  wire(594pt, y + 47pt, 594pt, y + 15pt)
  arrow(594pt, y + 15pt, 626pt)
  wire(566pt, y + 74pt, 594pt, y + 74pt)
  wire(594pt, y + 74pt, 594pt, y + 92pt)
  arrow(594pt, y + 92pt, 626pt)
})

#let domain-map() = canvas(244pt, {
  frame(0pt, 0pt, 208pt, 236pt, fill: pale, [])
  at(13pt, 11pt, eyebrow[VIEW → CONTROLLER])
  frame(13pt, 41pt, 181pt, 54pt, text(size: 16pt, weight: "bold")[ShareProjectPage])
  frame(13pt, 121pt, 181pt, 54pt, text(size: 16pt, weight: "bold")[ProjectController])
  wire(103pt, 95pt, 103pt, 121pt)
  at(115pt, 99pt, small[REST])
  frame(244pt, 0pt, 515pt, 236pt, fill: mint, [])
  at(261pt, 11pt, eyebrow[MODEL · SELECTED CLASSES])

  frame(266pt, 49pt, 162pt, 46pt, [#node-title[ProjectService]])
  frame(540pt, 49pt, 119pt, 46pt, [#node-title[Project]])
  frame(552pt, 166pt, 95pt, 46pt, [#node-title[Photo]])
  frame(266pt, 166pt, 111pt, 46pt, [#node-title[User]])
  frame(416pt, 166pt, 119pt, 46pt, [#node-title[Comment]])

  wire(194pt, 148pt, 230pt, 148pt)
  wire(230pt, 148pt, 230pt, 72pt)
  arrow(230pt, 72pt, 266pt)
  arrow(428pt, 72pt, 540pt)
  at(443pt, 50pt, small[creates])

  wire(600pt, 95pt, 600pt, 166pt)
  at(611pt, 100pt, small[1])
  at(612pt, 142pt, small[1..5])
  wire(557pt, 95pt, 557pt, 132pt)
  wire(557pt, 132pt, 456pt, 132pt)
  wire(456pt, 132pt, 456pt, 166pt)
  at(534pt, 106pt, small[1])
  at(468pt, 142pt, small[0..\*])
  wire(540pt, 86pt, 527pt, 86pt)
  wire(527pt, 86pt, 527pt, 112pt)
  wire(527pt, 112pt, 319pt, 112pt)
  wire(319pt, 112pt, 319pt, 166pt)
  at(322pt, 120pt, small[authors])
  at(326pt, 146pt, small[1])
  at(488pt, 88pt, small[0..\*])
  wire(377pt, 189pt, 416pt, 189pt)
  at(380pt, 194pt, small[1])
  at(391pt, 172pt, small[0..\*])
})

#let storage-map() = canvas(221pt, {
  frame(14pt, 92pt, 188pt, 62pt, fill: pale, [#node-title[ProjectService]])
  frame(279pt, 71pt, 197pt, 105pt, fill: mint, [
    #eyebrow[INTERFACE]
    #linebreak()
    #node-title[PhotoStorage]
    #linebreak()
    #small[save · load · delete]
  ])
  arrow(202pt, 123pt, 279pt)
  at(220pt, 100pt, small[uses])

  frame(551pt, 30pt, 196pt, 65pt, fill: mint, [
    #node-title[LocalPhotoStorage]
    #linebreak()
    #small[Current · local folder]
  ])
  frame(551pt, 149pt, 196pt, 65pt, fill: white,
    stroke: (paint: border, thickness: 1.2pt, dash: "dashed"), [
    #node-title[Cloud storage]
    #linebreak()
    #small[Possible extension]
  ])
  for y in (62pt, 181pt) {
    wire(551pt, y, 513pt, y, stroke: (paint: teal, thickness: 1.4pt, dash: "dashed"))
  }
  wire(513pt, 62pt, 513pt, 181pt, stroke: (paint: teal, thickness: 1.4pt, dash: "dashed"))
  wire(513pt, 123pt, 486pt, 123pt, stroke: (paint: teal, thickness: 1.4pt, dash: "dashed"))
  at(476pt, 118pt, polygon((10pt, 0pt), (0pt, 5pt), (10pt, 10pt), fill: white, stroke: 1pt + teal))
})
