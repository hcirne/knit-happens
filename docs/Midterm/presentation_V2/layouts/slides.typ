#let paper = rgb("#faf5ec")
#let panel = rgb("#fffdf8")
#let ink = rgb("#2e2a27")
#let accent = rgb("#b5442d")
#let rule = rgb("#d6c9bc")

#let deck(body) = {
  set document(title: "KNIT HAPPENS", author: ("Henrique", "Mariana", "Fabian"))
  set page(width: 960pt, height: 540pt, fill: paper)
  set text(font: "Open Sans", size: 21pt, fill: ink, lang: "en")
  set par(leading: 0.48em, spacing: 0.75em, justify: false)
  set list(spacing: 0.7em)
  body
}

#let display(body, size: 38pt, fill: ink) = text(
  size: size, weight: 800, fill: fill, tracking: -0.035em, upper(body),
)

#let running-head = [
  #grid(
    columns: (1fr, auto),
    text(size: 10pt, weight: "bold", tracking: 0.14em)[KNIT HAPPENS],
    text(size: 10pt, tracking: 0.12em)[MIDTERM · DEC 2026],
  )
  #v(7pt)
  #line(length: 100%, stroke: 2pt + accent)
]

#let slide-heading(title, size: 38pt, gap: 22pt) = block(
  below: gap,
  heading(level: 1, outlined: false, display(title, size: size)),
)

#let slide(title, body, title-size: 38pt, gap: 22pt, x: 38pt, bottom: 28pt) = page(
  margin: (x: x, top: 56pt, bottom: bottom),
  header: running-head,
  header-ascent: 28%,
  [
    #slide-heading(title, size: title-size, gap: gap)
    #body
  ],
)

#let columns(left, right, widths: (1fr, 1fr), gutter: 32pt, alignment: top) = grid(
  columns: widths,
  column-gutter: gutter,
  align: alignment,
  left,
  right,
)

#let photo(asset, height) = image(asset, width: 100%, height: height, fit: "cover", alt: "Black-and-white knitting photograph")
#let figure(asset, height, alt: none) = align(center, image(
  asset, width: 100%, height: height, fit: "contain", alt: alt,
))

#let photo-slide(title, asset, body) = page(
  margin: (x: 38pt, top: 56pt, bottom: 28pt),
  header: running-head,
  header-ascent: 28%,
  columns(widths: (1.25fr, 1fr), [
    #slide-heading(title, gap: 24pt)
    #body
  ], photo(asset, 410pt)),
)

#let photo-spread(asset, body, photo-left: false) = {
  let copy = block(
    width: 100%, height: 540pt, inset: (x: 40pt),
    align(left + horizon, body),
  )
  let picture = photo(asset, 540pt)
  page(
    margin: 0pt,
    if photo-left {
      grid(columns: (330pt, 1fr), picture, copy)
    } else {
      grid(columns: (550pt, 1fr), copy, picture)
    },
  )
}

#let agenda(items) = grid(
  columns: (60pt, 1fr),
  row-gutter: 25pt,
  align: left + horizon,
  ..items.enumerate().map(((i, item)) => (
    text(size: 16pt, weight: "bold", fill: accent)[#numbering("01", i + 1)],
    display(item, size: 27pt),
  )).flatten(),
)

#let panel-card(title, body, height: auto, featured: false, outline: accent) = {
  let foreground = if featured { paper } else { ink }
  block(
    width: 100%, height: height, inset: 20pt, breakable: false,
    fill: if featured { ink } else { panel },
    stroke: 1pt + outline,
    [
      #set text(size: 19pt, fill: foreground)
      #block(below: 15pt, display(title, size: 22pt, fill: foreground))
      #body
    ],
  )
}

#let grouped-rows(rows) = grid(
  columns: (205pt, 1fr),
  inset: (x: 0pt, y: 17pt),
  align: left + horizon,
  stroke: (top: 1pt + rule),
  grid.hline(y: 0, stroke: 1.5pt + accent),
  ..rows.map(((label, value)) => (
    display(label, size: 19pt, fill: accent),
    text(size: 23pt, value),
  )).flatten(),
)

#let workflow(stages) = {
  let cards = stages.map(((tool, logo, title, action)) => block(
    width: 100%, height: 232pt, inset: (x: 12pt, y: 24pt),
    fill: panel, stroke: 1pt + accent,
    align(center)[
      #box(height: 52pt, align(horizon, image(logo, height: 40pt, alt: tool)))
      #v(9pt)
      #display(tool, size: 17pt, fill: accent)
      #v(16pt)
      #text(size: 19pt, weight: "bold", title)
      #v(5pt)
      #text(size: 17pt, action)
    ],
  ))
  let arrow = text(size: 28pt, fill: accent)[→]
  grid(
    columns: (1fr, 37pt, 1fr, 37pt, 1fr),
    align: center + horizon,
    cards.at(0), arrow, cards.at(1), arrow, cards.at(2),
  )
}

#let highlights(items) = grid(
  columns: (1fr, 1fr, 1fr),
  column-gutter: 28pt,
  row-gutter: 32pt,
  ..items.map(((title, body)) => block(width: 100%)[
    #line(length: 100%, stroke: 1pt + accent)
    #v(7pt)
    #block(below: 7pt, display(title, size: 21pt))
    #if body != none { text(size: 18pt, body) }
  ]),
)

#let transition(title, label) = slide(title, block(
  width: 100%, height: 325pt, fill: panel, stroke: 1pt + accent,
  align(center + horizon, display(label, size: 30pt, fill: accent)),
))
