// Calls to the project endpoints of the Spring Boot backend (UC-03, UC-04).
// They use the shared helper in client.js, which sends the login cookie and the CSRF header.
import { apiGet, apiSend } from './client'

// Must match the Category enum in the backend (model/Category.java).
export const CATEGORIES = [
  { value: 'SWEATERS', label: 'Sweaters' },
  { value: 'HATS', label: 'Hats' },
  { value: 'SOCKS', label: 'Socks' },
  { value: 'SHAWLS', label: 'Shawls' },
  { value: 'BLANKETS', label: 'Blankets' },
]

/** One page of the feed (newest first). An empty category means "all". */
export function fetchProjects(category, page = 0) {
  const params = new URLSearchParams()
  if (category) params.set('category', category)
  params.set('page', String(page))
  return apiGet(`/api/projects?${params.toString()}`)
}

export function fetchProject(id) {
  return apiGet(`/api/projects/${encodeURIComponent(id)}`)
}

/** formData holds title, description, category and one or more "photos" files. */
export function createProject(formData) {
  return apiSend('POST', '/api/projects', formData)
}
