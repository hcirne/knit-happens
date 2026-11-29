package com.knithappens.model;

import com.knithappens.exception.ValidationException;
import com.knithappens.service.Limits;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.Map;

@Entity
@Table(name = "comments")
public class Comment {

    public static final String INVALID_MESSAGE = "Write a comment (max. " + Limits.COMMENT_MAX + " characters).";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = Limits.COMMENT_MAX)
    private String body;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    protected Comment() {
        // for JPA
    }

    /** A comment checks itself: not empty, at most 500 characters (after trimming). Plain text only. */
    public Comment(Project project, User author, String body) {
        String clean = body == null ? "" : body.trim();
        if (clean.isEmpty() || clean.length() > Limits.COMMENT_MAX) {
            throw new ValidationException(INVALID_MESSAGE, Map.of("body", INVALID_MESSAGE));
        }
        this.project = project;
        this.author = author;
        this.body = clean;
    }

    public Long getId() {
        return id;
    }

    public String getBody() {
        return body;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Project getProject() {
        return project;
    }

    public User getAuthor() {
        return author;
    }
}
