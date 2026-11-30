import { useEffect, useRef, useState } from 'react'
import { Link, useNavigate } from 'react-router'
import { ApiError } from '../api/client'
import { CATEGORIES, createProject } from '../api/projectsApi'
import { useAuth } from '../auth/authContext.js'
import FormField from '../components/FormField'
import '../styles/projects.css'

/** UC-04: share a project. The server decides what is valid. This page only shows its answer. */
export default function ShareProjectPage() {
  const { user, loading } = useAuth()
  const navigate = useNavigate()
  const [values, setValues] = useState({ title: '', description: '', category: CATEGORIES[0].value })
  const [photos, setPhotos] = useState([]) // [{ file, url }] with a preview url for each photo
  const [fieldErrors, setFieldErrors] = useState({})
  const [photoError, setPhotoError] = useState('')
  const [formError, setFormError] = useState('')
  const [submitting, setSubmitting] = useState(false)

  // Give the preview addresses back to the browser when the page is closed.
  const photosRef = useRef(photos)
  useEffect(() => {
    photosRef.current = photos
  }, [photos])
  useEffect(() => {
    return () => photosRef.current.forEach((item) => URL.revokeObjectURL(item.url))
  }, [])

  if (loading) return <p>Loading...</p>

  // UC-04 precondition: the user is logged in.
  if (!user) {
    return (
      <div className="empty-state">
        <h1>Share a project</h1>
        <p>Please log in or create an account to share a project.</p>
        <p>
          <Link to="/login" className="btn-primary">
            Log in
          </Link>{' '}
          <Link to="/register" className="btn-secondary">
            Create account
          </Link>
        </p>
      </div>
    )
  }

  function handleChange(event) {
    setValues((current) => ({ ...current, [event.target.name]: event.target.value }))
  }

  function addPhotos(fileList) {
    const added = Array.from(fileList).map((file) => ({ file, url: URL.createObjectURL(file) }))
    setPhotos((current) => [...current, ...added])
    setPhotoError('')
  }

  function removePhoto(url) {
    URL.revokeObjectURL(url)
    setPhotos((current) => current.filter((item) => item.url !== url))
  }

  async function handleSubmit(event) {
    event.preventDefault()
    setSubmitting(true)
    setFieldErrors({})
    setPhotoError('')
    setFormError('')

    const data = new FormData()
    data.append('title', values.title)
    data.append('description', values.description)
    data.append('category', values.category)
    photos.forEach((item) => data.append('photos', item.file))

    try {
      await createProject(data)
      navigate('/', { state: { message: 'Your project was published.' } })
    } catch (error) {
      if (error instanceof ApiError) {
        setFieldErrors(error.fields)
        if (Object.keys(error.fields).length === 0) {
          // A problem without a field: the photos (wrong format, too big, none) or being logged out.
          if (error.status === 400) setPhotoError(error.message)
          else setFormError(error.message)
        }
      } else {
        setFormError('The server cannot be reached. Please try again.')
      }
    } finally {
      setSubmitting(false)
    }
  }

  return (
    <>
      <header className="explore-header">
        <h1>Share a project</h1>
        <p className="explore-intro">Show the community what you have been knitting.</p>
      </header>

      <form className="share-form card" onSubmit={handleSubmit} noValidate>
        <div className="form-field">
          <span className="field-label" id="photos-label">
            Photos *
          </span>
          <label
            className="dropzone"
            onDragOver={(event) => event.preventDefault()}
            onDrop={(event) => {
              event.preventDefault()
              addPhotos(event.dataTransfer.files)
            }}
          >
            <input
              type="file"
              name="photos"
              multiple
              accept="image/jpeg,image/png,image/webp"
              aria-labelledby="photos-label"
              onChange={(event) => {
                addPhotos(event.target.files)
                event.target.value = '' // allows choosing the same file again
              }}
            />
            <strong>Drag photos here or choose them</strong>
            {/* The limits are checked by the server (Limits.java). This text only tells the user. */}
            <span>JPG, PNG or WebP, up to 5 MB each, at most 5 photos</span>
          </label>
          {photoError && (
            <p className="form-error" role="alert">
              {photoError}
            </p>
          )}
          {photos.length > 0 && (
            <ul className="photo-previews">
              {photos.map((item) => (
                <li key={item.url}>
                  <img src={item.url} alt={item.file.name} />
                  <button
                    type="button"
                    className="photo-remove"
                    aria-label={`Remove ${item.file.name}`}
                    onClick={() => removePhoto(item.url)}
                  >
                    &times;
                  </button>
                </li>
              ))}
            </ul>
          )}
          <p className="form-hint">Only upload photos you took yourself.</p>
        </div>

        <FormField
          id="title"
          label="Title *"
          value={values.title}
          onChange={handleChange}
          error={fieldErrors.title}
          required
        />

        <div className="form-field">
          <label htmlFor="description">Description *</label>
          <textarea
            id="description"
            name="description"
            rows={6}
            placeholder="Tell people about your project, what you changed, tips..."
            value={values.description}
            onChange={handleChange}
            aria-invalid={fieldErrors.description ? 'true' : undefined}
            aria-describedby={fieldErrors.description ? 'description-error' : undefined}
          />
          {fieldErrors.description && (
            <p id="description-error" className="form-error" role="alert">
              {fieldErrors.description}
            </p>
          )}
        </div>

        <div className="form-field">
          <label htmlFor="category">Category</label>
          <select id="category" name="category" value={values.category} onChange={handleChange}>
            {CATEGORIES.map((item) => (
              <option key={item.value} value={item.value}>
                {item.label}
              </option>
            ))}
          </select>
          {fieldErrors.category && (
            <p className="form-error" role="alert">
              {fieldErrors.category}
            </p>
          )}
        </div>

        {formError && (
          <p className="form-error" role="alert">
            {formError}
          </p>
        )}

        <div className="form-actions">
          <button type="button" className="btn-secondary" onClick={() => navigate('/')}>
            Cancel
          </button>
          <button type="submit" className="btn-primary" disabled={submitting}>
            {submitting ? 'Publishing...' : 'Publish'}
          </button>
        </div>
      </form>
    </>
  )
}
