package com.example.security.controller;


import com.example.security.dto.ResponseWrapperDto;
import com.example.security.dto.UserDto;
import com.example.security.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseWrapperDto registerUser(@RequestBody  UserDto request){
        return authService.createUser(request);
    }

    @PostMapping("/login")
    public ResponseWrapperDto loginUser(@RequestBody UserDto request){
        return authService.loginUser(request);
    }
}
