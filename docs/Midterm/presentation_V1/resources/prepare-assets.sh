#!/bin/sh
set -eu
capture=${1:-}
if [ -n "$capture" ]; then
  # Resolve the optional capture from the caller's directory.
  capture="$(cd "$(dirname "$capture")" && pwd)/$(basename "$capture")"
fi
cd "$(dirname "$0")"

# Assemble the issue headers, Foundation epic and selected child rows.
magick ../../Raw_resources/YouTrack_Tickets.png \
  \( +clone -crop 1620x38+0+0 +repage \) \
  \( -clone 0 -crop 1620x56+0+490 +repage \) \
  \( -clone 0 -crop 1620x170+0+659 +repage \) \
  -delete 0 -append youtrack-foundation.png

# Use the feed mockup's heading and first project row as design evidence.
magick '../../../mockups/UC-03 Explore projects.png' \
  -crop 2470x1000+215+252 +repage -resize 1050x explore-mockup.png

# Optional refresh from a 1280px-wide Firefox capture of /register after
# submitting the empty form, at default zoom. The checked-in crop is usable as-is.
if [ -n "$capture" ]; then
  magick "$capture" -crop 452x244+409+148 +repage register-validation.png
fi
