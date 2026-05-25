package com.example.security.controller;

import com.example.security.dto.ResponseWrapperDto;
import com.example.security.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping("/me")
    public ResponseWrapperDto MyProfile(){
        return profileService.GetMyProfile();
    }
}
