package com.spring.lab.testing.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalLedgerExceptionHandler {

    @ExceptionHandler(LedgerResourceNotFoundException.class)
    public ResponseEntity<LedgerErrorResponse> handleNotFound(LedgerResourceNotFoundException exc) {
        LedgerErrorResponse error = new LedgerErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                exc.getMessage(),
                System.currentTimeMillis()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<LedgerErrorResponse> handleBadRequest(IllegalArgumentException exc) {
        LedgerErrorResponse error = new LedgerErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                exc.getMessage(),
                System.currentTimeMillis()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
