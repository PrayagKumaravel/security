package com.example.security.exception;

import com.example.security.dto.ResponseWrapperDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(exception = MissingInputException.class)
    public ResponseEntity<ResponseWrapperDto> MissingInputException(MissingInputException exception){
        return new ResponseEntity<>(ResponseWrapperDto.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .message(exception.getMessage())
                .build(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(exception = AlreadyExistException.class)
    public ResponseEntity<ResponseWrapperDto> AlreadyExistException(AlreadyExistException exception){
        return new ResponseEntity<>(ResponseWrapperDto.builder()
                .status(HttpStatus.CONFLICT.value())
                .message(exception.getMessage())
                .build(),HttpStatus.CONFLICT);
    }

    @ExceptionHandler(exception = DoesntExistException.class)
    public ResponseEntity<ResponseWrapperDto> DoesntExistException(DoesntExistException exception){
        return new ResponseEntity<>(ResponseWrapperDto.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .message(exception.getMessage())
                .build(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(exception = PasswordDoesntMatchException.class)
    public ResponseEntity<ResponseWrapperDto> PasswordDoesntMatchException(PasswordDoesntMatchException exception){
        return new ResponseEntity<>(ResponseWrapperDto.builder()
                .status(HttpStatus.UNAUTHORIZED.value())
                .message(exception.getMessage())
                .build(),HttpStatus.UNAUTHORIZED);
    }
}
