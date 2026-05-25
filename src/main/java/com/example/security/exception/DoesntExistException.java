package com.example.security.exception;

public class DoesntExistException extends RuntimeException{
    public DoesntExistException(String message){
        super(message);
    }
}
