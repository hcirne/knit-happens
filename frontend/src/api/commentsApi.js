// Calls to the comment endpoints of the Spring Boot backend (UC-05).
// They use the shared helper in client.js, which sends the login cookie and the CSRF header.
import { apiGet, apiPost } from './client'

/** All comments of a project, oldest first. */
export function fetchComments(projectId) {
  return apiGet(`/api/projects/${encodeURIComponent(projectId)}/comments`)
}

/** Saves a comment. The server checks the text and answers with the saved comment. */
export function postComment(projectId, body) {
  return apiPost(`/api/projects/${encodeURIComponent(projectId)}/comments`, { body })
}
