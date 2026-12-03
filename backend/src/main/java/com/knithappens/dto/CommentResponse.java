package com.knithappens.dto;

import com.knithappens.model.Comment;

/** UC-05: one comment as the browser sees it. The author has no email and no hash. */
public record CommentResponse(Long id, String body, String createdAt, UserResponse author) {

    public static CommentResponse from(Comment c) {
        return new CommentResponse(
                c.getId(),
                c.getBody(),
                c.getCreatedAt().toString(),
                new UserResponse(c.getAuthor().getId(), c.getAuthor().getUsername()));
    }
}
