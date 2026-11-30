import { useEffect, useState } from 'react'
import { Link, useNavigate, useParams } from 'react-router'
import { ApiError } from '../api/client'
import { fetchProject } from '../api/projectsApi'
import { useAuth } from '../auth/authContext.js'
import { avatarClass, initials } from '../components/avatar'
import '../styles/projects.css'

/** UC-03: the details of one project. Everyone can see it, no login needed. */
export default function ProjectPage() {
  const { id } = useParams()
  const navigate = useNavigate()
  const { user, loading } = useAuth()
  const [project, setProject] = useState(null)
  const [status, setStatus] = useState('loading') // 'loading', 'ok' or 'error'
  const [photoIndex, setPhotoIndex] = useState(0)

  useEffect(() => {
    let cancelled = false
    fetchProject(id)
      .then((data) => {
        if (cancelled) return
        setProject(data)
        setStatus('ok')
      })
      .catch((error) => {
        if (cancelled) return
        if (error instanceof ApiError && error.status === 404) {
          // UC-03 A2: show "This project is no longer available." and go back to the (refreshed) feed.
          navigate('/', { replace: true, state: { error: error.message } })
        } else {
          setStatus('error')
        }
      })
    return () => {
      cancelled = true
    }
  }, [id, navigate])

  if (status === 'loading') return <p>Loading project...</p>

  if (status === 'error') {
    return (
      <div className="empty-state">
        <p role="alert">
          The project could not be loaded. Please try again later.
        </p>
        <Link to="/" className="btn-secondary">
          Back to Explore
        </Link>
      </div>
    )
  }

  const photos = project.photoUrls
  const date = new Date(project.createdAt).toLocaleDateString('en-GB', {
    day: 'numeric',
    month: 'short',
    year: 'numeric',
  })

  return (
    <>
      <p>
        <Link to="/">&larr; Back to Explore</Link>
      </p>

      <div className="project-page">
        <section className="gallery" aria-label="Photos">
          {photos.length > 0 && (
            <>
              <div className="gallery-main">
                <img src={photos[photoIndex]} alt={`${project.title}, photo ${photoIndex + 1}`} />
                <span className="gallery-count">
                  Photo {photoIndex + 1} of {photos.length}
                </span>
              </div>
              {photos.length > 1 && (
                <div className="gallery-thumbs">
                  {photos.map((url, index) => (
                    <button
                      key={`${index}-${url}`}
                      type="button"
                      className="gallery-thumb"
                      aria-pressed={index === photoIndex}
                      aria-label={`Show photo ${index + 1}`}
                      onClick={() => setPhotoIndex(index)}
                    >
                      <img src={url} alt="" />
                    </button>
                  ))}
                </div>
              )}
            </>
          )}
        </section>

        <section className="project-info">
          <h1>{project.title}</h1>
          <p className="project-author">
            <span className={avatarClass(project.author.id)} aria-hidden="true">
              {initials(project.author.username)}
            </span>
            <span>
              <strong>{project.author.username}</strong>
              <br />
              <small>Shared on {date}</small>
            </span>
          </p>
          {/* Plain text only: React shows it as text, never as HTML. */}
          <p className="project-description">{project.description}</p>
          <p>
            <span className="tag">{project.categoryLabel}</span>
          </p>
          {/* UC-03 A3: a visitor who wants to interact is asked to log in. Comments themselves come with UC-05. */}
          {!loading && !user && (
            <p className="login-hint">
              <Link to="/login">Log in</Link> or <Link to="/register">create an account</Link> to comment.
            </p>
          )}
        </section>
      </div>
    </>
  )
}
