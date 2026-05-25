package com.example.security.service;

import com.example.security.dto.ResponseWrapperDto;
import com.example.security.dto.UserDto;
import com.example.security.model.UserModel;
import com.example.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final UserRepository userRepository;

    public ResponseWrapperDto GetMyProfile(){
        Authentication authenticationToken=SecurityContextHolder.getContext().getAuthentication();
        String email=authenticationToken.getPrincipal().toString();

        UserModel user=userRepository.findByEmail(email).get();

        return ResponseWrapperDto.builder()
                .status(HttpStatus.OK.value())
                .message("Profile Fetched Sucessfully")
                .user(
                        UserDto.builder()
                                .username(user.getUsername())
                                .email(user.getEmail())
                                .role(user.getRole())
                                .build()
                )
                .build();
    }
}
