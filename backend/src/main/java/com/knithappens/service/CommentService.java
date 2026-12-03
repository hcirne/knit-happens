package com.knithappens.service;

import com.knithappens.dto.CommentResponse;
import com.knithappens.exception.ProjectNotFoundException;
import com.knithappens.model.Comment;
import com.knithappens.model.Project;
import com.knithappens.repository.CommentRepository;
import com.knithappens.repository.ProjectRepository;
import com.knithappens.repository.UserRepository;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Business flow of UC-05 Comment on project. */
@Service
public class CommentService {

    /** UC-05 A2. */
    public static final String PROJECT_GONE = "This project no longer exists.";

    private final CommentRepository comments;
    private final ProjectRepository projects;
    private final UserRepository users;

    public CommentService(CommentRepository comments, ProjectRepository projects, UserRepository users) {
        this.comments = comments;
        this.projects = projects;
        this.users = users;
    }

    /** Main flow steps 4 to 6. The text is checked by the Comment itself (A1). */
    @Transactional
    public CommentResponse add(Long projectId, Long authorId, String body) {
        Project project = projects.findById(projectId).orElseThrow(() -> new ProjectNotFoundException(PROJECT_GONE));
        Comment comment = new Comment(project, users.getReferenceById(authorId), body);
        try {
            return CommentResponse.from(comments.saveAndFlush(comment));
        } catch (DataIntegrityViolationException e) {
            // A2: the creator deleted the project after the check above, so the database refused the comment.
            throw new ProjectNotFoundException(PROJECT_GONE);
        }
    }

    /** Comments of a project, oldest first. */
    @Transactional(readOnly = true)
    public List<CommentResponse> list(Long projectId) {
        if (!projects.existsById(projectId)) {
            throw new ProjectNotFoundException(PROJECT_GONE);
        }
        return comments.findByProjectIdOrderByCreatedAtAsc(projectId).stream()
                .map(CommentResponse::from)
                .toList();
    }
}
