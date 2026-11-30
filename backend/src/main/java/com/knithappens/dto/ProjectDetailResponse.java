package com.knithappens.dto;

import com.knithappens.model.Photo;
import com.knithappens.model.Project;
import java.util.List;

/** Everything the project page shows (UC-03), also the answer after sharing (UC-04). */
public record ProjectDetailResponse(
        Long id,
        String title,
        String description,
        String category,
        String categoryLabel,
        String createdAt,
        UserResponse author,
        List<String> photoUrls) {

    public static ProjectDetailResponse from(Project project) {
        List<String> urls = project.getPhotos().stream().map(PhotoUrls::of).toList();
        return new ProjectDetailResponse(
                project.getId(),
                project.getTitle(),
                project.getDescription(),
                project.getCategory().name(),
                project.getCategory().getLabel(),
                project.getCreatedAt().toString(),
                new UserResponse(project.getAuthor().getId(), project.getAuthor().getUsername()),
                urls);
    }
}
