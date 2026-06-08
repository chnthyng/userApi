package com.bbl.userApi.exception;

public class DuplicatedUserException extends RuntimeException {
    public DuplicatedUserException(Long id, String field) {
        super(id + " user with field " + field + " is already exists");
    }
}
