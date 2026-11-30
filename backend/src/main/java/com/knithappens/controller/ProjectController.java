package com.knithappens.controller;

import com.knithappens.dto.FeedResponse;
import com.knithappens.dto.ProjectDetailResponse;
import com.knithappens.security.KnitUserDetails;
import com.knithappens.service.ProjectService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/** Controller layer for UC-03 and UC-04: receives the request, calls the service, returns JSON. */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /** UC-03: the feed. Open for everyone. */
    @GetMapping
    public FeedResponse feed(@RequestParam(name = "category", required = false) String category,
                             @RequestParam(name = "page", defaultValue = "0") int page) {
        return projectService.feed(category, page);
    }

    /** UC-03: one project. Open for everyone. */
    @GetMapping("/{id}")
    public ProjectDetailResponse details(@PathVariable("id") Long id) {
        return projectService.details(id);
    }

    /** UC-04: share a project. Only for logged-in users (see SecurityConfig). */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProjectDetailResponse> create(
            @AuthenticationPrincipal KnitUserDetails user,
            @RequestParam(name = "title", required = false) String title,
            @RequestParam(name = "description", required = false) String description,
            @RequestParam(name = "category", required = false) String category,
            @RequestParam(name = "photos", required = false) List<MultipartFile> photos) {
        ProjectDetailResponse created = projectService.create(user.getId(), title, description, category, photos);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
