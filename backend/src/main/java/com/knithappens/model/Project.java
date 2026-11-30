package com.knithappens.model;

import com.knithappens.exception.InvalidPhotoException;
import com.knithappens.exception.ValidationException;
import com.knithappens.service.Limits;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = Limits.TITLE_MAX)
    private String title;

    @Column(nullable = false, length = Limits.DESCRIPTION_MAX)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Category category;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC")
    private List<Photo> photos = new ArrayList<>();

    protected Project() {
        // for JPA
    }

    /** Creates a valid project or throws a ValidationException that names every wrong field. */
    public Project(User author, String title, String description, Category category) {
        Map<String, String> problems = new LinkedHashMap<>();
        String cleanTitle = title == null ? "" : title.trim();
        String cleanDescription = description == null ? "" : description.trim();
        if (cleanTitle.isEmpty()) {
            problems.put("title", "Enter a title.");
        } else if (cleanTitle.length() > Limits.TITLE_MAX) {
            problems.put("title", "Use at most " + Limits.TITLE_MAX + " characters.");
        }
        if (cleanDescription.isEmpty()) {
            problems.put("description", "Enter a description.");
        } else if (cleanDescription.length() > Limits.DESCRIPTION_MAX) {
            problems.put("description", "Use at most " + Limits.DESCRIPTION_MAX + " characters.");
        }
        if (category == null) {
            problems.put("category", "Choose a category.");
        }
        if (author == null) {
            problems.put("author", "A project needs an author.");
        }
        if (!problems.isEmpty()) {
            throw new ValidationException("Please complete the form.", problems);
        }
        this.author = author;
        this.title = cleanTitle;
        this.description = cleanDescription;
        this.category = category;
    }

    /** The rule "at most 5 photos" lives here, so no caller can break it. */
    public Photo addPhoto(String fileName) {
        if (photos.size() >= Limits.MAX_PHOTOS) {
            throw new InvalidPhotoException("At most " + Limits.MAX_PHOTOS + " photos.");
        }
        Photo photo = new Photo(this, fileName, photos.size());
        photos.add(photo);
        return photo;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public User getAuthor() {
        return author;
    }

    public List<Photo> getPhotos() {
        return Collections.unmodifiableList(photos);
    }
}
