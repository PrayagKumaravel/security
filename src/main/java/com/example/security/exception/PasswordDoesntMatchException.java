package com.example.security.exception;

public class PasswordDoesntMatchException extends  RuntimeException{
    public PasswordDoesntMatchException(String message){
        super(message);
    }
}
