package com.knithappens.dto;

import jakarta.validation.constraints.NotBlank;

/** UC2, alternative flow A1: an empty field is reported per field. */
public record LoginRequest(
        @NotBlank(message = "Enter your email.") String email,
        @NotBlank(message = "Enter your password.") String password) {
}
