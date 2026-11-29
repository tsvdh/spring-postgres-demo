package com.tsvdh.spring_postgres_demo.web.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class WebExceptionCatcher {

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(IdDoesNotExistException.class)
    public ProblemDetail handleIdDoesNotExistException(IdDoesNotExistException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
    }
}
