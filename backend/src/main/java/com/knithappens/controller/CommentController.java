package com.knithappens.controller;

import com.knithappens.dto.CommentRequest;
import com.knithappens.dto.CommentResponse;
import com.knithappens.security.KnitUserDetails;
import com.knithappens.service.CommentService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Controller layer for UC-05 Comment on project. No business rules here. */
@RestController
@RequestMapping("/api/projects/{projectId}/comments")
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    /** Logged-out users get 401 from SecurityConfig before reaching this method. */
    @PostMapping
    public ResponseEntity<CommentResponse> add(
            @PathVariable("projectId") Long projectId,
            @AuthenticationPrincipal KnitUserDetails user,
            @RequestBody CommentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(projectId, user.getId(), request.body()));
    }

    /** Open for everyone (GET /api/projects/** is permitted). */
    @GetMapping
    public List<CommentResponse> list(@PathVariable("projectId") Long projectId) {
        return service.list(projectId);
    }
}
