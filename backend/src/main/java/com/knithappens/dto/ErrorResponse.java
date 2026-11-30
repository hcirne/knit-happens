package com.knithappens.dto;

/** Error format of the whole API: { "error": "..." }. */
public record ErrorResponse(String error) {
}
