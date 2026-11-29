package com.knithappens.dto;

import java.util.Map;

/** Error format for input problems: { "error": "...", "fields": { "email": "..." } }. */
public record ValidationErrorResponse(String error, Map<String, String> fields) {
}
