package com.senaye.docuask.exceptions;

import java.util.LinkedHashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // 404: the document doesn't exist
    @ExceptionHandler(DocumentNotFoundExceptionHandler.class)
    public ResponseEntity<Map<String, String>> handleNotFound(DocumentNotFoundExceptionHandler e) {
        return ResponseEntity.status(404).body(Map.of("message", e.getMessage()));
    }

    // 400: a rule like @NotBlank failed
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleInvalid(MethodArgumentNotValidException e) {
        Map<String, String> errors = new LinkedHashMap<>();
        for (FieldError error : e.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        return ResponseEntity.status(400)
                .body(Map.of("message", "Validation failed", "errors", errors));
    }

    // 400: broken or missing JSON, or an id that isn't a number
    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<Map<String, String>> handleUnreadable(Exception e) {
        return ResponseEntity.status(400).body(Map.of("message", "Check the JSON body and the URL"));
    }

    // Everything else: keep Spring's own codes (like 405), otherwise 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleOther(Exception e) {
        if (e instanceof ErrorResponse known) {
            return ResponseEntity.status(known.getStatusCode())
                    .body(Map.of("message", "This request is not supported"));
        }
        log.error("Unexpected error", e);
        return ResponseEntity.status(500).body(Map.of("message", "Something went wrong"));
    }
}