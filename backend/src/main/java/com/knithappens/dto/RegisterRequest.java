package com.knithappens.dto;

import com.knithappens.service.Limits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** What the registration form sends (UC1). One message per rule, so the UI can mark the field. */
public record RegisterRequest(
        @NotBlank(message = "Enter a valid email.")
        @Pattern(regexp = Limits.EMAIL_PATTERN, message = "Enter a valid email.")
        @Size(max = Limits.EMAIL_MAX, message = "Enter a valid email.")
        String email,

        @NotBlank(message = "Enter a username.")
        @Pattern(regexp = Limits.USERNAME_PATTERN,
                message = "Use 3 to 30 characters: letters, digits, . _ or -")
        String username,

        @NotNull(message = "Use at least 8 characters.")
        @Size(min = Limits.PASSWORD_MIN, message = "Use at least 8 characters.")
        @Size(max = Limits.PASSWORD_MAX, message = "Use at most 72 characters.")
        String password) {
}
