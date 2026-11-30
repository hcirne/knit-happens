package com.knithappens.exception;

/** UC3 A2 and UC5 A2. The message depends on the use case, so the caller can choose it. */
public class ProjectNotFoundException extends RuntimeException {
    public ProjectNotFoundException() {
        this("This project is no longer available.");
    }

    public ProjectNotFoundException(String message) {
        super(message);
    }
}
