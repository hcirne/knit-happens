package com.knithappens.dto;

/** UC-05: what the browser sends to add a comment. The Comment entity checks the text itself. */
public record CommentRequest(String body) {}
