import { useEffect, useState } from 'react'
import { Link, useLocation } from 'react-router'
import { CATEGORIES, fetchProjects } from '../api/projectsApi'
import { useAuth } from '../auth/authContext.js'
import ProjectCard from '../components/ProjectCard'
import '../styles/projects.css'

/** UC-03: the feed of shared projects. Everyone can see it, no login needed. */
export default function ExplorePage() {
  const { user } = useAuth()
  const location = useLocation()
  const [category, setCategory] = useState('') // '' means all
  const [projects, setProjects] = useState([])
  const [page, setPage] = useState(0)
  const [hasNext, setHasNext] = useState(false)
  const [status, setStatus] = useState('loading') // 'loading', 'ok' or 'error'
  const [loadingMore, setLoadingMore] = useState(false)

  // Loads the first page again whenever the category changes.
  useEffect(() => {
    let cancelled = false
    fetchProjects(category, 0)
      .then((feed) => {
        if (cancelled) return
        setProjects(feed.projects)
        setPage(feed.page)
        setHasNext(feed.hasNext)
        setStatus('ok')
      })
      .catch(() => {
        if (!cancelled) setStatus('error')
      })
    return () => {
      cancelled = true
    }
  }, [category])

  function chooseCategory(value) {
    if (value === category) return
    setStatus('loading')
    setCategory(value)
  }

  async function loadMore() {
    setLoadingMore(true)
    try {
      const feed = await fetchProjects(category, page + 1)
      setProjects((current) => [...current, ...feed.projects])
      setPage(feed.page)
      setHasNext(feed.hasNext)
    } catch {
      setStatus('error')
    } finally {
      setLoadingMore(false)
    }
  }

  const message = location.state?.message
  const errorMessage = location.state?.error // for example: the project no longer exists

  return (
    <>
      <header className="explore-header">
        <h1>Explore projects</h1>
        <p className="explore-intro">See what the community has been knitting lately.</p>
      </header>

      {errorMessage && (
        <p className="notice notice-error" role="alert">
          {errorMessage}
        </p>
      )}

      {message && (
        <p className="notice" role="status">
          {message}
        </p>
      )}

      <nav className="filter-pills" aria-label="Category">
        <button
          type="button"
          className="pill"
          aria-pressed={category === ''}
          onClick={() => chooseCategory('')}
        >
          All
        </button>
        {CATEGORIES.map((item) => (
          <button
            key={item.value}
            type="button"
            className="pill"
            aria-pressed={category === item.value}
            onClick={() => chooseCategory(item.value)}
          >
            {item.label}
          </button>
        ))}
      </nav>

      {status === 'loading' && <p>Loading projects...</p>}

      {status === 'error' && (
        <p className="error-message" role="alert">
          The projects could not be loaded. Please try again later.
        </p>
      )}

      {status === 'ok' && projects.length === 0 && (
        <div className="empty-state">
          <p>
            {category === ''
              ? 'No projects yet. Be the first to share one.'
              : 'No projects in this category yet.'}
          </p>
          {user ? (
            <Link to="/projects/new" className="btn-primary">
              Share the first project
            </Link>
          ) : (
            <p>
              <Link to="/login">Log in</Link> to share one.
            </p>
          )}
        </div>
      )}

      {status === 'ok' && projects.length > 0 && (
        <>
          <div className="project-grid">
            {projects.map((project) => (
              <ProjectCard key={project.id} project={project} />
            ))}
          </div>
          {hasNext && (
            <div className="load-more">
              <button type="button" className="btn-secondary" onClick={loadMore} disabled={loadingMore}>
                {loadingMore ? 'Loading...' : 'Load more projects'}
              </button>
            </div>
          )}
        </>
      )}
    </>
  )
}
