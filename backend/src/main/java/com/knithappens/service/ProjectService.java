package com.knithappens.service;

import com.knithappens.dto.FeedResponse;
import com.knithappens.dto.ProjectCardResponse;
import com.knithappens.dto.ProjectDetailResponse;
import com.knithappens.exception.InvalidPhotoException;
import com.knithappens.exception.ProjectNotFoundException;
import com.knithappens.exception.ValidationException;
import com.knithappens.model.Category;
import com.knithappens.model.Project;
import com.knithappens.model.User;
import com.knithappens.repository.ProjectRepository;
import com.knithappens.repository.UserRepository;
import com.knithappens.storage.ImageType;
import com.knithappens.storage.PhotoStorage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/** Business rules for sharing (UC-04) and exploring (UC-03) projects. */
@Service
public class ProjectService {

    public static final String NO_PHOTO = "Add at least one photo.";
    public static final String TOO_MANY_PHOTOS = "At most " + Limits.MAX_PHOTOS + " photos.";
    // One message for both problems, as in the UC4 document (A2).
    public static final String WRONG_FORMAT = "Photos must be JPG, PNG or WebP and at most 5 MB each.";
    public static final String TOO_BIG = WRONG_FORMAT;

    private final ProjectRepository projects;
    private final UserRepository users;
    private final PhotoStorage storage;

    public ProjectService(ProjectRepository projects, UserRepository users, PhotoStorage storage) {
        this.projects = projects;
        this.users = users;
        this.storage = storage;
    }

    /** UC-03: one page of the feed, newest first, optionally only one category. */
    @Transactional(readOnly = true)
    public FeedResponse feed(String categoryText, int page) {
        PageRequest pageable = PageRequest.of(Math.max(page, 0), Limits.FEED_PAGE_SIZE);
        Page<Project> result;
        if (categoryText == null || categoryText.isBlank()) {
            result = projects.findAllByOrderByCreatedAtDesc(pageable);
        } else {
            Category category = parseCategory(categoryText);
            if (category == null) {
                throw new ValidationException("Please check your input.",
                        Map.of("category", "Choose one of the listed categories."));
            }
            result = projects.findByCategoryOrderByCreatedAtDesc(category, pageable);
        }
        List<ProjectCardResponse> cards = result.getContent().stream().map(ProjectCardResponse::from).toList();
        return new FeedResponse(cards, result.getNumber(), result.hasNext());
    }

    /** UC-03: the details of one project. A missing project is alternative flow A2. */
    @Transactional(readOnly = true)
    public ProjectDetailResponse details(Long id) {
        Project project = projects.findById(id).orElseThrow(ProjectNotFoundException::new);
        return ProjectDetailResponse.from(project);
    }

    /**
     * UC-04: checks the form first (step 6), then the photos (step 7), then saves everything.
     * Nothing is saved when anything is wrong, and photo files are removed again if saving fails.
     */
    @Transactional
    public ProjectDetailResponse create(Long authorId, String title, String description,
                                        String categoryText, List<MultipartFile> files) {
        User author = users.getReferenceById(authorId);
        Category category = categoryText == null ? null : parseCategory(categoryText);
        // The Project checks its own fields and throws a ValidationException that names each wrong field.
        Project project = new Project(author, title, description, category);

        List<PhotoUpload> uploads = checkPhotos(files);

        List<String> storedNames = new ArrayList<>();
        try {
            for (PhotoUpload upload : uploads) {
                String fileName = storage.save(upload.bytes(), upload.type());
                storedNames.add(fileName);
                project.addPhoto(fileName);
            }
            Project saved = projects.saveAndFlush(project);
            return ProjectDetailResponse.from(saved);
        } catch (RuntimeException e) {
            storedNames.forEach(storage::delete); // do not leave photos behind without a project
            throw e;
        }
    }

    /** Looks at every photo before anything is stored. */
    private List<PhotoUpload> checkPhotos(List<MultipartFile> files) {
        List<MultipartFile> chosen = files == null
                ? List.of()
                : files.stream().filter(file -> !file.isEmpty()).toList();
        if (chosen.isEmpty()) {
            throw new InvalidPhotoException(NO_PHOTO);
        }
        if (chosen.size() > Limits.MAX_PHOTOS) {
            throw new InvalidPhotoException(TOO_MANY_PHOTOS);
        }
        List<PhotoUpload> uploads = new ArrayList<>();
        for (MultipartFile file : chosen) {
            if (file.getSize() > Limits.MAX_PHOTO_BYTES) {
                throw new InvalidPhotoException(TOO_BIG);
            }
            byte[] bytes;
            try {
                bytes = file.getBytes();
            } catch (IOException e) {
                throw new InvalidPhotoException("The upload failed. Please try again.");
            }
            ImageType type = ImageType.detect(bytes).orElseThrow(() -> new InvalidPhotoException(WRONG_FORMAT));
            uploads.add(new PhotoUpload(bytes, type));
        }
        return uploads;
    }

    private static Category parseCategory(String text) {
        try {
            return Category.valueOf(text.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private record PhotoUpload(byte[] bytes, ImageType type) {
    }
}
