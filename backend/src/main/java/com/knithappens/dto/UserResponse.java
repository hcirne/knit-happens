package com.knithappens.dto;

import com.knithappens.security.KnitUserDetails;

/** The only user data the browser ever gets: no email, no hash. */
public record UserResponse(Long id, String username) {

    public static UserResponse from(KnitUserDetails user) {
        return new UserResponse(user.getId(), user.getDisplayName());
    }
}
