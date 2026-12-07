#import "layouts/metropolis.typ": deck

// From this directory: sh resources/prepare-assets.sh
// Then run: typst compile --root ../.. main.typ slides.pdf
#show: deck.with(
  title: text(size: 43pt, weight: "bold")[Knit Happens],
  subtitle: [A community platform for knitters],
  author: [Henrique · Mariana · Fabian],
  institution: [Software Engineering Midterm · 10 December 2026],
)

#include "content/content.typ"
