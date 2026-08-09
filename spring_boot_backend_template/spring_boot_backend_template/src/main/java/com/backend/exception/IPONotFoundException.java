package com.backend.exception;

public class IPONotFoundException extends RuntimeException {

    public IPONotFoundException(String message) {
        super(message);
    }
}