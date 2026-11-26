package com.tsvdh.spring_postgres_demo.shared.exceptions;

public class IdDoesNotExistException extends RuntimeException {

    public IdDoesNotExistException(int id) {
        super("Id '%s' does not exist".formatted(id));
    }
}
