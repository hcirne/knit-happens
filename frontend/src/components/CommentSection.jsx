import { useEffect, useState } from 'react'
import { Link } from 'react-router'
import { ApiError } from '../api/client'
import { fetchComments, postComment } from '../api/commentsApi'
import { useAuth } from '../auth/authContext.js'
import { avatarClass, initials } from './avatar'
import '../styles/comments.css'

/** "just now", "5 min ago", "3 h ago", or a date like "20 Nov 2026" for older comments. */
function timeAgo(isoDate) {
  const date = new Date(isoDate)
  const minutes = Math.floor((Date.now() - date.getTime()) / 60000)
  if (minutes < 1) return 'just now'
  if (minutes < 60) return `${minutes} min ago`
  if (minutes < 24 * 60) return `${Math.floor(minutes / 60)} h ago`
  return date.toLocaleDateString('en-GB', { day: 'numeric', month: 'short', year: 'numeric' })
}

/** UC-05: the comments of one project, and the form to add one (logged-in users only). */
export default function CommentSection({ projectId }) {
  const { user, loading: authLoading } = useAuth()
  const [comments, setComments] = useState([])
  const [status, setStatus] = useState('loading') // 'loading', 'ok' or 'error'
  const [text, setText] = useState('')
  const [sending, setSending] = useState(false)
  const [fieldError, setFieldError] = useState('') // A1: message under the field
  const [formError, setFormError] = useState('') // other problems while posting
  const [needsLogin, setNeedsLogin] = useState(false) // 401: the session has expired
  const [projectGone, setProjectGone] = useState('') // A2: the project was removed

  // Step 2: show the existing comments.
  useEffect(() => {
    let cancelled = false
    fetchComments(projectId)
      .then((data) => {
        if (cancelled) return
        setComments(data)
        setStatus('ok')
      })
      .catch((error) => {
        if (cancelled) return
        // A2: the project was removed before the comments were loaded.
        if (error instanceof ApiError && error.status === 404) setProjectGone(error.message)
        setStatus('error')
      })
    return () => {
      cancelled = true
    }
  }, [projectId])

  async function handleSubmit(event) {
    event.preventDefault()
    setSending(true)
    setFieldError('')
    setFormError('')
    setNeedsLogin(false)
    try {
      // Steps 4 to 6 happen on the server. It also decides what is valid.
      const saved = await postComment(projectId, text)
      // Step 7: show the comment under the project.
      if (status === 'ok') {
        setComments((current) => [...current, saved])
      } else {
        // The list had failed to load: load it again, so the new comment is visible.
        fetchComments(projectId)
          .then((data) => {
            setComments(data)
            setStatus('ok')
          })
          .catch(() => {})
      }
      setText('')
    } catch (error) {
      if (error instanceof ApiError && error.status === 400) {
        // A1: "Write a comment (max. 500 characters)."
        setFieldError(error.fields.body ?? error.message)
      } else if (error instanceof ApiError && error.status === 404) {
        // A2: "This project no longer exists." The use case ends, so the form goes away.
        setProjectGone(error.message)
      } else if (error instanceof ApiError && error.status === 401) {
        setFormError(error.message)
        setNeedsLogin(true)
      } else {
        setFormError('The comment could not be posted. Please try again.')
      }
    } finally {
      setSending(false)
    }
  }

  const describedBy = ['comment-body-hint', fieldError ? 'comment-body-error' : null].filter(Boolean).join(' ')

  return (
    <section className="comments" aria-labelledby="comments-heading">
      <h2 id="comments-heading">Comments</h2>
      {status === 'ok' && (
        <p className="comments-count">
          {comments.length} {comments.length === 1 ? 'comment' : 'comments'}
        </p>
      )}

      {projectGone ? (
        <p className="notice notice-error" role="alert">
          {projectGone}
        </p>
      ) : (
        !authLoading &&
        (user ? (
          <form className="comment-form" onSubmit={handleSubmit} noValidate>
            <label htmlFor="comment-body">Add a comment</label>
            <textarea
              id="comment-body"
              name="body"
              rows={4}
              placeholder="Say something nice or ask a question..."
              value={text}
              onChange={(event) => setText(event.target.value)}
              readOnly={sending} // nothing typed during the send can be lost when the field is cleared
              aria-invalid={fieldError ? 'true' : undefined}
              aria-describedby={describedBy}
            />
            {fieldError && (
              <p id="comment-body-error" className="form-error" role="alert">
                {fieldError}
              </p>
            )}
            <div className="comment-form-footer">
              <span id="comment-body-hint" className="comment-hint">
                Max. 500 characters
              </span>
              <button type="submit" className="btn-primary" disabled={sending}>
                Post
              </button>
            </div>
            {formError && (
              <p className="notice notice-error" role="alert">
                {formError} {needsLogin && <Link to="/login">Log in</Link>}
              </p>
            )}
          </form>
        ) : (
          // Logged out: everyone can read the comments, but only users can write one.
          <p className="login-hint">
            <Link to="/login">Log in</Link> or <Link to="/register">create an account</Link> to comment.
          </p>
        ))
      )}

      {status === 'loading' && <p>Loading comments...</p>}
      {status === 'error' && !projectGone && <p role="alert">The comments could not be loaded.</p>}
      {status === 'ok' && comments.length === 0 && <p className="comments-empty">No comments yet.</p>}
      {status === 'ok' && comments.length > 0 && (
        <ol className="comment-list">
          {comments.map((comment) => (
            <li key={comment.id} className="comment">
              <span className={avatarClass(comment.author.id)} aria-hidden="true">
                {initials(comment.author.username)}
              </span>
              <div>
                <p className="comment-meta">
                  <strong>{comment.author.username}</strong> ·{' '}
                  <time dateTime={comment.createdAt} title={new Date(comment.createdAt).toLocaleString('en-GB')}>
                    {timeAgo(comment.createdAt)}
                  </time>
                </p>
                {/* Plain text only: React shows it as text, never as HTML. */}
                <p className="comment-body">{comment.body}</p>
              </div>
            </li>
          ))}
        </ol>
      )}
    </section>
  )
}
