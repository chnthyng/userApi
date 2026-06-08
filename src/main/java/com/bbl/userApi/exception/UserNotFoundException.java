package com.bbl.userApi.exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(Long id){
        super (id + " user not found");
    }
}
