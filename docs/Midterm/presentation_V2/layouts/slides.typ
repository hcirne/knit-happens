#let ink = rgb("#3f2c29")
#let pink = rgb("#efc3ce")
#let blush = rgb("#fcf3f5")
#let border = rgb("#efe2e0")

#let deck(body) = {
  set document(title: "KNIT HAPPENS")
  set page(width: 960pt, height: 540pt, margin: (x: 44pt, y: 34pt))
  set text(font: "DejaVu Sans", size: 22pt, fill: ink)
  set par(leading: 0.46em, spacing: 0.7em, justify: false)
  set list(spacing: 0.48em)
  show link: underline
  body
}

#let slide-heading(title) = block(below: 20pt)[
  #heading(level: 1, outlined: false, text(size: 30pt, weight: "bold", title))
  #v(7pt)
  #rect(width: 52pt, height: 4pt, radius: 2pt, fill: pink, stroke: none)
]

#let columns(left, right, widths: (1fr, 1fr), alignment: top) = grid(
  columns: widths,
  column-gutter: 28pt,
  align: alignment,
  left,
  right,
)

#let slide(title, body, margin: none, side-title: false) = {
  pagebreak(weak: true)
  let content = if side-title {
    columns(slide-heading(title), body, widths: (1fr, 1.65fr), alignment: horizon)
  } else {
    slide-heading(title)
    body
  }
  if margin != none {
    set page(margin: margin)
    content
  } else {
    content
  }
}

#let cover(title, body) = {
  set page(fill: blush)
  align(center + horizon)[
    #heading(level: 1, text(size: 62pt, weight: "bold", title))
    #rect(width: 76pt, height: 5pt, radius: 2pt, fill: pink, stroke: none)
    #v(16pt)
    #body
  ]
}

#let figure(asset, height) = align(center, box(width: 100%, height: height, image(
  asset,
  width: 100%,
  height: 100%,
  fit: "contain",
)))

#let placeholder(height, description) = block(
  width: 100%,
  height: height,
  breakable: false,
  inset: 18pt,
  radius: 10pt,
  stroke: (paint: border, thickness: 1pt, dash: "dashed"),
  fill: blush,
  align(center + horizon, text(size: 18pt, description)),
)

#let data-table(widths, headers, ..cells) = {
  set text(size: 20pt)
  table(
    columns: widths,
    inset: (x: 14pt, y: 11pt),
    stroke: (top: none, bottom: 0.75pt + border, left: none, right: none),
    fill: (_, row) => if row == 0 { blush },
    table.header(..headers.map(strong)),
    ..cells.pos(),
  )
}

#let workflow(stages) = {
  let logos = stages.map(((_, logo)) => if logo != none { image(logo, height: 32pt) })
  let labels = stages.map(((label, _)) => text(size: 16pt, weight: "semibold", label))
  for index in range(stages.len() - 1) {
    logos.insert(2 * index + 1, none)
    labels.insert(2 * index + 1, text(size: 24pt)[→])
  }
  block(
    width: 100%,
    inset: 14pt,
    radius: 10pt,
    fill: blush,
    grid(
      columns: (1fr, auto, 0.75fr, auto, 1.3fr, auto, 1.4fr, auto, 1.2fr),
      column-gutter: 7pt,
      row-gutter: 8pt,
      align: center + horizon,
      ..logos,
      ..labels,
    ),
  )
}
