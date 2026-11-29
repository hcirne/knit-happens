package com.knithappens.exception;

/** UC4, alternative flow A2: wrong format, too big, too many, or none at all. */
public class InvalidPhotoException extends RuntimeException {
    public InvalidPhotoException(String message) {
        super(message);
    }
}
