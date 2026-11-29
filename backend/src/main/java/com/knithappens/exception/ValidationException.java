package com.knithappens.exception;

import java.util.Map;

/** Input broke a business rule. Carries one message per field, so the UI can mark the fields. */
public class ValidationException extends RuntimeException {

    private final Map<String, String> fields;

    public ValidationException(String message, Map<String, String> fields) {
        super(message);
        this.fields = Map.copyOf(fields);
    }

    public Map<String, String> getFields() {
        return fields;
    }
}
