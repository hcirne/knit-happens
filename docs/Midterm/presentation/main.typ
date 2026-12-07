#import "layouts/metropolis.typ": deck

// Edit the title slide details here and the remaining slides in content/content.typ.
// Compile slides with `typst compile main.typ slides.pdf`.
// Export speaker notes with `typst compile --input notes=true main.typ notes.pdf`.
#show: deck.with(
  title: [Presentation title],
  subtitle: [Presentation subtitle],
  author: [Presenter name],
  institution: [Organization or course],
)

#include "content/content.typ"
