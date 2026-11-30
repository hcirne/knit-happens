package com.knithappens.exception;

public class UsernameAlreadyUsedException extends RuntimeException {
    public UsernameAlreadyUsedException() {
        super("This username is already taken.");
    }
}
