#let deck(body) = {
  set document(title: "KNIT HAPPENS")
  set page(width: 960pt, height: 540pt, margin: (x: 44pt, y: 34pt))
  set text(font: "DejaVu Sans", size: 22pt, fill: rgb("#202428"))
  set par(leading: 0.48em, spacing: 0.75em, justify: false)
  set list(spacing: 0.48em)
  body
}

#let slide(title, body) = {
  pagebreak(weak: true)
  block(below: 24pt, heading(level: 1, text(size: 30pt, weight: "bold", title)))
  body
}

#let cover(title, body) = align(center + horizon)[
  #heading(level: 1, text(size: 58pt, weight: "bold", title))
  #v(20pt)
  #body
]

#let columns(left, right, widths: (1fr, 1fr)) = grid(
  columns: widths,
  column-gutter: 28pt,
  align: top,
  left,
  right,
)

#let placeholder(height, description) = block(
  width: 100%,
  height: height,
  breakable: false,
  inset: 18pt,
  stroke: 1pt + rgb("#a6abaf"),
  fill: rgb("#f4f5f6"),
  align(center + horizon, text(size: 18pt, fill: rgb("#42484d"), description)),
)

#let data-table(widths, headers, ..cells) = {
  set text(size: 20pt)
  table(
    columns: widths,
    inset: (x: 12pt, y: 9pt),
    stroke: 0.75pt + rgb("#a6abaf"),
    fill: (_, row) => if row == 0 { rgb("#eef0f1") },
    table.header(..headers.map(strong)),
    ..cells.pos(),
  )
}
