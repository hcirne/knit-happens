#let ink = rgb("#23373b")
#let muted = rgb("#506268")
#let teal = rgb("#146459")
#let mint = rgb("#e3f0ec")
#let warm = rgb("#f8eee2")
#let pale = rgb("#edf0f0")
#let border = rgb("#bccbc8")
#let accent = rgb("#a04a18")

#let eyebrow(body, fill: teal) = text(size: 13pt, weight: "bold", fill: fill, body)
#let detail(body) = text(size: 16pt, fill: muted, body)
#let small(body) = text(size: 13pt, fill: muted, body)
#let lead(body) = text(size: 26pt, weight: "medium", body)
#let takeaway(body) = block(
  width: 100%, fill: mint, inset: (x: 15pt, y: 11pt), radius: 4pt,
  text(size: 19pt, body),
)
#let missing(body) = block(
  width: 100%, fill: warm, inset: (x: 12pt, y: 9pt), radius: 4pt,
  text(size: 14pt, fill: accent, body),
)

#let panel(label, title, body, fill: mint, height: auto) = block(
  width: 100%, height: height, fill: fill, inset: 14pt, radius: 4pt,
  [
    #eyebrow(label)
    #v(5pt, weak: true)
    #text(size: 22pt, weight: "bold", title)
    #v(6pt, weak: true)
    #detail(body)
  ],
)

#let canvas(height, body) = block(width: 100%, height: height, clip: false, body)
#let at(x, y, body) = place(top + left, dx: x, dy: y, body)

#let frame(x, y, w, h, fill: white, stroke: 1pt + border, body) = at(
  x, y,
  block(width: w, height: h, fill: fill, stroke: stroke, radius: 5pt,
    inset: 6pt, align(center + horizon, body)),
)

#let wire(x1, y1, x2, y2, stroke: 1.4pt + teal) = at(
  x1, y1, line(end: (x2 - x1, y2 - y1), stroke: stroke),
)

// Straight horizontal UML or architecture arrow, pointing to the right.
#let arrow(x1, y, x2, hollow: false, dashed: false) = {
  let stroke = (paint: teal, thickness: 1.4pt, dash: if dashed { "dashed" } else { none })
  wire(x1, y, x2 - 9pt, y, stroke: stroke)
  at(x2 - 9pt, y - 5pt, polygon(
    (0pt, 0pt), (9pt, 5pt), (0pt, 10pt),
    fill: if hollow { white } else { teal }, stroke: 1pt + teal,
  ))
}

#let node-title(body) = text(size: 18pt, weight: "bold", body)
