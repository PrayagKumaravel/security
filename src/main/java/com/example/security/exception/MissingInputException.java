package com.example.security.exception;

public class MissingInputException extends RuntimeException{
    public MissingInputException(String message){
        super(message);
    }
}
