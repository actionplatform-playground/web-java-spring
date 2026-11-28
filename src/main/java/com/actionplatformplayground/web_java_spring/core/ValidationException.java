package com.actionplatformplayground.web_java_spring.core;

import org.springframework.http.HttpStatus;

public class ValidationException extends DomainException {
    public ValidationException(String message, String field) {
        super(HttpStatus.UNPROCESSABLE_ENTITY, "invalid", message, field);
    }
}
