package com.knithappens.dto;

import com.knithappens.model.Project;

/** One card in the feed (UC-03): photo, title and creator. */
public record ProjectCardResponse(Long id, String title, String category, String coverUrl, UserResponse author) {

    public static ProjectCardResponse from(Project project) {
        String cover = project.getPhotos().isEmpty() ? null : PhotoUrls.of(project.getPhotos().get(0));
        return new ProjectCardResponse(
                project.getId(),
                project.getTitle(),
                project.getCategory().name(),
                cover,
                new UserResponse(project.getAuthor().getId(), project.getAuthor().getUsername()));
    }
}
