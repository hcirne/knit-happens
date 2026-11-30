/** The first two letters of a username, for the round avatar. */
export function initials(name) {
  return (name || '?').slice(0, 2).toUpperCase()
}

/** Avatar colours rotate through the three theme colours, based on the user id. */
export function avatarClass(id) {
  return `avatar avatar-${Number(id) % 3}`
}
