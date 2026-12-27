package com.senaye.docuask.exceptions;

public class DocumentNotFoundExceptionHandler extends RuntimeException {
    public DocumentNotFoundExceptionHandler(final String message) {
        super(message);
    }
}
