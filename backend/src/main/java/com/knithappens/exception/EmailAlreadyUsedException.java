package com.knithappens.exception;

/** UC1, alternative flow A3. */
public class EmailAlreadyUsedException extends RuntimeException {
    public EmailAlreadyUsedException() {
        super("This email is already registered. Try logging in.");
    }
}
