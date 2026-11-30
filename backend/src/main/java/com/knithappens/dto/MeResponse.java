package com.knithappens.dto;

/** "user" is null when nobody is logged in. */
public record MeResponse(UserResponse user) {
}
