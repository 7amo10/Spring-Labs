package com.spring.lab.testing.exception;

public class LedgerResourceNotFoundException extends RuntimeException {

    public LedgerResourceNotFoundException(String message) {
        super(message);
    }
}
