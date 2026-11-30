import { Link } from 'react-router'
import { avatarClass, initials } from './avatar'

/** One card in the feed: photo, title and creator (UC-03). */
export default function ProjectCard({ project }) {
  return (
    <article className="project-card">
      <Link to={`/projects/${project.id}`} className="project-card-link">
        {project.coverUrl ? (
          <img className="project-card-image" src={project.coverUrl} alt={project.title} loading="lazy" />
        ) : (
          <div className="project-card-image project-card-image-empty" aria-hidden="true" />
        )}
        <div className="project-card-body">
          <h2 className="project-card-title">{project.title}</h2>
          <p className="project-card-author">
            <span className={avatarClass(project.author.id)} aria-hidden="true">
              {initials(project.author.username)}
            </span>
            {project.author.username}
          </p>
        </div>
      </Link>
    </article>
  )
}
